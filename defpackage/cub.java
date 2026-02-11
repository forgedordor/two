package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public class cub {
    public final cwg a;
    public final cwf b;
    private final int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cub(int i) {
        this.c = i;
        if (i <= 0) {
            cwh.a("maxSize <= 0");
        }
        this.a = new cwg(0);
        this.b = new cwf();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void a(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected static final void g(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected Object b(Object obj) {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(Object obj) {
        Object objA;
        obj.getClass();
        synchronized (this.b) {
            Object obj2 = this.a.a.get(obj);
            if (obj2 != null) {
                this.h++;
                return obj2;
            }
            this.i++;
            Object objB = b(obj);
            if (objB == null) {
                return null;
            }
            synchronized (this.b) {
                this.f++;
                cwg cwgVar = this.a;
                objA = cwgVar.a(obj, objB);
                if (objA != null) {
                    cwgVar.a(obj, objA);
                } else {
                    int i = this.d;
                    a(obj, objB);
                    this.d = i + 1;
                }
            }
            if (objA != null) {
                g(obj, objB);
                return objA;
            }
            f(this.c);
            return objB;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object d(Object obj, Object obj2) {
        Object objA;
        obj.getClass();
        obj2.getClass();
        synchronized (this.b) {
            this.e++;
            int i = this.d;
            a(obj, obj2);
            this.d = i + 1;
            objA = this.a.a(obj, obj2);
            if (objA != null) {
                int i2 = this.d;
                a(obj, objA);
                this.d = i2 - 1;
            }
        }
        if (objA != null) {
            g(obj, objA);
        }
        f(this.c);
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object e(Object obj) {
        Object objB;
        synchronized (this.b) {
            objB = this.a.b(obj);
            if (objB != null) {
                int i = this.d;
                a(obj, objB);
                this.d = i - 1;
            }
        }
        if (objB != null) {
            g(obj, objB);
        }
        return objB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i) {
        Object key;
        Object value;
        while (true) {
            synchronized (this.b) {
                if (this.d < 0 || (this.a.d() && this.d != 0)) {
                    cwh.b("LruCache.sizeOf() is reporting inconsistent results!");
                }
                if (this.d <= i) {
                    break;
                }
                cwg cwgVar = this.a;
                if (cwgVar.d()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) fcva.O(cwgVar.c());
                if (entry == null) {
                    return;
                }
                key = entry.getKey();
                value = entry.getValue();
                cwgVar.b(key);
                int i2 = this.d;
                a(key, value);
                this.d = i2 - 1;
                this.g++;
            }
            g(key, value);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        String str;
        synchronized (this.b) {
            int i = this.h;
            int i2 = this.i + i;
            str = "LruCache[maxSize=" + this.c + ",hits=" + this.h + ",misses=" + this.i + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
        }
        return str;
    }
}
