package defpackage;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class etdd implements Closeable, Flushable {
    private static final Pattern e = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    private static final String[] f = new String[128];
    private static final String[] g;
    public final Writer a;
    public boolean b;
    public boolean c;
    public int d;
    private int[] h = new int[32];
    private int i = 0;
    private esxx j;
    private String k;
    private String l;
    private boolean m;
    private String n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        for (int i = 0; i <= 31; i++) {
            f[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = f;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        g = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public etdd(Writer writer) {
        q(6);
        this.d = 2;
        this.c = true;
        this.a = writer;
        b(esxx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int o() {
        int i = this.i;
        if (i != 0) {
            return this.h[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void p() throws IOException {
        if (this.m) {
            return;
        }
        Writer writer = this.a;
        writer.write(this.j.b);
        int i = this.i;
        for (int i2 = 1; i2 < i; i2++) {
            writer.write(this.j.c);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void q(int i) {
        int i2 = this.i;
        int[] iArr = this.h;
        if (i2 == iArr.length) {
            this.h = Arrays.copyOf(iArr, i2 + i2);
        }
        int[] iArr2 = this.h;
        int i3 = this.i;
        this.i = i3 + 1;
        iArr2[i3] = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void r(int i) {
        this.h[this.i - 1] = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void s(String str) throws IOException {
        String str2;
        String[] strArr = this.b ? g : f;
        Writer writer = this.a;
        writer.write(34);
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i2 < i) {
                        writer.write(str, i2, i - i2);
                    }
                    writer.write(str2);
                    i2 = i3;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i2 < i) {
                }
                writer.write(str2);
                i2 = i3;
            }
            i = i3;
        }
        if (i2 < length) {
            writer.write(str, i2, length - i2);
        }
        writer.write(34);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void t(int i, int i2, char c) throws IOException {
        int iO = o();
        if (iO != i2 && iO != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        String str = this.n;
        if (str != null) {
            throw new IllegalStateException("Dangling name: ".concat(str));
        }
        this.i--;
        if (iO == i2) {
            p();
        }
        this.a.write(c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void u(int i, char c) throws IOException {
        a();
        q(i);
        this.a.write(c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() throws IOException {
        int iO = o();
        if (iO == 1) {
            r(2);
            p();
            return;
        }
        if (iO == 2) {
            this.a.append((CharSequence) this.l);
            p();
        } else {
            if (iO == 4) {
                this.a.append((CharSequence) this.k);
                r(5);
                return;
            }
            if (iO != 6) {
                if (iO != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (this.d != 1) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            r(7);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(esxx esxxVar) {
        esxxVar.getClass();
        this.j = esxxVar;
        this.l = ",";
        if (esxxVar.d) {
            this.k = ": ";
            if (esxxVar.b.isEmpty()) {
                this.l = ", ";
            }
        } else {
            this.k = ":";
        }
        boolean z = false;
        if (this.j.b.isEmpty() && this.j.c.isEmpty()) {
            z = true;
        }
        this.m = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() throws IOException {
        if (this.n != null) {
            int iO = o();
            if (iO == 5) {
                this.a.write(this.l);
            } else if (iO != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            p();
            r(4);
            s(this.n);
            this.n = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
        int i = this.i;
        if (i > 1 || (i == 1 && this.h[0] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.i = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(int i) {
        if (i == 0) {
            throw null;
        }
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() throws IOException {
        c();
        u(1, '[');
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() throws IOException {
        c();
        u(3, '{');
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Flushable
    public final void flush() throws IOException {
        if (this.i == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.a.flush();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g() throws IOException {
        t(1, 2, ']');
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h() throws IOException {
        t(3, 5, '}');
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(String str) {
        str.getClass();
        if (this.n != null) {
            throw new IllegalStateException("Already wrote a name, expecting a value.");
        }
        int iO = o();
        if (iO != 3 && iO != 5) {
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        this.n = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j() throws IOException {
        if (this.n != null) {
            if (!this.c) {
                this.n = null;
                return;
            }
            c();
        }
        a();
        this.a.write("null");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(long j) throws IOException {
        c();
        a();
        this.a.write(Long.toString(j));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(Number number) throws IOException {
        if (number == null) {
            j();
            return;
        }
        c();
        String string = number.toString();
        Class<?> cls = number.getClass();
        if (cls != Integer.class && cls != Long.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class) {
            if (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN")) {
                if (this.d != 1) {
                    throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(String.valueOf(string)));
                }
            } else if (cls != Float.class && cls != Double.class && !e.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + String.valueOf(cls) + " is not a valid JSON number: " + string);
            }
        }
        a();
        this.a.append((CharSequence) string);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(String str) throws IOException {
        if (str == null) {
            j();
            return;
        }
        c();
        a();
        s(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n(boolean z) throws IOException {
        c();
        a();
        this.a.write(true != z ? "false" : "true");
    }
}
