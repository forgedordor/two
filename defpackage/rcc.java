package defpackage;

import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rcc implements Closeable {
    public final File a;
    public final File b;
    public final File c;
    public Writer f;
    public int h;
    private final File j;
    public long e = 0;
    public final LinkedHashMap g = new LinkedHashMap(0, 0.75f, true);
    private long m = 0;
    final ThreadPoolExecutor i = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new rby());
    private final Callable n = new rbx(this);
    private final int k = 1;
    public final int d = 1;
    private final long l = 262144000;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rcc(File file) {
        this.a = file;
        this.b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
        this.j = new File(file, "journal.bkp");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void g(File file, File file2, boolean z) throws IOException {
        if (z) {
            d(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void l() {
        if (this.f == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void m(Writer writer) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void n(Writer writer) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized rcb a(String str) {
        l();
        rca rcaVar = (rca) this.g.get(str);
        if (rcaVar != null && rcaVar.e) {
            File[] fileArr = rcaVar.c;
            int length = fileArr.length;
            for (int i = 0; i < length; i = 1) {
                if (fileArr[0].exists()) {
                }
            }
            this.h++;
            this.f.append((CharSequence) "READ");
            this.f.append(' ');
            this.f.append((CharSequence) str);
            this.f.append('\n');
            if (i()) {
                this.i.submit(this.n);
            }
            return new rcb(rcaVar.c);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void b(rbz rbzVar, boolean z) {
        rca rcaVar = rbzVar.a;
        if (rcaVar.f != rbzVar) {
            throw new IllegalStateException();
        }
        if (z && !rcaVar.e) {
            for (int i = 0; i < this.d; i = 1) {
                if (!rbzVar.b[0]) {
                    rbzVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index 0");
                }
                if (!rcaVar.d().exists()) {
                    rbzVar.a();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.d; i2 = 1) {
            File fileD = rcaVar.d();
            if (!z) {
                d(fileD);
            } else if (fileD.exists()) {
                File fileC = rcaVar.c();
                fileD.renameTo(fileC);
                long[] jArr = rcaVar.b;
                long j = jArr[0];
                long length = fileC.length();
                jArr[0] = length;
                this.e = (this.e - j) + length;
            }
        }
        this.h++;
        rcaVar.f = null;
        if (rcaVar.e || z) {
            rcaVar.e = true;
            this.f.append((CharSequence) "CLEAN");
            this.f.append(' ');
            this.f.append((CharSequence) rcaVar.a);
            this.f.append((CharSequence) rcaVar.a());
            this.f.append('\n');
            if (z) {
                this.m++;
            }
        } else {
            LinkedHashMap linkedHashMap = this.g;
            String str = rcaVar.a;
            linkedHashMap.remove(str);
            this.f.append((CharSequence) "REMOVE");
            this.f.append(' ');
            this.f.append((CharSequence) str);
            this.f.append('\n');
        }
        n(this.f);
        if (this.e > this.l || i()) {
            this.i.submit(this.n);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() throws IOException {
        close();
        rcf.b(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.g.values());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            rbz rbzVar = ((rca) arrayList.get(i)).f;
            if (rbzVar != null) {
                rbzVar.a();
            }
        }
        h();
        m(this.f);
        this.f = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() throws IOException {
        String strA;
        String strSubstring;
        rce rceVar = new rce(new FileInputStream(this.b), rcf.a);
        try {
            String strA2 = rceVar.a();
            String strA3 = rceVar.a();
            String strA4 = rceVar.a();
            String strA5 = rceVar.a();
            String strA6 = rceVar.a();
            if (!"libcore.io.DiskLruCache".equals(strA2) || !"1".equals(strA3) || !Integer.toString(this.k).equals(strA4) || !Integer.toString(this.d).equals(strA5) || !"".equals(strA6)) {
                throw new IOException("unexpected journal header: [" + strA2 + ", " + strA3 + ", " + strA5 + ", " + strA6 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    strA = rceVar.a();
                    int iIndexOf = strA.indexOf(32);
                    if (iIndexOf == -1) {
                        throw new IOException("unexpected journal line: ".concat(String.valueOf(strA)));
                    }
                    int i2 = iIndexOf + 1;
                    int iIndexOf2 = strA.indexOf(32, i2);
                    if (iIndexOf2 == -1) {
                        strSubstring = strA.substring(i2);
                        if (iIndexOf == 6) {
                            if (strA.startsWith("REMOVE")) {
                                this.g.remove(strSubstring);
                            } else {
                                iIndexOf = 6;
                            }
                        }
                        i++;
                    } else {
                        strSubstring = strA.substring(i2, iIndexOf2);
                    }
                    LinkedHashMap linkedHashMap = this.g;
                    rca rcaVar = (rca) linkedHashMap.get(strSubstring);
                    if (rcaVar == null) {
                        rcaVar = new rca(this, strSubstring);
                        linkedHashMap.put(strSubstring, rcaVar);
                    }
                    if (iIndexOf2 != -1 && iIndexOf == 5) {
                        if (!strA.startsWith("CLEAN")) {
                            iIndexOf = 5;
                            if (iIndexOf2 == -1) {
                                if (iIndexOf2 == -1) {
                                    break;
                                } else {
                                    break;
                                }
                            }
                        } else {
                            String[] strArrSplit = strA.substring(iIndexOf2 + 1).split(" ");
                            rcaVar.e = true;
                            rcaVar.f = null;
                            if (strArrSplit.length != rcaVar.g.d) {
                                throw rca.e(strArrSplit);
                            }
                            for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                                try {
                                    rcaVar.b[i3] = Long.parseLong(strArrSplit[i3]);
                                } catch (NumberFormatException unused) {
                                    throw rca.e(strArrSplit);
                                }
                            }
                        }
                    } else if (iIndexOf2 == -1 || iIndexOf != 5 || !strA.startsWith("DIRTY")) {
                        if (iIndexOf2 == -1 || iIndexOf != 4 || !strA.startsWith("READ")) {
                            break;
                        }
                    } else {
                        rcaVar.f = new rbz(this, rcaVar);
                    }
                    i++;
                } catch (EOFException unused2) {
                    this.h = i - this.g.size();
                    if (rceVar.b == -1) {
                        f();
                    } else {
                        this.f = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), rcf.a));
                    }
                    rcf.a(rceVar);
                    return;
                }
            }
            throw new IOException("unexpected journal line: ".concat(String.valueOf(strA)));
        } catch (Throwable th) {
            rcf.a(rceVar);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void f() {
        Writer writer = this.f;
        if (writer != null) {
            m(writer);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), rcf.a));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.k));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.d));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (rca rcaVar : this.g.values()) {
                if (rcaVar.f != null) {
                    bufferedWriter.write(a.a(rcaVar.a, "DIRTY ", "\n"));
                } else {
                    bufferedWriter.write("CLEAN " + rcaVar.a + rcaVar.a() + "\n");
                }
            }
            m(bufferedWriter);
            File file = this.b;
            if (file.exists()) {
                g(file, this.j, true);
            }
            g(this.c, file, false);
            this.j.delete();
            this.f = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), rcf.a));
        } catch (Throwable th) {
            m(bufferedWriter);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h() {
        while (this.e > this.l) {
            k((String) ((Map.Entry) this.g.entrySet().iterator().next()).getKey());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean i() {
        int i = this.h;
        return i >= 2000 && i >= this.g.size();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized rbz j(String str) {
        l();
        LinkedHashMap linkedHashMap = this.g;
        rca rcaVar = (rca) linkedHashMap.get(str);
        if (rcaVar == null) {
            rcaVar = new rca(this, str);
            linkedHashMap.put(str, rcaVar);
        } else if (rcaVar.f != null) {
            return null;
        }
        rbz rbzVar = new rbz(this, rcaVar);
        rcaVar.f = rbzVar;
        this.f.append((CharSequence) "DIRTY");
        this.f.append(' ');
        this.f.append((CharSequence) str);
        this.f.append('\n');
        n(this.f);
        return rbzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void k(String str) {
        l();
        LinkedHashMap linkedHashMap = this.g;
        rca rcaVar = (rca) linkedHashMap.get(str);
        if (rcaVar != null && rcaVar.f == null) {
            for (int i = 0; i < this.d; i = 1) {
                File fileC = rcaVar.c();
                if (fileC.exists() && !fileC.delete()) {
                    throw new IOException("failed to delete ".concat(String.valueOf(String.valueOf(fileC))));
                }
                long j = this.e;
                long[] jArr = rcaVar.b;
                this.e = j - jArr[0];
                jArr[0] = 0;
            }
            this.h++;
            this.f.append((CharSequence) "REMOVE");
            this.f.append(' ');
            this.f.append((CharSequence) str);
            this.f.append('\n');
            linkedHashMap.remove(str);
            if (i()) {
                this.i.submit(this.n);
            }
        }
    }
}
