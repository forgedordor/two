package com.sun.jna;

import defpackage.a;
import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class Platform {
    public static final int AIX = 7;
    public static final int ANDROID = 8;
    public static final String ARCH;
    public static final String C_LIBRARY_NAME;
    public static final int DRAGONFLYBSD = 12;
    public static final int FREEBSD = 4;
    public static final int GNU = 9;
    public static final boolean HAS_AWT;
    public static final boolean HAS_BUFFERS;
    public static final boolean HAS_DLL_CALLBACKS;
    public static final boolean HAS_JAWT;
    public static final int KFREEBSD = 10;
    public static final int LINUX = 1;
    public static final int MAC = 0;
    public static final String MATH_LIBRARY_NAME;
    public static final int NETBSD = 11;
    public static final int OPENBSD = 5;
    public static final String RESOURCE_PREFIX;
    public static final boolean RO_FIELDS;
    public static final int SOLARIS = 3;
    public static final int UNSPECIFIED = -1;
    public static final int WINDOWS = 2;
    public static final int WINDOWSCE = 6;
    private static final int osType;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x012e  */
    static {
        boolean z;
        boolean z2;
        String property = System.getProperty("os.name");
        int i = 7;
        if (property.startsWith("Linux")) {
            if ("dalvik".equals(System.getProperty("java.vm.name").toLowerCase())) {
                osType = 8;
                System.setProperty("jna.nounpack", "true");
            } else {
                osType = 1;
            }
        } else if (property.startsWith("AIX")) {
            osType = 7;
        } else if (property.startsWith("Mac") || property.startsWith("Darwin")) {
            osType = 0;
        } else if (property.startsWith("Windows CE")) {
            osType = 6;
        } else if (property.startsWith("Windows")) {
            osType = 2;
        } else if (property.startsWith("Solaris") || property.startsWith("SunOS")) {
            osType = 3;
        } else if (property.startsWith("FreeBSD")) {
            osType = 4;
        } else if (property.startsWith("OpenBSD")) {
            osType = 5;
        } else if (property.equalsIgnoreCase("gnu")) {
            osType = 9;
        } else if (property.equalsIgnoreCase("gnu/kfreebsd")) {
            osType = 10;
        } else if (property.equalsIgnoreCase("netbsd")) {
            osType = 11;
        } else {
            osType = property.equalsIgnoreCase("dragonflybsd") ? 12 : -1;
        }
        try {
            Class.forName("java.nio.Buffer");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        int i2 = osType;
        boolean z3 = i2 == 6;
        if (i2 != 6 && i2 != 8) {
            if (i2 != 7) {
                i = i2;
                z2 = true;
            }
            HAS_AWT = z2;
            HAS_JAWT = (z2 || i == 0) ? false : true;
            HAS_BUFFERS = z;
            RO_FIELDS = !z3;
            String str = "coredll";
            C_LIBRARY_NAME = i != 2 ? "msvcrt" : i == 6 ? "coredll" : "c";
            if (i != 2) {
                str = "msvcrt";
            } else if (i != 6) {
                str = "m";
            }
            MATH_LIBRARY_NAME = str;
            String canonicalArchitecture = getCanonicalArchitecture(System.getProperty("os.arch"), i);
            ARCH = canonicalArchitecture;
            HAS_DLL_CALLBACKS = (i2 == 2 || canonicalArchitecture.startsWith("aarch")) ? false : true;
            RESOURCE_PREFIX = getNativeLibraryResourcePrefix();
        }
        i = i2;
        z2 = false;
        HAS_AWT = z2;
        HAS_JAWT = (z2 || i == 0) ? false : true;
        HAS_BUFFERS = z;
        RO_FIELDS = !z3;
        String str2 = "coredll";
        C_LIBRARY_NAME = i != 2 ? "msvcrt" : i == 6 ? "coredll" : "c";
        if (i != 2) {
        }
        MATH_LIBRARY_NAME = str2;
        String canonicalArchitecture2 = getCanonicalArchitecture(System.getProperty("os.arch"), i);
        ARCH = canonicalArchitecture2;
        HAS_DLL_CALLBACKS = (i2 == 2 || canonicalArchitecture2.startsWith("aarch")) ? false : true;
        RESOURCE_PREFIX = getNativeLibraryResourcePrefix();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private Platform() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static String getCanonicalArchitecture(String str, int i) {
        String strTrim = str.toLowerCase().trim();
        if ("powerpc".equals(strTrim)) {
            strTrim = "ppc";
        } else if ("powerpc64".equals(strTrim)) {
            strTrim = "ppc64";
        } else if ("i386".equals(strTrim) || "i686".equals(strTrim)) {
            strTrim = "x86";
        } else if ("x86_64".equals(strTrim) || "amd64".equals(strTrim)) {
            strTrim = "x86-64";
        } else if ("zarch_64".equals(strTrim)) {
            strTrim = "s390x";
        }
        if ("ppc64".equals(strTrim) && "little".equals(System.getProperty("sun.cpu.endian"))) {
            strTrim = "ppc64le";
        }
        return ("arm".equals(strTrim) && i == 1 && isSoftFloat()) ? "armel" : strTrim;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static String getNativeLibraryResourcePrefix() {
        String property = System.getProperty("jna.prefix");
        return property != null ? property : getNativeLibraryResourcePrefix(getOSType(), System.getProperty("os.arch"), System.getProperty("os.name"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int getOSType() {
        return osType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean hasRuntimeExec() {
        return (isWindowsCE() && "J9".equals(System.getProperty("java.vm.name"))) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean is64Bit() {
        String property = System.getProperty("sun.arch.data.model", System.getProperty("com.ibm.vm.bitmode"));
        if (property != null) {
            return "64".equals(property);
        }
        String str = ARCH;
        return "x86-64".equals(str) || "ia64".equals(str) || "ppc64".equals(str) || "ppc64le".equals(str) || "sparcv9".equals(str) || "mips64".equals(str) || "mips64el".equals(str) || "loongarch64".equals(str) || "amd64".equals(str) || "aarch64".equals(str) || Native.POINTER_SIZE == 8;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean isAIX() {
        return osType == 7;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean isARM() {
        String str = ARCH;
        return str.startsWith("arm") || str.startsWith("aarch");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean isAndroid() {
        return osType == 8;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean isDragonFlyBSD() {
        return osType == 12;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean isFreeBSD() {
        return osType == 4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean isGNU() {
        return osType == 9;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean isIntel() {
        return ARCH.startsWith("x86");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean isLinux() {
        return osType == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean isLoongArch() {
        return ARCH.startsWith("loongarch");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean isMIPS() {
        String str = ARCH;
        return str.equals("mips") || str.equals("mips64") || str.equals("mipsel") || str.equals("mips64el");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean isMac() {
        return osType == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean isNetBSD() {
        return osType == 11;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean isOpenBSD() {
        return osType == 5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean isPPC() {
        return ARCH.startsWith("ppc");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean isSPARC() {
        return ARCH.startsWith("sparc");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static boolean isSoftFloat() {
        try {
            File file = new File("/proc/self/exe");
            if (file.exists()) {
                return !ELFAnalyser.analyse(file.getCanonicalPath()).isArmHardFloat();
            }
        } catch (IOException e) {
            Logger.getLogger(Platform.class.getName()).logp(Level.INFO, "com.sun.jna.Platform", "isSoftFloat", "Failed to read '/proc/self/exe' or the target binary.", (Throwable) e);
        } catch (SecurityException e2) {
            Logger.getLogger(Platform.class.getName()).logp(Level.INFO, "com.sun.jna.Platform", "isSoftFloat", "SecurityException while analysing '/proc/self/exe' or the target binary.", (Throwable) e2);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean isSolaris() {
        return osType == 3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean isWindows() {
        int i = osType;
        return i == 2 || i == 6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean isWindowsCE() {
        return osType == 6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean isX11() {
        return (isWindows() || isMac()) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean iskFreeBSD() {
        return osType == 10;
    }

    static String getNativeLibraryResourcePrefix(int i, String str, String str2) {
        String canonicalArchitecture = getCanonicalArchitecture(str, i);
        switch (i) {
            case 0:
                return "darwin-".concat(String.valueOf(canonicalArchitecture));
            case 1:
                return "linux-".concat(String.valueOf(canonicalArchitecture));
            case 2:
                return "win32-".concat(String.valueOf(canonicalArchitecture));
            case 3:
                return "sunos-".concat(String.valueOf(canonicalArchitecture));
            case 4:
                return "freebsd-".concat(String.valueOf(canonicalArchitecture));
            case 5:
                return "openbsd-".concat(String.valueOf(canonicalArchitecture));
            case 6:
                return "w32ce-".concat(String.valueOf(canonicalArchitecture));
            case 7:
            case 9:
            default:
                String lowerCase = str2.toLowerCase();
                int iIndexOf = lowerCase.indexOf(" ");
                if (iIndexOf != -1) {
                    lowerCase = lowerCase.substring(0, iIndexOf);
                }
                return a.q(canonicalArchitecture, lowerCase, "-");
            case 8:
                if (true == canonicalArchitecture.startsWith("arm")) {
                    canonicalArchitecture = "arm";
                }
                return "android-".concat(String.valueOf(canonicalArchitecture));
            case 10:
                return "kfreebsd-".concat(String.valueOf(canonicalArchitecture));
            case 11:
                return "netbsd-".concat(String.valueOf(canonicalArchitecture));
            case 12:
                return "dragonflybsd-".concat(String.valueOf(canonicalArchitecture));
        }
    }
}
