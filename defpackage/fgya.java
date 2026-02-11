/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.PrintStream;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xbill.DNS2.ResolverConfig;

public final class fgya {
    static Class a;
    private static fgzk e;
    private static fgyu[] f;
    private static Map g;
    private static int h;
    public fgzk b;
    public fgwr c;
    public int d;
    private fgyu[] i;
    private int j;
    private fgyu k;
    private int l;
    private boolean m;
    private int n;
    private boolean o;
    private boolean p;
    private boolean q;
    private List r;
    private fgzh[] s;
    private int t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private boolean z;

    static {
        fgya.c();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public fgya(String var1_1, int var2_3) {
        block9: {
            var1_1 = fgyu.e((String)var1_1, null);
            super();
            fhag.b(var2_3);
            fgwy.b(1);
            if (var2_3 == 41) ** GOTO lbl-1000
            switch (var2_3) {
                default: {
                    break;
                }
                case 249: 
                case 250: 
                case 251: 
                case 252: 
                case 253: 
                case 254: 
                case 255: lbl-1000:
                // 2 sources

                {
                    if (var2_3 != 255) break block9;
                }
            }
            this.k = var1_1;
            this.l = var2_3;
            this.d = 1;
            var3_4 = fgya.a;
            var1_1 = var3_4;
            if (var3_4 == null) {
                try {
                    fgya.a = var1_1 = Class.forName("fgya");
                }
                catch (ClassNotFoundException var1_2) {
                    throw new NoClassDefFoundError().initCause(var1_2);
                }
            }
            synchronized (var1_1) {
                this.b = fgya.b();
                this.i = fgya.d();
                this.c = fgya.f();
            }
            this.j = 3;
            this.m = fgyz.a("verbose");
            this.t = -1;
            return;
        }
        throw new IllegalArgumentException("Cannot query for meta-types other than ANY");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static fgzk b() {
        synchronized (fgya.class) {
            return e;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void c() {
        synchronized (fgya.class) {
            block7: {
                var2 = new HashMap<K, V>();
                fgya.e = var2;
                fgya.f = ResolverConfig.b().c;
                fgya.g = var2 = new HashMap<K, V>();
                var0_5 = var1_4 = ResolverConfig.b().d;
                if (var1_4 < 0) {
                    var0_5 = 1;
                }
                fgya.h = var0_5;
                ** GOTO lbl15
                {
                    catch (Throwable var2_1) {
                        break block7;
                    }
lbl15:
                    // 1 sources

                    return;
                    catch (UnknownHostException var2_2) {}
                    {
                        var2_3 = new RuntimeException("Failed to initialize resolver");
                        throw var2_3;
                    }
                }
            }
            throw var2_1;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static fgyu[] d() {
        synchronized (fgya.class) {
            return f;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static fgwr f() {
        synchronized (fgya.class) {
            fgwy.b(1);
            fgwr fgwr2 = (fgwr)g.get(fgyj.b(1));
            if (fgwr2 == null) {
                fgwr2 = new fgwr(null);
                g.put(fgyj.b(1), fgwr2);
                return fgwr2;
            }
            return fgwr2;
        }
    }

    private final void g(fgyu fgyu2, fgyu fgyu3) {
        int n;
        this.o = true;
        this.v = false;
        this.w = false;
        this.x = false;
        this.u = false;
        this.z = false;
        this.n = n = this.n + 1;
        if (n < 6 && !fgyu2.equals(fgyu3)) {
            if (this.r == null) {
                this.r = new ArrayList();
            }
            this.r.add(fgyu3);
            this.h(fgyu2);
            return;
        }
        this.t = 1;
        this.p = true;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void h(fgyu fgyu2) {
        void var12_33;
        Object object;
        Object object2;
        block36: {
            void var12_29;
            int n;
            HashSet hashSet;
            boolean bl;
            boolean bl2;
            fgwr fgwr2;
            int n2;
            fgyi fgyi2;
            block32: {
                block45: {
                    fgze[] fgzeArray;
                    int n3;
                    block43: {
                        void var12_23;
                        void var12_18;
                        block44: {
                            Object object3;
                            fgzh fgzh2;
                            block35: {
                                block34: {
                                    block33: {
                                        fgyi fgyi3;
                                        block30: {
                                            object2 = this.c.b(fgyu2, this.l, this.j);
                                            if (this.m) {
                                                PrintStream printStream = System.err;
                                                object = new StringBuffer("lookup ");
                                                ((StringBuffer)object).append(fgyu2);
                                                ((StringBuffer)object).append(" ");
                                                ((StringBuffer)object).append(fhag.a(this.l));
                                                printStream.println(((StringBuffer)object).toString());
                                                System.err.println(object2);
                                            }
                                            this.i(fgyu2, (fgzt)object2);
                                            if (this.p) return;
                                            if (this.q) {
                                                return;
                                            }
                                            object = fgzh.l(fgyu2, this.l, this.d);
                                            fgyi3 = new fgyi();
                                            fgyi3.a.i();
                                            fgyi3.a.f(7);
                                            fgyi3.d((fgzh)object, 0);
                                            try {
                                                fgyi2 = this.b.a(fgyi3);
                                                n2 = fgyi2.a.d();
                                                if (n2 == 0 || n2 == 3) break block30;
                                                this.v = true;
                                            }
                                            catch (IOException iOException) {
                                                if (iOException instanceof InterruptedIOException) {
                                                    this.x = true;
                                                    return;
                                                }
                                                this.w = true;
                                            }
                                            fgzg.b(n2);
                                            return;
                                        }
                                        if (!fgyi3.c().equals(fgyi2.c())) {
                                            this.v = true;
                                            return;
                                        }
                                        fgwr2 = this.c;
                                        bl2 = fgyi2.a.g(5);
                                        fgzh2 = fgyi2.c();
                                        n2 = fgyi2.a.d();
                                        bl = fgyz.a("verbosecache");
                                        n3 = n2;
                                        if (n2 == 0) break block33;
                                        if (n2 != 3) break block34;
                                        n3 = 3;
                                    }
                                    if (fgzh2 != null) break block35;
                                }
                                object = null;
                                break block36;
                                return;
                            }
                            fgyu fgyu3 = fgzh2.f;
                            n2 = fgzh2.g;
                            int n4 = fgzh2.h;
                            hashSet = new HashSet();
                            fgzeArray = fgyi2.e(1);
                            object = fgyu3;
                            int n5 = 0;
                            Object var12_8 = null;
                            boolean bl3 = false;
                            while (true) {
                                block31: {
                                    void var15_56;
                                    block42: {
                                        void var12_9;
                                        block37: {
                                            int n6;
                                            int n7;
                                            block41: {
                                                void var12_14;
                                                block40: {
                                                    block39: {
                                                        block38: {
                                                            n = n2;
                                                            object2 = var12_9;
                                                            if (n5 >= fgzeArray.length) break;
                                                            if (fgzeArray[n5].d() != n4) break block37;
                                                            n7 = fgzeArray[n5].c();
                                                            object3 = fgzeArray[n5].g();
                                                            n6 = fgwr.g(1, bl2);
                                                            if (n7 == n2) break block38;
                                                            n = 255;
                                                            if (n2 == 255) break block39;
                                                            n = n2;
                                                            break block40;
                                                        }
                                                        n = n2;
                                                    }
                                                    if (!((fgyu)object3).equals(object)) break block40;
                                                    fgwr2.d(fgzeArray[n5], n6);
                                                    object2 = var12_9;
                                                    if (object == fgyu3) {
                                                        void var12_11;
                                                        if (var12_9 == null) {
                                                            fgzt fgzt2 = new fgzt(6);
                                                        }
                                                        var12_11.a(fgzeArray[n5]);
                                                        object2 = var12_11;
                                                    }
                                                    fgwr.f(fgzeArray[n5], hashSet);
                                                    bl3 = true;
                                                    Object object4 = object2;
                                                    break block31;
                                                }
                                                if (n7 != 5 || !((fgyu)object3).equals(object)) break block41;
                                                fgwr2.d(fgzeArray[n5], n6);
                                                if (object == fgyu3) {
                                                    fgzt fgzt3 = new fgzt(4, fgzeArray[n5]);
                                                }
                                                fgyu fgyu4 = ((fgwm)fgzeArray[n5].h()).a;
                                                object2 = var12_14;
                                                break block42;
                                            }
                                            fgze[] fgzeArray2 = object;
                                            object2 = var12_9;
                                            if (n7 == 39) {
                                                fgze[] fgzeArray3 = object;
                                                object2 = var12_9;
                                                if (((fgyu)object).k((fgyu)object3)) {
                                                    fgwr2.d(fgzeArray[n5], n6);
                                                    if (object == fgyu3) {
                                                        fgzt fgzt4 = new fgzt(5, fgzeArray[n5]);
                                                    }
                                                    object2 = (fgxb)fgzeArray[n5].h();
                                                    try {
                                                        object = object2 = ((fgyu)object).d((fgxb)object2);
                                                        break block31;
                                                    }
                                                    catch (fgyv fgyv2) {
                                                        object2 = var12_9;
                                                        break;
                                                    }
                                                }
                                            }
                                            break block42;
                                        }
                                        fgze[] fgzeArray4 = object;
                                        object2 = var12_9;
                                    }
                                    object = var15_56;
                                    Object object5 = object2;
                                }
                                ++n5;
                            }
                            object3 = fgyi2.e(2);
                            fgzeArray = null;
                            Object var12_17 = null;
                            for (n2 = 0; n2 < ((fgze[])object3).length; ++n2) {
                                void var15_66;
                                void var16_47;
                                if (object3[n2].c() == 6 && ((fgyu)object).k(object3[n2].g())) {
                                    Object object6 = object3[n2];
                                    fgze[] fgzeArray5 = fgzeArray;
                                } else {
                                    fgze[] fgzeArray6 = fgzeArray;
                                    void var15_63 = var12_18;
                                    if (object3[n2].c() == 2) {
                                        fgze[] fgzeArray7 = fgzeArray;
                                        void var15_64 = var12_18;
                                        if (((fgyu)object).k(((fgze)object3[n2]).g())) {
                                            Object object7 = object3[n2];
                                            void var15_65 = var12_18;
                                        }
                                    }
                                }
                                fgzeArray = var16_47;
                                void var12_19 = var15_66;
                            }
                            if (bl3) break block43;
                            if (n3 == 3) {
                                n = 0;
                            }
                            if (n3 == 3 || var12_18 != null || fgzeArray == null) break block44;
                            fgwr2.d((fgze)fgzeArray, fgwr.g(2, bl2));
                            fgwr.f((fgze)fgzeArray, hashSet);
                            if (object2 != null) break block45;
                            fgzt fgzt5 = new fgzt(3, (fgze)fgzeArray);
                            break block32;
                        }
                        n2 = fgwr.g(2, bl2);
                        if (var12_18 != null) {
                            fgzo fgzo2 = (fgzo)var12_18.h();
                        } else {
                            Object var12_22 = null;
                        }
                        fgwr2.c((fgyu)object, n, (fgzo)var12_23, n2);
                        if (object2 != null) break block45;
                        if (n3 == 3) {
                            fgzt fgzt6 = fgzt.b;
                            break block32;
                        } else {
                            fgzt fgzt7 = fgzt.c;
                        }
                        break block32;
                    }
                    if (n3 == 0 && fgzeArray != null) {
                        fgwr2.d((fgze)fgzeArray, fgwr.g(2, bl2));
                        fgwr.f((fgze)fgzeArray, hashSet);
                    }
                }
                Object object8 = object2;
            }
            object = fgyi2.e(3);
            for (n2 = 0; n2 < ((fgze[])object).length; ++n2) {
                n = object[n2].c();
                if (n != 1 && n != 28 && n != 38 || !hashSet.contains(object[n2].g())) continue;
                n = fgwr.g(3, bl2);
                fgwr2.d((fgze)object[n2], n);
            }
            object = var12_29;
            if (bl) {
                object2 = System.out;
                object = new StringBuffer("addMessage: ");
                ((StringBuffer)object).append(var12_29);
                ((PrintStream)object2).println(((StringBuffer)object).toString());
                object = var12_29;
            }
        }
        Comparable<StringBuffer> comparable = object;
        if (object == null) {
            fgzt fgzt8 = this.c.b(fgyu2, this.l, this.j);
        }
        if (this.m) {
            object = System.err;
            object2 = new StringBuffer("queried ");
            ((StringBuffer)object2).append(fgyu2);
            ((StringBuffer)object2).append(" ");
            ((StringBuffer)object2).append(fhag.a(this.l));
            ((PrintStream)object).println(((StringBuffer)object2).toString());
            System.err.println(var12_33);
        }
        this.i(fgyu2, (fgzt)var12_33);
    }

    private final void i(fgyu fgzeArray, fgzt object) {
        block15: {
            block14: {
                int n;
                block13: {
                    n = ((fgzt)object).d;
                    if (n == 6) {
                        fgzeArray = (List)((fgzt)object).e;
                        fgzeArray = fgzeArray.toArray(new fgze[fgzeArray.size()]);
                        object = new ArrayList();
                        for (n = 0; n < fgzeArray.length; ++n) {
                            Iterator iterator = fgzeArray[n].f();
                            while (iterator.hasNext()) {
                                object.add(iterator.next());
                            }
                        }
                        this.t = 0;
                        this.s = object.toArray(new fgzh[object.size()]);
                        this.p = true;
                        return;
                    }
                    if (n != 1) break block13;
                    this.u = true;
                    this.q = true;
                    if (this.n > 0) {
                        this.t = 3;
                        this.p = true;
                        return;
                    }
                    break block14;
                }
                if (n == 2) break block15;
                if (n == 4) {
                    this.g(((fgwm)((fgze)((fgzt)object).e).h()).a, (fgyu)fgzeArray);
                    return;
                }
                if (n == 5) {
                    object = (fgxb)((fgze)((fgzt)object).e).h();
                    try {
                        this.g(fgzeArray.d((fgxb)object), (fgyu)fgzeArray);
                        return;
                    }
                    catch (fgyv fgyv2) {
                        this.t = 1;
                        this.p = true;
                        return;
                    }
                }
                if (n == 3) {
                    this.z = true;
                }
            }
            return;
        }
        this.t = 4;
        this.s = null;
        this.p = true;
    }

    private final void j(fgyu fgyu2, fgyu fgyu3) {
        this.q = false;
        fgyu fgyu4 = fgyu2;
        if (fgyu3 != null) {
            try {
                fgyu4 = fgyu.c(fgyu2, fgyu3);
            }
            catch (fgyv fgyv2) {
                this.y = true;
                return;
            }
        }
        this.h(fgyu4);
    }

    public final int a() {
        StringBuffer stringBuffer;
        int n;
        if (this.p && (n = this.t) != -1) {
            return n;
        }
        StringBuffer stringBuffer2 = new StringBuffer("Lookup of ");
        stringBuffer2.append(this.k);
        stringBuffer2.append(" ");
        stringBuffer2 = new StringBuffer(stringBuffer2.toString());
        if (this.d != 1) {
            stringBuffer = new StringBuffer();
            stringBuffer.append(fgwy.a(this.d));
            stringBuffer.append(" ");
            stringBuffer2.append(stringBuffer.toString());
        }
        stringBuffer = new StringBuffer();
        stringBuffer.append(fhag.a(this.l));
        stringBuffer.append(" isn't done");
        stringBuffer2.append(stringBuffer.toString());
        throw new IllegalStateException(stringBuffer2.toString());
    }

    /*
     * Enabled aggressive block sorting
     */
    public final fgzh[] e() {
        boolean bl = this.p;
        int n = 0;
        if (bl) {
            this.n = 0;
            this.o = false;
            this.p = false;
            this.q = false;
            this.r = null;
            this.s = null;
            this.t = -1;
            this.u = false;
            this.v = false;
            this.w = false;
            this.x = false;
            this.y = false;
            this.z = false;
        }
        if (this.k.j()) {
            this.j(this.k, null);
        } else if (this.i == null) {
            this.j(this.k, fgyu.a);
        } else {
            fgyu[] fgyuArray;
            if (this.k.a() > h) {
                this.j(this.k, fgyu.a);
            }
            if (this.p) return this.s;
            while (n < (fgyuArray = this.i).length) {
                this.j(this.k, fgyuArray[n]);
                if (this.p) return this.s;
                if (this.o) break;
                ++n;
            }
        }
        if (this.p) return this.s;
        if (this.v || this.x || this.w) {
            this.t = 2;
        } else if (this.u) {
            this.t = 3;
        } else {
            if (!this.z) {
                if (!this.y) return this.s;
            }
            this.t = 1;
        }
        this.p = true;
        return this.s;
    }
}
