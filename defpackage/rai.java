/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.os.SystemClock
 *  android.text.TextUtils
 */
import android.os.SystemClock;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class rai
implements qyz {
    private final Map a = new LinkedHashMap(16, 0.75f, true);
    private long b = 0L;
    private final rar c;

    public rai(rar rar2) {
        this.c = rar2;
    }

    static int e(InputStream inputStream) {
        int n = rai.n(inputStream);
        int n2 = rai.n(inputStream);
        int n3 = rai.n(inputStream);
        return rai.n(inputStream) << 24 | (n | n2 << 8 | n3 << 16);
    }

    static long f(InputStream inputStream) {
        return (long)rai.n(inputStream) & 0xFFL | ((long)rai.n(inputStream) & 0xFFL) << 8 | ((long)rai.n(inputStream) & 0xFFL) << 16 | ((long)rai.n(inputStream) & 0xFFL) << 24 | ((long)rai.n(inputStream) & 0xFFL) << 32 | ((long)rai.n(inputStream) & 0xFFL) << 40 | ((long)rai.n(inputStream) & 0xFFL) << 48 | ((long)rai.n(inputStream) & 0xFFL) << 56;
    }

    static String h(rah rah2) {
        return new String(rai.m(rah2, rai.f(rah2)), "UTF-8");
    }

    static void j(OutputStream outputStream, int n) {
        outputStream.write(n & 0xFF);
        outputStream.write(n >> 8 & 0xFF);
        outputStream.write(n >> 16 & 0xFF);
        outputStream.write(n >> 24 & 0xFF);
    }

    static void k(OutputStream outputStream, long l) {
        outputStream.write((byte)l);
        outputStream.write((byte)(l >>> 8));
        outputStream.write((byte)(l >>> 16));
        outputStream.write((byte)(l >>> 24));
        outputStream.write((byte)(l >>> 32));
        outputStream.write((byte)(l >>> 40));
        outputStream.write((byte)(l >>> 48));
        outputStream.write((byte)(l >>> 56));
    }

    static void l(OutputStream outputStream, String object) {
        object = ((String)object).getBytes("UTF-8");
        int n = ((Object)object).length;
        rai.k(outputStream, n);
        outputStream.write((byte[])object, 0, n);
    }

    static byte[] m(rah rah2, long l) {
        int n;
        long l2 = rah2.a();
        if (l >= 0L && l <= l2 && (long)(n = (int)l) == l) {
            byte[] byArray = new byte[n];
            new DataInputStream(rah2).readFully(byArray);
            return byArray;
        }
        throw new IOException(a.F(l2, l, "streamToBytes length=", ", maxLength="));
    }

    private static int n(InputStream inputStream) {
        int n = inputStream.read();
        if (n != -1) {
            return n;
        }
        throw new EOFException();
    }

    private final void o(String string, rag rag2) {
        Map map = this.a;
        if (!map.containsKey(string)) {
            this.b += rag2.a;
        } else {
            rag rag3 = (rag)map.get(string);
            this.b += rag2.a - rag3.a;
        }
        map.put(string, rag2);
    }

    private final void p(String object) {
        if ((object = (rag)this.a.remove(object)) != null) {
            this.b -= ((rag)object).a;
        }
    }

    private static final String q(String string) {
        int n = string.length() / 2;
        int n2 = string.substring(0, n).hashCode();
        n = string.substring(n).hashCode();
        return String.valueOf(String.valueOf(n2)).concat(String.valueOf(String.valueOf(n)));
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final qyy a(String string) {
        synchronized (this) {
            rah rah2;
            Iterator iterator;
            Object object;
            File file;
            Object object2222222;
            block13: {
                object2222222 = (rag)this.a.get(string);
                if (object2222222 == null) {
                    return null;
                }
                file = this.g(string);
                object = new FileInputStream(file);
                iterator = new Iterator((InputStream)object);
                rah2 = new rah((InputStream)((Object)iterator), file.length());
                object = rag.a((rah)rah2).b;
                if (TextUtils.equals((CharSequence)string, (CharSequence)object)) break block13;
                raa.a("%s: key=%s, found=%s", file.getAbsolutePath(), string, object);
                this.p(string);
                rah2.close();
                return null;
            }
            iterator = (Iterator)rai.m(rah2, rah2.a());
            object = new qyy();
            ((qyy)object).a = (byte[])iterator;
            ((qyy)object).b = ((rag)object2222222).c;
            ((qyy)object).c = ((rag)object2222222).d;
            ((qyy)object).d = ((rag)object2222222).e;
            ((qyy)object).e = ((rag)object2222222).f;
            ((qyy)object).f = ((rag)object2222222).g;
            List list = ((rag)object2222222).h;
            TreeMap<String, String> treeMap = new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
            for (Object object2222222 : list) {
                treeMap.put(((qzh)object2222222).a, ((qzh)object2222222).b);
            }
            ((qyy)object).g = treeMap;
            ((qyy)object).h = DesugarCollections.unmodifiableList(list);
            {
                catch (Throwable throwable) {
                    rah2.close();
                    throw throwable;
                }
            }
            try {
                rah2.close();
                return object;
            }
            catch (IOException iOException) {
                raa.a("%s: %s", file.getAbsolutePath(), iOException.toString());
                this.i(string);
                return null;
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void b() {
        synchronized (this) {
            File file = this.c.a();
            boolean bl = file.exists();
            if (!bl) {
                if (!file.mkdirs()) {
                    raa.b("Unable to create cache dir %s", file.getAbsolutePath());
                    return;
                }
            } else {
                File[] fileArray = file.listFiles();
                if (fileArray != null) {
                    for (int i = 0; i < fileArray.length; ++i) {
                        rah rah2;
                        Object object;
                        long l;
                        file = fileArray[i];
                        try {
                            l = file.length();
                            object = new FileInputStream(file);
                            BufferedInputStream bufferedInputStream = new BufferedInputStream((InputStream)object);
                            rah2 = new rah(bufferedInputStream, l);
                        }
                        catch (IOException iOException) {
                            file.delete();
                            continue;
                        }
                        try {
                            object = rag.a(rah2);
                            ((rag)object).a = l;
                            this.o(((rag)object).b, (rag)object);
                            continue;
                        }
                        finally {
                            rah2.close();
                        }
                    }
                }
            }
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void c(String var1_1, qyy var2_6) {
        synchronized (this) {
            block21: {
                var5_7 = this.b;
                var3_8 = var2_6.a.length;
                if (var5_7 + (long)var3_8 > 0x500000L && (float)var3_8 > 4718592.0f) break block21;
                var16_9 = this.g(var1_1);
                var14_11 = new Iterator<Map.Entry<K, V>>(var16_9);
                var17_10 = new BufferedOutputStream((OutputStream)var14_11);
                var19_13 = var2_6.b;
                var9_14 = var2_6.c;
                var7_15 = var2_6.d;
                var5_7 = var2_6.e;
                var11_16 = var2_6.f;
                var14_11 = var2_6.h;
                if (var14_11 != null) ** GOTO lbl25
                var14_11 = var2_6.g;
                var15_17 = new Iterator<qzh>(var14_11.size());
                for (Map.Entry<K, V> var21_19 : var14_11.entrySet()) {
                    var20_18 = new qzh((String)var21_19.getKey(), (String)var21_19.getValue());
                    var15_17.add(var20_18);
                }
                var14_11 = var15_17;
lbl25:
                // 2 sources

                var18_12 = new rag(var1_1, var19_13, var9_14, var7_15, var5_7, var11_16, (List)var14_11);
                rai.j(var17_10, 538247942);
                rai.l(var17_10, var18_12.b);
                var15_17 = var18_12.c;
                var14_11 = var15_17;
                if (var15_17 == null) {
                    var14_11 = "";
                }
                rai.l(var17_10, (String)var14_11);
                rai.k(var17_10, var18_12.d);
                rai.k(var17_10, var18_12.e);
                rai.k(var17_10, var18_12.f);
                rai.k(var17_10, var18_12.g);
                var14_11 = var18_12.h;
                if (var14_11 != null) {
                    rai.j(var17_10, var14_11.size());
                    var15_17 = var14_11.iterator();
                    while (var15_17.hasNext()) {
                        var14_11 = (qzh)var15_17.next();
                        rai.l(var17_10, var14_11.a);
                        rai.l(var17_10, var14_11.b);
                    }
                } else {
                    rai.j(var17_10, 0);
                }
                var17_10.flush();
                try {
                    var17_10.write(var2_6.a);
                    var17_10.close();
                    var18_12.a = var16_9.length();
                    this.o(var1_1, var18_12);
                    if (this.b < 0x500000L) break block21;
                    var13_20 = raa.b;
                    if (var13_20) {
                        raa.d("Pruning old cache entries.", new Object[0]);
                    }
                    var5_7 = this.b;
                    var7_15 = SystemClock.elapsedRealtime();
                    var14_11 = this.a.entrySet().iterator();
                    var3_8 = 0;
                    ** GOTO lbl72
                    catch (IOException var1_2) {
                        raa.a("%s", new Object[]{var1_2.toString()});
                        var17_10.close();
                        raa.a("Failed to write header for %s", new Object[]{var16_9.getAbsolutePath()});
                        var1_3 = new IOException();
                        throw var1_3;
                        catch (IOException var1_4) {}
                        ** GOTO lbl-1000
lbl72:
                        // 1 sources

                        do {
                            var4_21 = var3_8;
                            if (!var14_11.hasNext()) break;
                            var2_6 = (rag)var14_11.next().getValue();
                            var1_1 = var2_6.b;
                            if (this.g(var1_1).delete()) {
                                this.b -= var2_6.a;
                            } else {
                                raa.a("Could not delete cache entry for key=%s, filename=%s", new Object[]{var1_1, rai.q(var1_1)});
                            }
                            var14_11.remove();
                            var3_8 = var4_21 = var3_8 + 1;
                        } while (!((float)this.b < 4718592.0f));
                        if (var13_20) {
                            raa.d("pruned %d files, %d bytes, %d ms", new Object[]{var4_21, this.b - var5_7, SystemClock.elapsedRealtime() - var7_15});
                            return;
                        }
                        break block21;
                    }
                }
                catch (IOException var1_5) {}
lbl-1000:
                // 2 sources

                {
                    if (!var16_9.delete()) {
                        raa.a("Could not clean up file %s", new Object[]{var16_9.getAbsolutePath()});
                    }
                    if (this.c.a().exists()) break block21;
                    raa.a("Re-initializing cache after external clearing.", new Object[0]);
                    this.a.clear();
                    this.b = 0L;
                    this.b();
                    return;
                }
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void d(String string) {
        synchronized (this) {
            qyy qyy2 = this.a(string);
            if (qyy2 != null) {
                qyy2.f = 0L;
                qyy2.e = 0L;
                this.c(string, qyy2);
                return;
            }
            return;
        }
    }

    public final File g(String string) {
        return new File(this.c.a(), rai.q(string));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void i(String string) {
        synchronized (this) {
            boolean bl = this.g(string).delete();
            this.p(string);
            if (!bl) {
                raa.a("Could not delete cache entry for key=%s, filename=%s", string, rai.q(string));
                return;
            }
            return;
        }
    }
}
