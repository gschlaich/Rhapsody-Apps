package de.schlaich.gunnar.rhapsody.utilities;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.win32.StdCallLibrary;

public final class RhapsodyLicenseDetector
{

	public static class LicenseServer
	{

		public final String host;
		public final int port;

		public LicenseServer(String host, int port)
		{
			this.host = host;
			this.port = port;
		}

		@Override
		public String toString()
		{
			return port + "@" + host;
		}
	}

	private static final int AF_INET = 2;
	private static final int AF_INET6 = 23;

	private static final int TCP_TABLE_OWNER_PID_ALL = 5;
	private static final int MIB_TCP_STATE_ESTABLISHED = 5;

	private static final int NO_ERROR = 0;
	private static final int ERROR_INSUFFICIENT_BUFFER = 122;

	private static final String LICENSESERVERHOST = "srvvlics01.bernina.com";
	private static final int LICENSESERVERPORT = 27000;

	private static final Pattern SERVER_PATTERN = Pattern.compile("^(\\d*)@([^@;\\s]+)$");

	private interface Kernel32 extends StdCallLibrary
	{

		Kernel32 INSTANCE = Native.load("kernel32", Kernel32.class);

		int GetCurrentProcessId();
	}

	private interface IpHelper extends StdCallLibrary
	{

		IpHelper INSTANCE = Native.load("iphlpapi", IpHelper.class);

		int GetExtendedTcpTable(Pointer tcpTable, IntByReference size, boolean order, int addressFamily, int tableClass,
				int reserved);
	}

	private RhapsodyLicenseDetector()
	{
	}

	public static boolean hasFloatingLicense() throws Exception
	{

		for (LicenseServer server : getLicenseServers())
		{

			if (RhapsodyLicenseDetector.hasConnection(server.host, 0))
			{
				return true;
			}
		}

		return false;
	}

	/**
	 * Checks whether the current process has an established TCP connection to the
	 * specified server and port.
	 *
	 * @param server hostname or IP address
	 * @param port   remote port, or 0 for any port
	 */
	private static boolean hasConnection(String server, int port) throws UnknownHostException
	{

		if (server == null || server.isEmpty())
		{

			server = LICENSESERVERHOST;
			port = LICENSESERVERPORT;

		}

		if (port < 0 || port > 65535)
		{
			throw new IllegalArgumentException("Invalid port");
		}

		int pid = Kernel32.INSTANCE.GetCurrentProcessId();

		InetAddress[] addresses = InetAddress.getAllByName(server);

		for (InetAddress address : addresses)
		{

			byte[] remoteAddress = address.getAddress();

			int addressFamily = remoteAddress.length == 4 ? AF_INET : AF_INET6;

			if (hasConnection(pid, remoteAddress, port, addressFamily))
			{
				return true;
			}
		}

		return false;
	}

	private static boolean hasConnection(int pid, byte[] address, int port, int addressFamily)
	{

		Memory table = readTcpTable(addressFamily);

		int count = table.getInt(0);

		boolean ipv4 = addressFamily == AF_INET;

		int rowSize = ipv4 ? 24 : 56;
		int stateOffset = ipv4 ? 0 : 48;
		int addressOffset = ipv4 ? 12 : 24;
		int portOffset = ipv4 ? 16 : 44;
		int pidOffset = ipv4 ? 20 : 52;

		for (int i = 0; i < count; i++)
		{

			long offset = 4L + (long) i * rowSize;

			int ownerPid = table.getInt(offset + pidOffset);

			if (ownerPid != pid)
			{
				continue;
			}

			int state = table.getInt(offset + stateOffset);

			if (state != MIB_TCP_STATE_ESTABLISHED)
			{
				continue;
			}

			int remotePort = readPort(table, offset + portOffset);

			if (port != 0 && remotePort != port)
			{
				continue;
			}

			byte[] remoteAddress = table.getByteArray(offset + addressOffset, address.length);

			if (Arrays.equals(address, remoteAddress))
			{
				return true;
			}
		}

		return false;
	}

	private static Memory readTcpTable(int addressFamily)
	{

		IntByReference size = new IntByReference(0);

		int result = IpHelper.INSTANCE.GetExtendedTcpTable(null, size, false, addressFamily, TCP_TABLE_OWNER_PID_ALL,
				0);

		if (result != ERROR_INSUFFICIENT_BUFFER && result != NO_ERROR)
		{
			throw new IllegalStateException("GetExtendedTcpTable failed: " + result);
		}

		// Retry if the TCP table grows between calls.
		for (int attempt = 0; attempt < 5; attempt++)
		{

			Memory table = new Memory(Math.max(4L, size.getValue()));

			result = IpHelper.INSTANCE.GetExtendedTcpTable(table, size, false, addressFamily, TCP_TABLE_OWNER_PID_ALL,
					0);

			if (result == NO_ERROR)
			{
				return table;
			}

			if (result != ERROR_INSUFFICIENT_BUFFER)
			{
				throw new IllegalStateException("GetExtendedTcpTable failed: " + result);
			}
		}

		throw new IllegalStateException("Unable to read TCP connection table");
	}

	private static int readPort(Pointer memory, long offset)
	{

		// Port is stored in network byte order.
		return ((memory.getByte(offset) & 0xFF) << 8) | (memory.getByte(offset + 1) & 0xFF);
	}

	public static int getCurrentProcessId()
	{
		return Kernel32.INSTANCE.GetCurrentProcessId();
	}

	private static List<LicenseServer> getLicenseServers()
	{

		String searchPath = System.getenv("TELELOGIC_LICENSE_FILE");

		List<LicenseServer> servers = parseLicenseServers(searchPath);

		return servers;
	}

	private static List<LicenseServer> parseLicenseServers(String searchPath)
	{

		List<LicenseServer> servers = new ArrayList<>();

		if (searchPath == null)
		{
			return servers;
		}

		for (String entry : searchPath.split("[;,]"))
		{

			Matcher matcher = SERVER_PATTERN.matcher(entry.trim());

			if (matcher.matches())
			{

				int port = matcher.group(1).isEmpty() ? 0 : Integer.parseInt(matcher.group(1));

				servers.add(new LicenseServer(matcher.group(2), port));
			}
		}

		return servers;
	}

}
