package com.sun.jna;

import defpackage.a;
import defpackage.eyfe;
import defpackage.eyfh;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: PG */
/* loaded from: classes2.dex */
public class NativeLibrary implements Closeable {
    private static final Level DEBUG_LOAD_LEVEL;
    private static final int DEFAULT_OPEN_OPTIONS = -1;
    private static final Logger LOG = Logger.getLogger(NativeLibrary.class.getName());
    private static final SymbolProvider NATIVE_SYMBOL_PROVIDER;
    private static Method addSuppressedMethod;
    private static final Map<String, Reference<NativeLibrary>> libraries;
    private static final LinkedHashSet<String> librarySearchPath;
    private static final Map<String, List<String>> searchPaths;
    private final int callFlags;
    private final eyfe cleanable;
    private final String encoding;
    private final Map<String, Function> functions;
    private volatile long handle;
    private final String libraryName;
    private final String libraryPath;
    private final Map<String, ?> options;
    private final SymbolProvider symbolProvider;

    /* compiled from: PG */
    private static final class NativeLibraryDisposer implements Runnable {
        private long handle;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public NativeLibraryDisposer(long j) {
            this.handle = j;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.lang.Runnable
        public synchronized void run() {
            long j = this.handle;
            if (j != 0) {
                try {
                    Native.close(j);
                } finally {
                    this.handle = 0L;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        String str;
        DEBUG_LOAD_LEVEL = Native.DEBUG_LOAD ? Level.INFO : Level.FINE;
        NATIVE_SYMBOL_PROVIDER = new SymbolProvider() { // from class: com.sun.jna.NativeLibrary.1
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // com.sun.jna.SymbolProvider
            public long getSymbolAddress(long j, String str2, SymbolProvider symbolProvider) {
                return Native.findSymbol(j, str2);
            }
        };
        libraries = new HashMap();
        searchPaths = new ConcurrentHashMap();
        librarySearchPath = new LinkedHashSet<>();
        if (Native.POINTER_SIZE == 0) {
            throw new Error("Native library not initialized");
        }
        addSuppressedMethod = null;
        try {
            addSuppressedMethod = Throwable.class.getMethod("addSuppressed", Throwable.class);
        } catch (NoSuchMethodException unused) {
        } catch (SecurityException e) {
            Logger.getLogger(NativeLibrary.class.getName()).logp(Level.SEVERE, "com.sun.jna.NativeLibrary", "<clinit>", "Failed to initialize 'addSuppressed' method", (Throwable) e);
        }
        String webStartLibraryPath = Native.getWebStartLibraryPath("jnidispatch");
        if (webStartLibraryPath != null) {
            librarySearchPath.add(webStartLibraryPath);
        }
        if (System.getProperty("jna.platform.library.path") == null && !Platform.isWindows()) {
            if (Platform.isLinux() || Platform.isSolaris() || Platform.isFreeBSD() || Platform.iskFreeBSD()) {
                str = (true != Platform.isSolaris() ? "" : "/") + (Native.POINTER_SIZE * 8);
            } else {
                str = "";
            }
            String[] strArr = {"/usr/lib".concat(str), "/lib".concat(str), "/usr/lib", "/lib"};
            if (Platform.isLinux() || Platform.iskFreeBSD() || Platform.isGNU()) {
                String multiArchPath = getMultiArchPath();
                strArr = new String[]{"/usr/lib/".concat(multiArchPath), "/lib/".concat(multiArchPath), "/usr/lib".concat(str), "/lib".concat(str), "/usr/lib", "/lib"};
            }
            if (Platform.isLinux()) {
                int length = strArr.length;
                ArrayList<String> linuxLdPaths = getLinuxLdPaths();
                for (int i = length - 1; i >= 0; i--) {
                    int iIndexOf = linuxLdPaths.indexOf(strArr[i]);
                    if (iIndexOf != -1) {
                        linuxLdPaths.remove(iIndexOf);
                    }
                    linuxLdPaths.add(0, strArr[i]);
                }
                strArr = (String[]) linuxLdPaths.toArray(new String[0]);
            }
            String str2 = "";
            String str3 = str2;
            for (int i2 = 0; i2 < strArr.length; i2++) {
                File file = new File(strArr[i2]);
                if (file.exists() && file.isDirectory()) {
                    str2 = str2 + str3 + strArr[i2];
                    str3 = File.pathSeparator;
                }
            }
            if (!"".equals(str2)) {
                System.setProperty("jna.platform.library.path", str2);
            }
        }
        librarySearchPath.addAll(initPaths("jna.platform.library.path"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private NativeLibrary(String str, String str2, long j, Map<String, ?> map) {
        HashMap map2 = new HashMap();
        this.functions = map2;
        String libraryName = getLibraryName(str);
        this.libraryName = libraryName;
        this.libraryPath = str2;
        this.handle = j;
        this.cleanable = eyfh.a.a(this, new NativeLibraryDisposer(j));
        Object obj = map.get(Library.OPTION_CALLING_CONVENTION);
        int iIntValue = obj instanceof Number ? ((Number) obj).intValue() : 0;
        this.callFlags = iIntValue;
        this.options = map;
        SymbolProvider symbolProvider = (SymbolProvider) map.get(Library.OPTION_SYMBOL_PROVIDER);
        if (symbolProvider == null) {
            this.symbolProvider = NATIVE_SYMBOL_PROVIDER;
        } else {
            this.symbolProvider = symbolProvider;
        }
        String str3 = (String) map.get(Library.OPTION_STRING_ENCODING);
        String defaultStringEncoding = str3 == null ? Native.getDefaultStringEncoding() : str3;
        this.encoding = defaultStringEncoding;
        if (Platform.isWindows() && "kernel32".equals(libraryName.toLowerCase())) {
            synchronized (map2) {
                map2.put(functionKey("GetLastError", iIntValue, defaultStringEncoding), new Function(this, this, "GetLastError", 63, defaultStringEncoding) { // from class: com.sun.jna.NativeLibrary.2
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // com.sun.jna.Function
                    public Object invoke(Method method, Class<?>[] clsArr, Class<?> cls, Object[] objArr, Map<String, ?> map3) {
                        return Integer.valueOf(Native.getLastError());
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                    @Override // com.sun.jna.Function
                    public Object invoke(Object[] objArr, Class<?> cls, boolean z, int i) {
                        return Integer.valueOf(Native.getLastError());
                    }
                });
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void addSearchPath(String str, String str2) {
        Map<String, List<String>> map = searchPaths;
        List<String> listSynchronizedList = map.get(str);
        if (listSynchronizedList == null) {
            listSynchronizedList = DesugarCollections.synchronizedList(new ArrayList());
            map.put(str, listSynchronizedList);
        }
        listSynchronizedList.add(str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void addSuppressedReflected(Throwable th, Throwable th2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Method method = addSuppressedMethod;
        if (method == null) {
            return;
        }
        try {
            try {
                method.invoke(th, th2);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                e = e;
                throw new RuntimeException("Failed to call addSuppressedMethod", e);
            }
        } catch (IllegalArgumentException e2) {
            e = e2;
            throw new RuntimeException("Failed to call addSuppressedMethod", e);
        } catch (InvocationTargetException e3) {
            e = e3;
            throw new RuntimeException("Failed to call addSuppressedMethod", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void disposeAll() {
        LinkedHashSet linkedHashSet;
        Map<String, Reference<NativeLibrary>> map = libraries;
        synchronized (map) {
            linkedHashSet = new LinkedHashSet(map.values());
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            NativeLibrary nativeLibrary = (NativeLibrary) ((Reference) it.next()).get();
            if (nativeLibrary != null) {
                nativeLibrary.close();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String findLibraryPath(String str, Collection<String> collection) {
        if (new File(str).isAbsolute()) {
            return str;
        }
        String strMapSharedLibraryName = mapSharedLibraryName(str);
        for (String str2 : collection) {
            File file = new File(str2, strMapSharedLibraryName);
            if (file.exists()) {
                return file.getAbsolutePath();
            }
            if (Platform.isMac() && strMapSharedLibraryName.endsWith(".dylib")) {
                File file2 = new File(str2, String.valueOf(strMapSharedLibraryName.substring(0, strMapSharedLibraryName.lastIndexOf(".dylib"))).concat(".jnilib"));
                if (file2.exists()) {
                    return file2.getAbsolutePath();
                }
            }
        }
        return strMapSharedLibraryName;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String functionKey(String str, int i, String str2) {
        return str + "|" + i + "|" + str2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final NativeLibrary getInstance(String str) {
        return getInstance(str, (Map<String, ?>) Collections.EMPTY_MAP);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private String getLibraryName(String str) {
        String strMapSharedLibraryName = mapSharedLibraryName("---");
        int iIndexOf = strMapSharedLibraryName.indexOf("---");
        if (iIndexOf > 0 && str.startsWith(strMapSharedLibraryName.substring(0, iIndexOf))) {
            str = str.substring(iIndexOf);
        }
        int iIndexOf2 = str.indexOf(strMapSharedLibraryName.substring(iIndexOf + 3));
        return iIndexOf2 != -1 ? str.substring(0, iIndexOf2) : str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static ArrayList<String> getLinuxLdPaths() throws Throwable {
        Process processExec;
        ArrayList<String> arrayList = new ArrayList<>();
        BufferedReader bufferedReader = null;
        try {
            try {
                processExec = Runtime.getRuntime().exec("/sbin/ldconfig -p");
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            int iIndexOf = line.indexOf(" => ");
                            int iLastIndexOf = line.lastIndexOf(47);
                            if (iIndexOf != -1 && iLastIndexOf != -1 && iIndexOf < iLastIndexOf) {
                                String strSubstring = line.substring(iIndexOf + 4, iLastIndexOf);
                                if (!arrayList.contains(strSubstring)) {
                                    arrayList.add(strSubstring);
                                }
                            }
                        } catch (Exception unused) {
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (processExec != null) {
                            }
                            return arrayList;
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException unused2) {
                                }
                            }
                            if (processExec == null) {
                                throw th;
                            }
                            try {
                                processExec.waitFor();
                                throw th;
                            } catch (InterruptedException unused3) {
                                throw th;
                            }
                        }
                    }
                    bufferedReader2.close();
                } catch (Exception unused4) {
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException unused5) {
            }
        } catch (Exception unused6) {
            processExec = null;
        } catch (Throwable th3) {
            th = th3;
            processExec = null;
        }
        if (processExec != null) {
            try {
                processExec.waitFor();
            } catch (InterruptedException unused7) {
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String getMultiArchPath() {
        String str = Platform.ARCH;
        String str2 = Platform.iskFreeBSD() ? "-kfreebsd" : Platform.isGNU() ? "" : "-linux";
        String str3 = "-gnu";
        if (Platform.isIntel()) {
            str = true != Platform.is64Bit() ? "i386" : "x86_64";
        } else if (Platform.isPPC()) {
            str = true != Platform.is64Bit() ? "powerpc" : "powerpc64";
        } else if (Platform.isARM()) {
            str3 = "-gnueabi";
            str = "arm";
        } else if (Platform.ARCH.equals("mips64el")) {
            str3 = "-gnuabi64";
        }
        return str + str2 + str3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final synchronized NativeLibrary getProcess() {
        return getInstance(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static List<String> initPaths(String str) {
        String property = System.getProperty(str, "");
        if ("".equals(property)) {
            return Collections.EMPTY_LIST;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(property, File.pathSeparator);
        ArrayList arrayList = new ArrayList();
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            if (!"".equals(strNextToken)) {
                arrayList.add(strNextToken);
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isVersionedName(String str) {
        int iLastIndexOf;
        int i;
        if (!str.startsWith("lib") || (iLastIndexOf = str.lastIndexOf(".so.")) == -1 || (i = iLastIndexOf + 4) >= str.length()) {
            return false;
        }
        for (i = iLastIndexOf + 4; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!Character.isDigit(cCharAt) && cCharAt != '.') {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02ae  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static NativeLibrary loadLibrary(String str, Map<String, ?> map) throws Throwable {
        long jOpen;
        Map<String, ?> map2;
        long jOpen2;
        Logger logger = LOG;
        Level level = DEBUG_LOAD_LEVEL;
        logger.logp(level, "com.sun.jna.NativeLibrary", "loadLibrary", a.a(str, "Looking for library '", "'"));
        ArrayList arrayList = new ArrayList();
        boolean zIsAbsolute = new File(str).isAbsolute();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int iOpenFlags = openFlags(map);
        List<String> list = searchPaths.get(str);
        if (list != null) {
            synchronized (list) {
                linkedHashSet.addAll(list);
            }
        }
        String webStartLibraryPath = Native.getWebStartLibraryPath(str);
        if (webStartLibraryPath != null) {
            logger.logp(level, "com.sun.jna.NativeLibrary", "loadLibrary", "Adding web start path ".concat(webStartLibraryPath));
            linkedHashSet.add(webStartLibraryPath);
        }
        logger.logp(level, "com.sun.jna.NativeLibrary", "loadLibrary", "Adding paths from jna.library.path: ".concat(String.valueOf(System.getProperty("jna.library.path"))));
        linkedHashSet.addAll(initPaths("jna.library.path"));
        String strFindLibraryPath = findLibraryPath(str, linkedHashSet);
        try {
            logger.logp(level, "com.sun.jna.NativeLibrary", "loadLibrary", a.v(strFindLibraryPath, "Trying "));
            jOpen = Native.open(strFindLibraryPath, iOpenFlags);
        } catch (UnsatisfiedLinkError e) {
            Logger logger2 = LOG;
            Level level2 = DEBUG_LOAD_LEVEL;
            logger2.logp(level2, "com.sun.jna.NativeLibrary", "loadLibrary", "Loading failed with message: ".concat(String.valueOf(e.getMessage())));
            LinkedHashSet<String> linkedHashSet2 = librarySearchPath;
            logger2.logp(level2, "com.sun.jna.NativeLibrary", "loadLibrary", "Adding system paths: ".concat(String.valueOf(String.valueOf(linkedHashSet2))));
            arrayList.add(e);
            linkedHashSet.addAll(linkedHashSet2);
            jOpen = 0;
        }
        if (jOpen == 0) {
            try {
                strFindLibraryPath = findLibraryPath(str, linkedHashSet);
                LOG.logp(DEBUG_LOAD_LEVEL, "com.sun.jna.NativeLibrary", "loadLibrary", a.v(strFindLibraryPath, "Trying "));
                jOpen = Native.open(strFindLibraryPath, iOpenFlags);
                if (jOpen == 0) {
                    try {
                        throw new UnsatisfiedLinkError(a.a(str, "Failed to load library '", "'"));
                    } catch (UnsatisfiedLinkError e2) {
                        e = e2;
                        Logger logger3 = LOG;
                        Level level3 = DEBUG_LOAD_LEVEL;
                        logger3.logp(level3, "com.sun.jna.NativeLibrary", "loadLibrary", "Loading failed with message: ".concat(String.valueOf(e.getMessage())));
                        arrayList.add(e);
                        if (Platform.isAndroid()) {
                            try {
                                logger3.logp(level3, "com.sun.jna.NativeLibrary", "loadLibrary", a.v(str, "Preload (via System.loadLibrary) "));
                                System.loadLibrary(str);
                                jOpen = Native.open(strFindLibraryPath, iOpenFlags);
                            } catch (UnsatisfiedLinkError e3) {
                                LOG.logp(DEBUG_LOAD_LEVEL, "com.sun.jna.NativeLibrary", "loadLibrary", "Loading failed with message: ".concat(String.valueOf(e3.getMessage())));
                                arrayList.add(e3);
                            }
                        } else if (Platform.isLinux() || Platform.isFreeBSD()) {
                            logger3.logp(level3, "com.sun.jna.NativeLibrary", "loadLibrary", "Looking for version variants");
                            strFindLibraryPath = matchLibrary(str, linkedHashSet);
                            if (strFindLibraryPath != null) {
                                logger3.logp(level3, "com.sun.jna.NativeLibrary", "loadLibrary", "Trying ".concat(strFindLibraryPath));
                                try {
                                    jOpen = Native.open(strFindLibraryPath, iOpenFlags);
                                } catch (UnsatisfiedLinkError e4) {
                                    LOG.logp(DEBUG_LOAD_LEVEL, "com.sun.jna.NativeLibrary", "loadLibrary", "Loading failed with message: ".concat(String.valueOf(e4.getMessage())));
                                    arrayList.add(e4);
                                }
                            }
                        } else if (Platform.isMac() && !str.endsWith(".dylib")) {
                            String[] strArrMatchFramework = matchFramework(str);
                            int length = strArrMatchFramework.length;
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    break;
                                }
                                String str2 = strArrMatchFramework[i];
                                try {
                                    LOG.logp(DEBUG_LOAD_LEVEL, "com.sun.jna.NativeLibrary", "loadLibrary", a.v(str2, "Trying "));
                                    jOpen = Native.open(str2, iOpenFlags);
                                    break;
                                } catch (UnsatisfiedLinkError e5) {
                                    LOG.logp(DEBUG_LOAD_LEVEL, "com.sun.jna.NativeLibrary", "loadLibrary", "Loading failed with message: ".concat(String.valueOf(e5.getMessage())));
                                    arrayList.add(e5);
                                    i++;
                                }
                            }
                        } else if (Platform.isWindows() && !zIsAbsolute) {
                            logger3.logp(level3, "com.sun.jna.NativeLibrary", "loadLibrary", "Looking for lib- prefix");
                            strFindLibraryPath = findLibraryPath("lib".concat(String.valueOf(str)), linkedHashSet);
                            if (strFindLibraryPath != null) {
                                logger3.logp(level3, "com.sun.jna.NativeLibrary", "loadLibrary", "Trying ".concat(strFindLibraryPath));
                                try {
                                    jOpen = Native.open(strFindLibraryPath, iOpenFlags);
                                } catch (UnsatisfiedLinkError e6) {
                                    LOG.logp(DEBUG_LOAD_LEVEL, "com.sun.jna.NativeLibrary", "loadLibrary", "Loading failed with message: ".concat(String.valueOf(e6.getMessage())));
                                    arrayList.add(e6);
                                }
                            }
                        }
                        if (jOpen == 0) {
                            map2 = map;
                            try {
                                File fileExtractFromResourcePath = Native.extractFromResourcePath(str, (ClassLoader) map2.get(Library.OPTION_CLASSLOADER));
                                if (fileExtractFromResourcePath != null) {
                                    try {
                                        jOpen2 = Native.open(fileExtractFromResourcePath.getAbsolutePath(), iOpenFlags);
                                    } catch (Throwable th) {
                                        th = th;
                                        jOpen2 = 0;
                                    }
                                    try {
                                        String absolutePath = fileExtractFromResourcePath.getAbsolutePath();
                                        try {
                                            if (Native.isUnpacked(fileExtractFromResourcePath)) {
                                                Native.deleteLibrary(fileExtractFromResourcePath);
                                            }
                                            strFindLibraryPath = absolutePath;
                                            jOpen = jOpen2;
                                        } catch (IOException e7) {
                                            e = e7;
                                            strFindLibraryPath = absolutePath;
                                            jOpen = jOpen2;
                                            LOG.logp(DEBUG_LOAD_LEVEL, "com.sun.jna.NativeLibrary", "loadLibrary", "Loading failed with message: ".concat(String.valueOf(e.getMessage())));
                                            arrayList.add(e);
                                            if (jOpen == 0) {
                                            }
                                            String str3 = strFindLibraryPath;
                                            LOG.logp(DEBUG_LOAD_LEVEL, "com.sun.jna.NativeLibrary", "loadLibrary", a.n(str3, str, "Found library '", "' at "));
                                            return new NativeLibrary(str, str3, jOpen, map2);
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        try {
                                            if (Native.isUnpacked(fileExtractFromResourcePath)) {
                                                Native.deleteLibrary(fileExtractFromResourcePath);
                                            }
                                            throw th;
                                        } catch (IOException e8) {
                                            e = e8;
                                            jOpen = jOpen2;
                                            LOG.logp(DEBUG_LOAD_LEVEL, "com.sun.jna.NativeLibrary", "loadLibrary", "Loading failed with message: ".concat(String.valueOf(e.getMessage())));
                                            arrayList.add(e);
                                            if (jOpen == 0) {
                                            }
                                            String str32 = strFindLibraryPath;
                                            LOG.logp(DEBUG_LOAD_LEVEL, "com.sun.jna.NativeLibrary", "loadLibrary", a.n(str32, str, "Found library '", "' at "));
                                            return new NativeLibrary(str, str32, jOpen, map2);
                                        }
                                    }
                                } else {
                                    jOpen = 0;
                                }
                            } catch (IOException e9) {
                                e = e9;
                                jOpen = 0;
                            }
                        } else {
                            map2 = map;
                        }
                        if (jOpen == 0) {
                            StringBuilder sb = new StringBuilder("Unable to load library '");
                            sb.append(str);
                            sb.append("':");
                            int size = arrayList.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                Throwable th3 = (Throwable) arrayList.get(i2);
                                sb.append("\n");
                                sb.append(th3.getMessage());
                            }
                            UnsatisfiedLinkError unsatisfiedLinkError = new UnsatisfiedLinkError(sb.toString());
                            int size2 = arrayList.size();
                            for (int i3 = 0; i3 < size2; i3++) {
                                addSuppressedReflected(unsatisfiedLinkError, (Throwable) arrayList.get(i3));
                            }
                            throw unsatisfiedLinkError;
                        }
                        String str322 = strFindLibraryPath;
                        LOG.logp(DEBUG_LOAD_LEVEL, "com.sun.jna.NativeLibrary", "loadLibrary", a.n(str322, str, "Found library '", "' at "));
                        return new NativeLibrary(str, str322, jOpen, map2);
                    }
                }
                map2 = map;
            } catch (UnsatisfiedLinkError e10) {
                e = e10;
                jOpen = 0;
            }
        } else {
            map2 = map;
        }
        String str3222 = strFindLibraryPath;
        LOG.logp(DEBUG_LOAD_LEVEL, "com.sun.jna.NativeLibrary", "loadLibrary", a.n(str3222, str, "Found library '", "' at "));
        return new NativeLibrary(str, str3222, jOpen, map2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static String mapSharedLibraryName(String str) {
        if (Platform.isMac()) {
            if (str.startsWith("lib") && (str.endsWith(".dylib") || str.endsWith(".jnilib"))) {
                return str;
            }
            String strMapLibraryName = System.mapLibraryName(str);
            return strMapLibraryName.endsWith(".jnilib") ? String.valueOf(strMapLibraryName.substring(0, strMapLibraryName.lastIndexOf(".jnilib"))).concat(".dylib") : strMapLibraryName;
        }
        if (Platform.isLinux() || Platform.isFreeBSD()) {
            if (isVersionedName(str) || str.endsWith(".so")) {
                return str;
            }
        } else if (Platform.isAIX()) {
            if (isVersionedName(str) || str.endsWith(".so") || str.startsWith("lib") || str.endsWith(".a")) {
                return str;
            }
        } else if (Platform.isWindows() && (str.endsWith(".drv") || str.endsWith(".dll") || str.endsWith(".ocx"))) {
            return str;
        }
        String strMapLibraryName2 = System.mapLibraryName(str);
        return (Platform.isAIX() && strMapLibraryName2.endsWith(".so")) ? strMapLibraryName2.replaceAll(".so$", ".a") : strMapLibraryName2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static String[] matchFramework(String str) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        File file = new File(str);
        if (!file.isAbsolute()) {
            String[] strArr = {System.getProperty("user.home"), "", "/System"};
            if (!str.contains(".framework")) {
                str = str + ".framework/" + str;
            }
            for (int i = 0; i < 3; i++) {
                File file2 = new File(strArr[i] + "/Library/Frameworks/" + str);
                if (file2.exists()) {
                    return new String[]{file2.getAbsolutePath()};
                }
                linkedHashSet.add(file2.getAbsolutePath());
            }
        } else if (!str.contains(".framework")) {
            File file3 = new File(new File(file.getParentFile(), String.valueOf(file.getName()).concat(".framework")), file.getName());
            if (file3.exists()) {
                return new String[]{file3.getAbsolutePath()};
            }
            linkedHashSet.add(file3.getAbsolutePath());
        } else {
            if (file.exists()) {
                return new String[]{file.getAbsolutePath()};
            }
            linkedHashSet.add(file.getAbsolutePath());
        }
        return (String[]) linkedHashSet.toArray(new String[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static String matchLibrary(final String str, Collection<String> collection) {
        File file = new File(str);
        if (file.isAbsolute()) {
            collection = Arrays.asList(file.getParent());
        }
        FilenameFilter filenameFilter = new FilenameFilter() { // from class: com.sun.jna.NativeLibrary.3
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str2) {
                StringBuilder sb = new StringBuilder("lib");
                sb.append(str);
                sb.append(".so");
                return (str2.startsWith(sb.toString()) || (str2.startsWith(String.valueOf(str).concat(".so")) && str.startsWith("lib"))) && NativeLibrary.isVersionedName(str2);
            }
        };
        LinkedList linkedList = new LinkedList();
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            File[] fileArrListFiles = new File(it.next()).listFiles(filenameFilter);
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                linkedList.addAll(Arrays.asList(fileArrListFiles));
            }
        }
        Iterator it2 = linkedList.iterator();
        String str2 = null;
        double d = -1.0d;
        while (it2.hasNext()) {
            String absolutePath = ((File) it2.next()).getAbsolutePath();
            double version = parseVersion(absolutePath.substring(absolutePath.lastIndexOf(".so.") + 4));
            if (version > d) {
                str2 = absolutePath;
            }
            if (version > d) {
                d = version;
            }
        }
        return str2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int openFlags(Map<String, ?> map) {
        Object obj = map.get(Library.OPTION_OPEN_FLAGS);
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static double parseVersion(String str) {
        String str2;
        int iIndexOf = str.indexOf(".");
        double d = 1.0d;
        double d2 = 0.0d;
        while (str != null) {
            if (iIndexOf != -1) {
                String strSubstring = str.substring(0, iIndexOf);
                String strSubstring2 = str.substring(iIndexOf + 1);
                iIndexOf = strSubstring2.indexOf(".");
                str2 = strSubstring2;
                str = strSubstring;
            } else {
                str2 = null;
            }
            try {
                d2 += Integer.parseInt(str) / d;
                d *= 100.0d;
                str = str2;
            } catch (NumberFormatException unused) {
                return 0.0d;
            }
        }
        return d2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        HashSet hashSet = new HashSet();
        Map<String, Reference<NativeLibrary>> map = libraries;
        synchronized (map) {
            for (Map.Entry<String, Reference<NativeLibrary>> entry : map.entrySet()) {
                if (entry.getValue().get() == this) {
                    hashSet.add(entry.getKey());
                }
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                libraries.remove((String) it.next());
            }
        }
        synchronized (this) {
            if (this.handle != 0) {
                this.handle = 0L;
                this.cleanable.a();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public void dispose() {
        close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public File getFile() {
        String str = this.libraryPath;
        if (str == null) {
            return null;
        }
        return new File(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Function getFunction(String str) {
        return getFunction(str, this.callFlags);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Pointer getGlobalVariableAddress(String str) {
        try {
            return new Pointer(getSymbolAddress(str));
        } catch (UnsatisfiedLinkError e) {
            throw new UnsatisfiedLinkError("Error looking up '" + str + "': " + e.getMessage());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String getName() {
        return this.libraryName;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Map<String, ?> getOptions() {
        return this.options;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public long getSymbolAddress(String str) {
        if (this.handle != 0) {
            return this.symbolProvider.getSymbolAddress(this.handle, str, NATIVE_SYMBOL_PROVIDER);
        }
        throw new UnsatisfiedLinkError("Library has been unloaded");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        return "Native Library <" + this.libraryPath + "@" + this.handle + ">";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static final NativeLibrary getInstance(String str, ClassLoader classLoader) {
        return getInstance(str, (Map<String, ?>) Collections.singletonMap(Library.OPTION_CLASSLOADER, classLoader));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static final synchronized NativeLibrary getProcess(Map<String, ?> map) {
        return getInstance((String) null, map);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Function getFunction(String str, int i) {
        return getFunction(str, i, this.encoding);
    }

    public static final NativeLibrary getInstance(String str, Map<String, ?> map) {
        NativeLibrary nativeLibraryLoadLibrary;
        HashMap map2 = new HashMap(map);
        if (map2.get(Library.OPTION_CALLING_CONVENTION) == null) {
            map2.put(Library.OPTION_CALLING_CONVENTION, 0);
        }
        if ((Platform.isLinux() || Platform.isFreeBSD() || Platform.isAIX()) && Platform.C_LIBRARY_NAME.equals(str)) {
            str = null;
        }
        Map<String, Reference<NativeLibrary>> map3 = libraries;
        synchronized (map3) {
            Reference<NativeLibrary> reference = map3.get(str + map2.toString());
            nativeLibraryLoadLibrary = reference != null ? reference.get() : null;
            if (nativeLibraryLoadLibrary == null) {
                if (str == null) {
                    nativeLibraryLoadLibrary = new NativeLibrary("<process>", null, Native.open(null, openFlags(map2)), map2);
                } else {
                    nativeLibraryLoadLibrary = loadLibrary(str, map2);
                }
                WeakReference weakReference = new WeakReference(nativeLibraryLoadLibrary);
                map3.put(nativeLibraryLoadLibrary.getName() + map2.toString(), weakReference);
                File file = nativeLibraryLoadLibrary.getFile();
                if (file != null) {
                    map3.put(file.getAbsolutePath() + map2.toString(), weakReference);
                    map3.put(file.getName() + map2.toString(), weakReference);
                }
            }
        }
        return nativeLibraryLoadLibrary;
    }

    public Function getFunction(String str, int i, String str2) {
        Function function;
        if (str != null) {
            synchronized (this.functions) {
                String strFunctionKey = functionKey(str, i, str2);
                function = this.functions.get(strFunctionKey);
                if (function == null) {
                    function = new Function(this, str, i, str2);
                    this.functions.put(strFunctionKey, function);
                }
            }
            return function;
        }
        throw new NullPointerException("Function name may not be null");
    }

    public Function getFunction(String str, Method method) {
        FunctionMapper functionMapper = (FunctionMapper) this.options.get(Library.OPTION_FUNCTION_MAPPER);
        if (functionMapper != null) {
            str = functionMapper.getFunctionName(this, method);
        }
        String property = System.getProperty("jna.profiler.prefix", "$$YJP$$");
        if (str.startsWith(property)) {
            str = str.substring(property.length());
        }
        int i = this.callFlags;
        for (Class<?> cls : method.getExceptionTypes()) {
            if (LastErrorException.class.isAssignableFrom(cls)) {
                i |= 64;
            }
        }
        return getFunction(str, i);
    }
}
