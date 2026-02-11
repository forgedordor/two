/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

final class evuk<T>
implements evuz<T> {
    public static final int[] a = new int[0];
    public static final Unsafe b = evvz.j();
    private final int[] c;
    private final Object[] d;
    private final int e;
    private final int f;
    private final evuh g;
    private final boolean h;
    private final boolean i;
    private final int[] j;
    private final int k;
    private final int l;
    private final evvs m;
    private final evrs n;

    public evuk(int[] nArray, Object[] objectArray, int n, int n2, evuh evuh2, int[] nArray2, int n3, int n4, evvs evvs2, evrs evrs2) {
        boolean bl;
        this.c = nArray;
        this.d = objectArray;
        this.e = n;
        this.f = n2;
        this.i = evuh2 instanceof evsn;
        boolean bl2 = bl = false;
        if (evrs2 != null) {
            bl2 = bl;
            if (evuh2 instanceof evsi) {
                bl2 = true;
            }
        }
        this.h = bl2;
        this.j = nArray2;
        this.k = n3;
        this.l = n4;
        this.m = evvs2;
        this.n = evrs2;
        this.g = evuh2;
    }

    private final Object A(Object object, int n, Object object2, evvs evvs2, Object object3) {
        evsv evsv2;
        int n2 = this.p(n);
        if ((object = evvz.h(object, evuk.w(this.v(n)))) == null || (evsv2 = this.y(n)) == null) {
            return object2;
        }
        object = (evub)object;
        evtz evtz2 = evuc.a(this.B(n));
        Iterator iterator = object.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            if (evsv2.a((Integer)entry.getValue())) continue;
            object = object2;
            if (object2 == null) {
                object = evvs2.a(object3);
            }
            n = evua.a(evtz2, entry.getKey(), entry.getValue());
            object2 = evqs.b;
            object2 = new byte[n];
            evrf evrf2 = evrf.ab((byte[])object2);
            try {
                evua.b(evrf2, evtz2, entry.getKey(), entry.getValue());
                evvs2.f(object, n2, evqo.a(evrf2, (byte[])object2));
                iterator.remove();
                object2 = object;
            }
            catch (IOException iOException) {
                throw new RuntimeException(iOException);
            }
        }
        return object2;
    }

    private final Object B(int n) {
        return this.d[(n /= 3) + n];
    }

    private final Object C(Object object, int n) {
        evuz evuz2 = this.z(n);
        long l = evuk.w(this.v(n));
        if (!this.O(object, n)) {
            return evuz2.e();
        }
        if (evuk.R(object = b.getObject(object, l))) {
            return object;
        }
        Object object2 = evuz2.e();
        if (object != null) {
            evuz2.h(object2, object);
        }
        return object2;
    }

    private final Object D(Object object, int n, int n2) {
        evuz evuz2 = this.z(n2);
        if (!this.S(object, n, n2)) {
            return evuz2.e();
        }
        if (evuk.R(object = b.getObject(object, evuk.w(this.v(n2))))) {
            return object;
        }
        Object object2 = evuz2.e();
        if (object != null) {
            evuz2.h(object2, object);
        }
        return object2;
    }

    private static void E(Object object) {
        if (evuk.R(object)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(String.valueOf(object))));
    }

    private final void F(Object object, Object object2, int n) {
        if (!this.O(object2, n)) {
            return;
        }
        Unsafe unsafe = b;
        long l = evuk.w(this.v(n));
        Object object3 = unsafe.getObject(object2, l);
        if (object3 != null) {
            Object object4;
            evuz evuz2 = this.z(n);
            if (!this.O(object, n)) {
                if (!evuk.R(object3)) {
                    unsafe.putObject(object, l, object3);
                } else {
                    object2 = evuz2.e();
                    evuz2.h(object2, object3);
                    unsafe.putObject(object, l, object2);
                }
                this.I(object, n);
                return;
            }
            object2 = object4 = unsafe.getObject(object, l);
            if (!evuk.R(object4)) {
                object2 = evuz2.e();
                evuz2.h(object2, object4);
                unsafe.putObject(object, l, object2);
            }
            evuz2.h(object2, object3);
            return;
        }
        n = this.p(n);
        object = object2.toString();
        object2 = new StringBuilder("Source subfield ");
        ((StringBuilder)object2).append(n);
        ((StringBuilder)object2).append(" is present but null: ");
        ((StringBuilder)object2).append((String)object);
        throw new IllegalStateException(((StringBuilder)object2).toString());
    }

    private final void G(Object object, Object object2, int n) {
        int n2 = this.p(n);
        if (!this.S(object2, n2, n)) {
            return;
        }
        Unsafe unsafe = b;
        long l = evuk.w(this.v(n));
        Object object3 = unsafe.getObject(object2, l);
        if (object3 != null) {
            Object object4;
            evuz evuz2 = this.z(n);
            if (!this.S(object, n2, n)) {
                if (!evuk.R(object3)) {
                    unsafe.putObject(object, l, object3);
                } else {
                    object2 = evuz2.e();
                    evuz2.h(object2, object3);
                    unsafe.putObject(object, l, object2);
                }
                this.J(object, n2, n);
                return;
            }
            object2 = object4 = unsafe.getObject(object, l);
            if (!evuk.R(object4)) {
                object2 = evuz2.e();
                evuz2.h(object2, object4);
                unsafe.putObject(object, l, object2);
            }
            evuz2.h(object2, object3);
            return;
        }
        n = this.p(n);
        object2 = object2.toString();
        object = new StringBuilder("Source subfield ");
        ((StringBuilder)object).append(n);
        ((StringBuilder)object).append(" is present but null: ");
        ((StringBuilder)object).append((String)object2);
        throw new IllegalStateException(((StringBuilder)object).toString());
    }

    private final void H(Object object, int n, evut evut2) {
        if (evuk.N(n)) {
            evvz.u(object, evuk.w(n), evut2.v());
            return;
        }
        if (this.i) {
            evvz.u(object, evuk.w(n), evut2.u());
            return;
        }
        evvz.u(object, evuk.w(n), evut2.o());
    }

    private final void I(Object object, int n) {
        long l = 0xFFFFF & (n = this.s(n));
        if (l == 1048575L) {
            return;
        }
        evvz.s(object, l, 1 << (n >>> 20) | evvz.d(object, l));
    }

    private final void J(Object object, int n, int n2) {
        evvz.s(object, this.s(n2) & 0xFFFFF, n);
    }

    private final void K(Object object, int n, Object object2) {
        b.putObject(object, evuk.w(this.v(n)), object2);
        this.I(object, n);
    }

    private final void L(Object object, int n, int n2, Object object2) {
        b.putObject(object, evuk.w(this.v(n2)), object2);
        this.J(object, n, n2);
    }

    private final boolean M(Object object, Object object2, int n) {
        return this.O(object, n) == this.O(object2, n);
    }

    private static boolean N(int n) {
        return (n & 0x20000000) != 0;
    }

    private final boolean O(Object object, int n) {
        int n2 = this.s(n);
        long l = 0xFFFFF & n2;
        if (l == 1048575L) {
            n = this.v(n);
            l = evuk.w(n);
            switch (evuk.u(n)) {
                default: {
                    throw new IllegalArgumentException();
                }
                case 17: {
                    return evvz.h(object, l) != null;
                }
                case 16: {
                    return evvz.f(object, l) != 0L;
                }
                case 15: {
                    return evvz.d(object, l) != 0;
                }
                case 14: {
                    return evvz.f(object, l) != 0L;
                }
                case 13: {
                    return evvz.d(object, l) != 0;
                }
                case 12: {
                    return evvz.d(object, l) != 0;
                }
                case 11: {
                    return evvz.d(object, l) != 0;
                }
                case 10: {
                    return !evqs.b.equals(evvz.h(object, l));
                }
                case 9: {
                    return evvz.h(object, l) != null;
                }
                case 8: {
                    object = evvz.h(object, l);
                    if (object instanceof String) {
                        return !((String)object).isEmpty();
                    }
                    if (object instanceof evqs) {
                        return !evqs.b.equals(object);
                    }
                    throw new IllegalArgumentException();
                }
                case 7: {
                    return evvz.w(object, l);
                }
                case 6: {
                    return evvz.d(object, l) != 0;
                }
                case 5: {
                    return evvz.f(object, l) != 0L;
                }
                case 4: {
                    return evvz.d(object, l) != 0;
                }
                case 3: {
                    return evvz.f(object, l) != 0L;
                }
                case 2: {
                    return evvz.f(object, l) != 0L;
                }
                case 1: {
                    return Float.floatToRawIntBits(evvz.c(object, l)) != 0;
                }
                case 0: 
            }
            return Double.doubleToRawLongBits(evvz.b(object, l)) != 0L;
        }
        return (evvz.d(object, l) & 1 << (n2 >>> 20)) != 0;
    }

    private final boolean P(Object object, int n, int n2, int n3, int n4) {
        if (n2 == 1048575) {
            return this.O(object, n);
        }
        return (n3 & n4) != 0;
    }

    private static boolean Q(Object object, int n, evuz evuz2) {
        return evuz2.l(evvz.h(object, evuk.w(n)));
    }

    private static boolean R(Object object) {
        if (object == null) {
            return false;
        }
        if (object instanceof evsn) {
            return ((evsn)object).isMutable();
        }
        return true;
    }

    private final boolean S(Object object, int n, int n2) {
        return evvz.d(object, this.s(n2) & 0xFFFFF) == n;
    }

    private static boolean T(Object object, long l) {
        return (Boolean)evvz.h(object, l);
    }

    private static final int U(byte[] byArray, int n, int n2, evwh evwh2, Class clazz, evqf evqf2) {
        evwh evwh3 = evwh.a;
        switch (evwh2.ordinal()) {
            default: {
                throw new RuntimeException("unsupported field type.");
            }
            case 17: {
                n = evqg.w(byArray, n, evqf2);
                evqf2.c = evqz.J(evqf2.b);
                return n;
            }
            case 16: {
                n = evqg.t(byArray, n, evqf2);
                evqf2.c = evqz.H(evqf2.a);
                return n;
            }
            case 11: {
                return evqg.c(byArray, n, evqf2);
            }
            case 10: {
                return evqg.f(evuq.a.a(clazz), byArray, n, n2, evqf2);
            }
            case 8: {
                return evqg.r(byArray, n, evqf2);
            }
            case 7: {
                n = evqg.w(byArray, n, evqf2);
                boolean bl = evqf2.b != 0L;
                evqf2.c = bl;
                return n;
            }
            case 6: 
            case 14: {
                evqf2.c = evqg.d(byArray, n);
                return n + 4;
            }
            case 5: 
            case 15: {
                evqf2.c = evqg.A(byArray, n);
                return n + 8;
            }
            case 4: 
            case 12: 
            case 13: {
                n = evqg.t(byArray, n, evqf2);
                evqf2.c = evqf2.a;
                return n;
            }
            case 2: 
            case 3: {
                n = evqg.w(byArray, n, evqf2);
                evqf2.c = evqf2.b;
                return n;
            }
            case 1: {
                evqf2.c = Float.valueOf(evqg.b(byArray, n));
                return n + 4;
            }
            case 0: 
        }
        evqf2.c = evqg.a(byArray, n);
        return n + 8;
    }

    private static final void V(int n, Object object, evrg evrg2) {
        if (object instanceof String) {
            evrg2.q(n, (String)object);
            return;
        }
        evrg2.b(n, (evqs)object);
    }

    static evvt d(Object object) {
        evsn evsn2 = (evsn)object;
        evvt evvt2 = evsn2.unknownFields;
        object = evvt2;
        if (evvt2 == evvt.a) {
            evsn2.unknownFields = object = new evvt();
        }
        return object;
    }

    public static Field f(Class object, String string) {
        try {
            Field field = ((Class)object).getDeclaredField(string);
            return field;
        }
        catch (NoSuchFieldException noSuchFieldException) {
            Object[] object2 = ((Class)object).getDeclaredFields();
            int n = object2.length;
            for (int i = 0; i < n; ++i) {
                Field field = object2[i];
                if (!string.equals(field.getName())) continue;
                return field;
            }
            object = ((Class)object).getName();
            String string2 = Arrays.toString(object2);
            StringBuilder stringBuilder = new StringBuilder("Field ");
            stringBuilder.append(string);
            stringBuilder.append(" for ");
            stringBuilder.append((String)object);
            stringBuilder.append(" not found. Known fields are ");
            stringBuilder.append(string2);
            throw new RuntimeException(stringBuilder.toString(), noSuchFieldException);
        }
    }

    private static double n(Object object, long l) {
        return (Double)evvz.h(object, l);
    }

    private static float o(Object object, long l) {
        return ((Float)evvz.h(object, l)).floatValue();
    }

    private final int p(int n) {
        return this.c[n];
    }

    private static int q(Object object, long l) {
        return (Integer)evvz.h(object, l);
    }

    private final int r(int n) {
        if (n >= this.e && n <= this.f) {
            return this.t(n, 0);
        }
        return -1;
    }

    private final int s(int n) {
        return this.c[n + 2];
    }

    private final int t(int n, int n2) {
        int n3 = this.c.length / 3 - 1;
        while (n2 <= n3) {
            int n4 = n3 + n2 >>> 1;
            int n5 = n4 * 3;
            int n6 = this.p(n5);
            if (n == n6) {
                return n5;
            }
            if (n < n6) {
                n3 = n4 - 1;
                continue;
            }
            n2 = n4 + 1;
        }
        return -1;
    }

    private static int u(int n) {
        return n >>> 20 & 0xFF;
    }

    private final int v(int n) {
        return this.c[n + 1];
    }

    private static long w(int n) {
        return n & 0xFFFFF;
    }

    private static long x(Object object, long l) {
        return (Long)evvz.h(object, l);
    }

    private final evsv y(int n) {
        return (evsv)this.d[(n /= 3) + n + 1];
    }

    private final evuz z(int n) {
        evuz evuz2;
        Object[] objectArray = this.d;
        n /= 3;
        if ((evuz2 = (evuz)objectArray[n += n]) != null) {
            return evuz2;
        }
        evuz2 = evuq.a.a((Class)objectArray[n + 1]);
        objectArray[n] = evuz2;
        return evuz2;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final int a(Object var1_1) {
        var17_2 = this;
        var16_3 = var1_1;
        var19_4 = evuk.b;
        var3_5 = 1048575;
        var4_7 = 0;
        var5_8 = 0;
        for (var6_6 = 0; var6_6 < ((int[])(var15_17 = var17_2.c)).length; var6_6 += 3) {
            block114: {
                var12_15 = var17_2.v(var6_6);
                var11_14 = evuk.u(var12_15);
                var10_13 = var17_2.p(var6_6);
                var8_11 = var15_17[var6_6 + 2];
                var7_10 = var8_11 & 1048575;
                if (var11_14 <= 17) {
                    var2_9 = var3_5;
                    if (var7_10 != var3_5) {
                        var2_9 = var7_10 == 1048575 ? 0 : var19_4.getInt(var16_3, var7_10);
                        var3_5 = var7_10;
                        var4_7 = var2_9;
                        var2_9 = var3_5;
                    }
                    var9_12 = 1 << (var8_11 >>> 20);
                    var7_10 = var2_9;
                    var8_11 = var4_7;
                } else {
                    var9_12 = 0;
                    var8_11 = var4_7;
                    var7_10 = var3_5;
                }
                var13_16 = evuk.w(var12_15);
                if (var11_14 >= evrz.J.Z) {
                    var2_9 = evrz.W.Z;
                }
                switch (var11_14) {
                    default: {
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        break block114;
                    }
                    case 68: {
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (!var17_2.S(var16_3, var10_13, var6_6)) break block114;
                        var2_9 = evrf.E(var10_13, (evuh)var19_4.getObject(var16_3, var13_16), super.z(var6_6));
                        ** GOTO lbl520
                    }
                    case 67: {
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (!var17_2.S(var16_3, var10_13, var6_6)) break block114;
                        var2_9 = evrf.Q(var10_13, evuk.x(var16_3, var13_16));
                        ** GOTO lbl520
                    }
                    case 66: {
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (!var17_2.S(var16_3, var10_13, var6_6)) break block114;
                        var2_9 = evrf.O(var10_13, evuk.q(var16_3, var13_16));
                        ** GOTO lbl520
                    }
                    case 65: {
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (!var17_2.S(var16_3, var10_13, var6_6)) break block114;
                        var2_9 = evrf.at(var10_13);
                        ** GOTO lbl520
                    }
                    case 64: {
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (!var17_2.S(var16_3, var10_13, var6_6)) break block114;
                        var2_9 = evrf.as(var10_13);
                        ** GOTO lbl520
                    }
                    case 63: {
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (!var17_2.S(var16_3, var10_13, var6_6)) break block114;
                        var2_9 = evrf.D(var10_13, evuk.q(var16_3, var13_16));
                        ** GOTO lbl520
                    }
                    case 62: {
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (!var17_2.S(var16_3, var10_13, var6_6)) break block114;
                        var2_9 = evrf.V(var10_13, evuk.q(var16_3, var13_16));
                        ** GOTO lbl520
                    }
                    case 61: {
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (!var17_2.S(var16_3, var10_13, var6_6)) break block114;
                        var2_9 = evrf.B(var10_13, (evqs)var19_4.getObject(var16_3, var13_16));
                        ** GOTO lbl520
                    }
                    case 60: {
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (!var17_2.S(var16_3, var10_13, var6_6)) break block114;
                        var2_9 = evva.f(var10_13, var19_4.getObject(var16_3, var13_16), super.z(var6_6));
                        ** GOTO lbl520
                    }
                    case 59: {
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (!var17_2.S(var16_3, var10_13, var6_6)) break block114;
                        var15_17 = var19_4.getObject(var16_3, var13_16);
                        var2_9 = var15_17 instanceof evqs ? evrf.B(var10_13, (evqs)var15_17) : evrf.S(var10_13, (String)var15_17);
                        ** GOTO lbl520
                    }
                    case 58: {
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (!var17_2.S(var16_3, var10_13, var6_6)) break block114;
                        var2_9 = evrf.an(var10_13);
                        ** GOTO lbl520
                    }
                    case 57: {
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (!var17_2.S(var16_3, var10_13, var6_6)) break block114;
                        var2_9 = evrf.ap(var10_13);
                        ** GOTO lbl520
                    }
                    case 56: {
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (!var17_2.S(var16_3, var10_13, var6_6)) break block114;
                        var2_9 = evrf.aq(var10_13);
                        ** GOTO lbl520
                    }
                    case 55: {
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (!var17_2.S(var16_3, var10_13, var6_6)) break block114;
                        var2_9 = evrf.F(var10_13, evuk.q(var16_3, var13_16));
                        ** GOTO lbl520
                    }
                    case 54: {
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (!var17_2.S(var16_3, var10_13, var6_6)) break block114;
                        var2_9 = evrf.X(var10_13, evuk.x(var16_3, var13_16));
                        ** GOTO lbl520
                    }
                    case 53: {
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (!var17_2.S(var16_3, var10_13, var6_6)) break block114;
                        var2_9 = evrf.H(var10_13, evuk.x(var16_3, var13_16));
                        ** GOTO lbl520
                    }
                    case 52: {
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (!var17_2.S(var16_3, var10_13, var6_6)) break block114;
                        var2_9 = evrf.ar(var10_13);
                        ** GOTO lbl520
                    }
                    case 51: {
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (!var17_2.S(var16_3, var10_13, var6_6)) break block114;
                        var2_9 = evrf.ao(var10_13);
                        ** GOTO lbl520
                    }
                    case 50: {
                        var18_18 = var19_4.getObject(var16_3, var13_16);
                        var15_17 = var17_2.B(var6_6);
                        var18_18 = (evub)var18_18;
                        var15_17 = (evua)var15_17;
                        if (var18_18.isEmpty()) ** GOTO lbl-1000
                        var20_19 = var18_18.entrySet().iterator();
                        var2_9 = 0;
                        while (true) {
                            var3_5 = var2_9;
                            if (var20_19.hasNext()) {
                                var21_20 /* !! */  = (Map.Entry)var20_19.next();
                                var18_18 = var21_20 /* !! */ .getKey();
                                var21_20 /* !! */  = var21_20 /* !! */ .getValue();
                                var2_9 += evrf.U(var10_13) + evrf.K(evua.a(var15_17.a, var18_18, var21_20 /* !! */ ));
                                continue;
                            }
                            ** GOTO lbl441
                            break;
                        }
                    }
                    case 49: {
                        var15_17 = (List)var19_4.getObject(var16_3, var13_16);
                        var18_18 = var17_2.z(var6_6);
                        var20_19 = evva.a;
                        var9_12 = var15_17.size();
                        if (var9_12 == 0) {
                            var4_7 = 0;
                        } else {
                            var3_5 = 0;
                            var2_9 = 0;
                            while (true) {
                                var4_7 = var2_9;
                                if (var3_5 >= var9_12) break;
                                var2_9 += evrf.E(var10_13, (evuh)var15_17.get(var3_5), var18_18);
                                ++var3_5;
                            }
                        }
                        var2_9 = var5_8 + var4_7;
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        break block114;
                    }
                    case 48: {
                        var3_5 = evva.h((List)var19_4.getObject(var16_3, var13_16));
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (var3_5 <= 0) break block114;
                        var9_12 = evrf.U(var10_13);
                        var4_7 = evrf.W(var3_5);
                        var2_9 = var3_5;
                        var3_5 = var9_12;
                        ** GOTO lbl354
                    }
                    case 47: {
                        var3_5 = evva.g((List)var19_4.getObject(var16_3, var13_16));
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (var3_5 <= 0) break block114;
                        var9_12 = evrf.U(var10_13);
                        var4_7 = evrf.W(var3_5);
                        var2_9 = var3_5;
                        var3_5 = var9_12;
                        ** GOTO lbl354
                    }
                    case 46: {
                        var3_5 = evva.c((List)var19_4.getObject(var16_3, var13_16));
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (var3_5 <= 0) break block114;
                        var9_12 = evrf.U(var10_13);
                        var4_7 = evrf.W(var3_5);
                        var2_9 = var3_5;
                        var3_5 = var9_12;
                        ** GOTO lbl354
                    }
                    case 45: {
                        var3_5 = evva.b((List)var19_4.getObject(var16_3, var13_16));
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (var3_5 <= 0) break block114;
                        var9_12 = evrf.U(var10_13);
                        var4_7 = evrf.W(var3_5);
                        var2_9 = var3_5;
                        var3_5 = var9_12;
                        ** GOTO lbl354
                    }
                    case 44: {
                        var3_5 = evva.a((List)var19_4.getObject(var16_3, var13_16));
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (var3_5 <= 0) break block114;
                        var9_12 = evrf.U(var10_13);
                        var4_7 = evrf.W(var3_5);
                        var2_9 = var3_5;
                        var3_5 = var9_12;
                        ** GOTO lbl354
                    }
                    case 43: {
                        var3_5 = evva.i((List)var19_4.getObject(var16_3, var13_16));
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (var3_5 <= 0) break block114;
                        var9_12 = evrf.U(var10_13);
                        var4_7 = evrf.W(var3_5);
                        var2_9 = var3_5;
                        var3_5 = var9_12;
                        ** GOTO lbl354
                    }
                    case 42: {
                        var18_18 = (List)var19_4.getObject(var16_3, var13_16);
                        var15_17 = evva.a;
                        var3_5 = var18_18.size();
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (var3_5 <= 0) break block114;
                        var9_12 = evrf.U(var10_13);
                        var4_7 = evrf.W(var3_5);
                        var2_9 = var3_5;
                        var3_5 = var9_12;
                        ** GOTO lbl354
                    }
                    case 41: {
                        var3_5 = evva.b((List)var19_4.getObject(var16_3, var13_16));
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (var3_5 <= 0) break block114;
                        var9_12 = evrf.U(var10_13);
                        var4_7 = evrf.W(var3_5);
                        var2_9 = var3_5;
                        var3_5 = var9_12;
                        ** GOTO lbl354
                    }
                    case 40: {
                        var3_5 = evva.c((List)var19_4.getObject(var16_3, var13_16));
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (var3_5 <= 0) break block114;
                        var9_12 = evrf.U(var10_13);
                        var4_7 = evrf.W(var3_5);
                        var2_9 = var3_5;
                        var3_5 = var9_12;
                        ** GOTO lbl354
                    }
                    case 39: {
                        var3_5 = evva.d((List)var19_4.getObject(var16_3, var13_16));
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (var3_5 <= 0) break block114;
                        var9_12 = evrf.U(var10_13);
                        var4_7 = evrf.W(var3_5);
                        var2_9 = var3_5;
                        var3_5 = var9_12;
                        ** GOTO lbl354
                    }
                    case 38: {
                        var3_5 = evva.j((List)var19_4.getObject(var16_3, var13_16));
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (var3_5 <= 0) break block114;
                        var9_12 = evrf.U(var10_13);
                        var4_7 = evrf.W(var3_5);
                        var2_9 = var3_5;
                        var3_5 = var9_12;
                        ** GOTO lbl354
                    }
                    case 37: {
                        var3_5 = evva.e((List)var19_4.getObject(var16_3, var13_16));
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (var3_5 <= 0) break block114;
                        var9_12 = evrf.U(var10_13);
                        var4_7 = evrf.W(var3_5);
                        var2_9 = var3_5;
                        var3_5 = var9_12;
                        ** GOTO lbl354
                    }
                    case 36: {
                        var3_5 = evva.b((List)var19_4.getObject(var16_3, var13_16));
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (var3_5 <= 0) break block114;
                        var9_12 = evrf.U(var10_13);
                        var4_7 = evrf.W(var3_5);
                        var2_9 = var3_5;
                        var3_5 = var9_12;
                        ** GOTO lbl354
                    }
                    case 35: {
                        var9_12 = evva.c((List)var19_4.getObject(var16_3, var13_16));
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (var9_12 <= 0) break block114;
                        var3_5 = evrf.U(var10_13);
                        var4_7 = evrf.W(var9_12);
                        var2_9 = var9_12;
lbl354:
                        // 14 sources

                        var3_5 += var4_7;
lbl355:
                        // 2 sources

                        while (true) {
                            var3_5 += var2_9;
lbl357:
                            // 3 sources

                            while (true) {
                                var2_9 = var5_8 + var3_5;
                                var15_17 = var17_2;
                                var18_18 = var16_3;
                                break block114;
                                break;
                            }
                            break;
                        }
                    }
                    case 34: {
                        var18_18 = (List)var19_4.getObject(var16_3, var13_16);
                        var15_17 = evva.a;
                        var3_5 = var18_18.size();
                        if (var3_5 != 0) ** GOTO lbl371
lbl368:
                        // 7 sources

                        while (true) {
                            var2_9 = 0;
                            ** GOTO lbl520
                            break;
                        }
lbl371:
                        // 1 sources

                        var2_9 = evva.h(var18_18);
                        var4_7 = evrf.U(var10_13);
lbl373:
                        // 6 sources

                        while (true) {
                            var2_9 += var3_5 * var4_7;
                            ** GOTO lbl520
                            break;
                        }
                    }
                    case 33: {
                        var15_17 = (List)var19_4.getObject(var16_3, var13_16);
                        var18_18 = evva.a;
                        var3_5 = var15_17.size();
                        if (var3_5 == 0) ** GOTO lbl368
                        var2_9 = evva.g((List)var15_17);
                        var4_7 = evrf.U(var10_13);
                        ** GOTO lbl373
                    }
                    case 32: {
                        var2_9 = evva.q(var10_13, (List)var19_4.getObject(var16_3, var13_16));
                        ** GOTO lbl520
                    }
                    case 31: {
                        var2_9 = evva.p(var10_13, (List)var19_4.getObject(var16_3, var13_16));
                        ** GOTO lbl520
                    }
                    case 30: {
                        var15_17 = (List)var19_4.getObject(var16_3, var13_16);
                        var18_18 = evva.a;
                        var3_5 = var15_17.size();
                        if (var3_5 == 0) ** GOTO lbl368
                        var2_9 = evva.a((List)var15_17);
                        var4_7 = evrf.U(var10_13);
                        ** GOTO lbl373
                    }
                    case 29: {
                        var15_17 = (List)var19_4.getObject(var16_3, var13_16);
                        var18_18 = evva.a;
                        var3_5 = var15_17.size();
                        if (var3_5 == 0) ** GOTO lbl368
                        var2_9 = evva.i((List)var15_17);
                        var4_7 = evrf.U(var10_13);
                        ** GOTO lbl373
                    }
                    case 28: {
                        var15_17 = (List)var19_4.getObject(var16_3, var13_16);
                        var18_18 = evva.a;
                        var2_9 = var15_17.size();
                        if (var2_9 != 0) ** GOTO lbl414
                        while (true) {
                            var3_5 = 0;
                            ** GOTO lbl357
                            break;
                        }
lbl414:
                        // 1 sources

                        var2_9 *= evrf.U(var10_13);
                        var4_7 = 0;
                        while (true) {
                            var3_5 = var2_9;
                            if (var4_7 < var15_17.size()) ** break;
                            ** continue;
                            var2_9 += evrf.C((evqs)var15_17.get(var4_7));
                            ++var4_7;
                        }
                    }
                    case 27: {
                        var15_17 = (List)var19_4.getObject(var16_3, var13_16);
                        var18_18 = var17_2.z(var6_6);
                        var20_19 = evva.a;
                        var9_12 = var15_17.size();
                        if (var9_12 == 0) lbl-1000:
                        // 2 sources

                        {
                            var3_5 = 0;
                        } else {
                            var2_9 = evrf.U(var10_13) * var9_12;
                            var4_7 = 0;
                            while (true) {
                                var3_5 = var2_9;
                                if (var4_7 >= var9_12) break;
                                var20_19 = var15_17.get(var4_7);
                                var3_5 = var20_19 instanceof evtp != false ? evrf.J((evtp)var20_19) : evrf.M((evuh)var20_19, (evuz)var18_18);
                                var2_9 += var3_5;
                                ++var4_7;
                            }
                        }
lbl441:
                        // 3 sources

                        var2_9 = var5_8 + var3_5;
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        break block114;
                    }
                    case 26: {
                        var15_17 = (List)var19_4.getObject(var16_3, var13_16);
                        var18_18 = evva.a;
                        var9_12 = var15_17.size();
                        if (var9_12 == 0) {
                            var3_5 = 0;
                        } else {
                            var2_9 = evrf.U(var10_13) * var9_12;
                            if (var15_17 instanceof evtq) {
                                var15_17 = (evtq)var15_17;
                                var4_7 = 0;
                                while (true) {
                                    var3_5 = var2_9;
                                    if (var4_7 < var9_12) {
                                        var18_18 = var15_17.c();
                                        var3_5 = var18_18 instanceof evqs != false ? evrf.C((evqs)var18_18) : evrf.T((String)var18_18);
                                        var2_9 += var3_5;
                                        ++var4_7;
                                        continue;
                                    }
                                    break;
                                }
                            } else {
                                var4_7 = 0;
                                while (true) {
                                    var3_5 = var2_9;
                                    if (var4_7 >= var9_12) break;
                                    var18_18 = var15_17.get(var4_7);
                                    var3_5 = var18_18 instanceof evqs != false ? evrf.C((evqs)var18_18) : evrf.T((String)var18_18);
                                    var2_9 += var3_5;
                                    ++var4_7;
                                }
                            }
                        }
                        var2_9 = var5_8 + var3_5;
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        break block114;
                    }
                    case 25: {
                        var15_17 = (List)var19_4.getObject(var16_3, var13_16);
                        var18_18 = evva.a;
                        var2_9 = var15_17.size();
                        if (var2_9 == 0) ** GOTO lbl368
                        var2_9 *= evrf.an(var10_13);
                        ** GOTO lbl520
                    }
                    case 24: {
                        var2_9 = evva.p(var10_13, (List)var19_4.getObject(var16_3, var13_16));
                        ** GOTO lbl520
                    }
                    case 23: {
                        var2_9 = evva.q(var10_13, (List)var19_4.getObject(var16_3, var13_16));
                        ** GOTO lbl520
                    }
                    case 22: {
                        var18_18 = (List)var19_4.getObject(var16_3, var13_16);
                        var15_17 = evva.a;
                        var3_5 = var18_18.size();
                        if (var3_5 == 0) ** GOTO lbl368
                        var2_9 = evva.d(var18_18);
                        var4_7 = evrf.U(var10_13);
                        ** GOTO lbl373
                    }
                    case 21: {
                        var18_18 = (List)var19_4.getObject(var16_3, var13_16);
                        var15_17 = evva.a;
                        var3_5 = var18_18.size();
                        if (var3_5 != 0) ** break;
                        ** continue;
                        var2_9 = evva.j(var18_18);
                        var4_7 = evrf.U(var10_13);
                        ** continue;
                    }
                    case 20: {
                        var15_17 = (List)var19_4.getObject(var16_3, var13_16);
                        var18_18 = evva.a;
                        if (var15_17.size() == 0) ** continue;
                        var3_5 = evva.e((List)var15_17);
                        var2_9 = var15_17.size() * evrf.U(var10_13);
                        ** continue;
                    }
                    case 19: {
                        var2_9 = evva.p(var10_13, (List)var19_4.getObject(var16_3, var13_16));
                        ** GOTO lbl520
                    }
                    case 18: {
                        var2_9 = evva.q(var10_13, (List)var19_4.getObject(var16_3, var13_16));
lbl520:
                        // 30 sources

                        while (true) {
                            var2_9 = var5_8 + var2_9;
                            var15_17 = var17_2;
                            var18_18 = var16_3;
                            break block114;
                            break;
                        }
                    }
                    case 17: {
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (!var17_2.P(var16_3, var6_6, var7_10, var8_11, var9_12)) break block114;
                        var2_9 = evrf.E(var10_13, (evuh)var19_4.getObject(var16_3, var13_16), super.z(var6_6));
                        ** GOTO lbl520
                    }
                    case 16: {
                        var2_9 = var5_8;
                        if (!var17_2.P(var16_3, var6_6, var7_10, var8_11, var9_12)) ** GOTO lbl610
                        var2_9 = evrf.Q(var10_13, var19_4.getLong(var16_3, var13_16));
                        ** GOTO lbl609
                    }
                    case 15: {
                        var2_9 = var5_8;
                        if (!var17_2.P(var16_3, var6_6, var7_10, var8_11, var9_12)) ** GOTO lbl610
                        var2_9 = evrf.O(var10_13, var19_4.getInt(var16_3, var13_16));
                        ** GOTO lbl609
                    }
                    case 14: {
                        var2_9 = var5_8;
                        if (!var17_2.P(var16_3, var6_6, var7_10, var8_11, var9_12)) ** GOTO lbl618
                        var2_9 = evrf.at(var10_13);
                        ** GOTO lbl617
                    }
                    case 13: {
                        var2_9 = var5_8;
                        if (!var17_2.P(var16_3, var6_6, var7_10, var8_11, var9_12)) ** GOTO lbl618
                        var2_9 = evrf.as(var10_13);
                        ** GOTO lbl617
                    }
                    case 12: {
                        var2_9 = var5_8;
                        if (!var17_2.P(var16_3, var6_6, var7_10, var8_11, var9_12)) ** GOTO lbl610
                        var2_9 = evrf.D(var10_13, var19_4.getInt(var16_3, var13_16));
                        ** GOTO lbl609
                    }
                    case 11: {
                        var2_9 = var5_8;
                        if (!var17_2.P(var16_3, var6_6, var7_10, var8_11, var9_12)) ** GOTO lbl610
                        var2_9 = evrf.V(var10_13, var19_4.getInt(var16_3, var13_16));
                        ** GOTO lbl609
                    }
                    case 10: {
                        var2_9 = var5_8;
                        if (!var17_2.P(var16_3, var6_6, var7_10, var8_11, var9_12)) ** GOTO lbl610
                        var2_9 = evrf.B(var10_13, (evqs)var19_4.getObject(var16_3, var13_16));
                        ** GOTO lbl609
                    }
                    case 9: {
                        var15_17 = var17_2;
                        var18_18 = var16_3;
                        var2_9 = var5_8;
                        if (!var17_2.P(var16_3, var6_6, var7_10, var8_11, var9_12)) break block114;
                        var2_9 = evva.f(var10_13, var19_4.getObject(var16_3, var13_16), super.z(var6_6));
                        ** GOTO lbl520
                    }
                    case 8: {
                        var2_9 = var5_8;
                        if (!var17_2.P(var16_3, var6_6, var7_10, var8_11, var9_12)) ** GOTO lbl610
                        var15_17 = var19_4.getObject(var16_3, var13_16);
                        var2_9 = var15_17 instanceof evqs ? evrf.B(var10_13, (evqs)var15_17) : evrf.S(var10_13, (String)var15_17);
                        ** GOTO lbl609
                    }
                    case 7: {
                        var2_9 = var5_8;
                        if (!var17_2.P(var16_3, var6_6, var7_10, var8_11, var9_12)) ** GOTO lbl618
                        var2_9 = evrf.an(var10_13);
                        ** GOTO lbl617
                    }
                    case 6: {
                        var2_9 = var5_8;
                        if (!var17_2.P(var16_3, var6_6, var7_10, var8_11, var9_12)) ** GOTO lbl618
                        var2_9 = evrf.ap(var10_13);
                        ** GOTO lbl617
                    }
                    case 5: {
                        var2_9 = var5_8;
                        if (!var17_2.P(var16_3, var6_6, var7_10, var8_11, var9_12)) ** GOTO lbl618
                        var2_9 = evrf.aq(var10_13);
                        ** GOTO lbl617
                    }
                    case 4: {
                        var2_9 = var5_8;
                        if (!var17_2.P(var16_3, var6_6, var7_10, var8_11, var9_12)) ** GOTO lbl610
                        var2_9 = evrf.F(var10_13, var19_4.getInt(var16_3, var13_16));
                        ** GOTO lbl609
                    }
                    case 3: {
                        var2_9 = var5_8;
                        if (!var17_2.P(var16_3, var6_6, var7_10, var8_11, var9_12)) ** GOTO lbl610
                        var2_9 = evrf.X(var10_13, var19_4.getLong(var16_3, var13_16));
                        ** GOTO lbl609
                    }
                    case 2: {
                        var2_9 = var5_8;
                        if (!var17_2.P(var16_3, var6_6, var7_10, var8_11, var9_12)) ** GOTO lbl610
                        var2_9 = evrf.H(var10_13, var19_4.getLong(var16_3, var13_16));
lbl609:
                        // 9 sources

                        var2_9 = var5_8 + var2_9;
lbl610:
                        // 10 sources

                        var15_17 = this;
                        var18_18 = var16_3;
                        break block114;
                    }
                    case 1: {
                        var2_9 = var5_8;
                        if (!var17_2.P(var16_3, var6_6, var7_10, var8_11, var9_12)) ** GOTO lbl618
                        var2_9 = evrf.ar(var10_13);
lbl617:
                        // 6 sources

                        var2_9 = var5_8 + var2_9;
lbl618:
                        // 7 sources

                        var15_17 = this;
                        var18_18 = var1_1;
                        break block114;
                    }
                    case 0: 
                }
                var15_17 = var17_2;
                var18_18 = var16_3;
                var2_9 = var5_8;
                if (var17_2.P(var16_3, var6_6, var7_10, var8_11, var9_12)) {
                    var2_9 = evrf.ao(var10_13);
                    ** continue;
                }
            }
            var17_2 = var15_17;
            var16_3 = var18_18;
            var3_5 = var7_10;
            var4_7 = var8_11;
            var5_8 = var2_9;
        }
        var2_9 = var4_7 = var5_8 + evvu.k(var16_3).a();
        if (var17_2.h) {
            var1_1 = var17_2.n.a((Object)var16_3).b;
            var5_8 = var1_1.b;
            var2_9 = 0;
            for (var3_5 = 0; var3_5 < var5_8; ++var3_5) {
                var15_17 = (evvc)var1_1.d(var3_5);
                var2_9 += evry.k((evsk)var15_17.a, var15_17.b);
            }
            var1_1 = var1_1.a().iterator();
            while (var1_1.hasNext()) {
                var15_17 = (Map.Entry)var1_1.next();
                var2_9 += evry.k((evsk)var15_17.getKey(), var15_17.getValue());
            }
            var2_9 = var4_7 + var2_9;
        }
        return var2_9;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final int b(Object var1_1) {
        var3_3 = 0;
        for (var4_2 = 0; var4_2 < this.c.length; var4_2 += 3) {
            block44: {
                block45: {
                    var2_4 = this.v(var4_2);
                    var5_5 = this.p(var4_2);
                    var7_7 = evuk.w(var2_4);
                    var6_6 = evuk.u(var2_4);
                    var2_4 = 37;
                    switch (var6_6) {
                        default: {
                            var2_4 = var3_3;
                            break block44;
                        }
                        case 68: {
                            var2_4 = var3_3;
                            if (!this.S(var1_1, var5_5, var4_2)) break block44;
                            var2_4 = var3_3 * 53;
                            var3_3 = evvz.h(var1_1, var7_7).hashCode();
                            break block45;
                        }
                        case 67: {
                            var2_4 = var3_3;
                            if (!this.S(var1_1, var5_5, var4_2)) break block44;
                            var2_4 = var3_3 * 53;
                            var3_3 = evth.b(evuk.x(var1_1, var7_7));
                            break block45;
                        }
                        case 66: {
                            var2_4 = var3_3;
                            if (!this.S(var1_1, var5_5, var4_2)) break block44;
                            var2_4 = var3_3 * 53;
                            var3_3 = evuk.q(var1_1, var7_7);
                            break block45;
                        }
                        case 65: {
                            var2_4 = var3_3;
                            if (!this.S(var1_1, var5_5, var4_2)) break block44;
                            var2_4 = var3_3 * 53;
                            var3_3 = evth.b(evuk.x(var1_1, var7_7));
                            break block45;
                        }
                        case 64: {
                            var2_4 = var3_3;
                            if (!this.S(var1_1, var5_5, var4_2)) break block44;
                            var2_4 = var3_3 * 53;
                            var3_3 = evuk.q(var1_1, var7_7);
                            break block45;
                        }
                        case 63: {
                            var2_4 = var3_3;
                            if (!this.S(var1_1, var5_5, var4_2)) break block44;
                            var2_4 = var3_3 * 53;
                            var3_3 = evuk.q(var1_1, var7_7);
                            break block45;
                        }
                        case 62: {
                            var2_4 = var3_3;
                            if (!this.S(var1_1, var5_5, var4_2)) break block44;
                            var2_4 = var3_3 * 53;
                            var3_3 = evuk.q(var1_1, var7_7);
                            break block45;
                        }
                        case 61: {
                            var2_4 = var3_3;
                            if (!this.S(var1_1, var5_5, var4_2)) break block44;
                            var2_4 = var3_3 * 53;
                            var3_3 = evvz.h(var1_1, var7_7).hashCode();
                            break block45;
                        }
                        case 60: {
                            var2_4 = var3_3;
                            if (!this.S(var1_1, var5_5, var4_2)) break block44;
                            var2_4 = var3_3 * 53;
                            var3_3 = evvz.h(var1_1, var7_7).hashCode();
                            break block45;
                        }
                        case 59: {
                            var2_4 = var3_3;
                            if (!this.S(var1_1, var5_5, var4_2)) break block44;
                            var2_4 = var3_3 * 53;
                            var3_3 = ((String)evvz.h(var1_1, var7_7)).hashCode();
                            break block45;
                        }
                        case 58: {
                            var2_4 = var3_3;
                            if (!this.S(var1_1, var5_5, var4_2)) break block44;
                            var2_4 = var3_3 * 53;
                            var3_3 = evth.a(evuk.T(var1_1, var7_7));
                            break block45;
                        }
                        case 57: {
                            var2_4 = var3_3;
                            if (!this.S(var1_1, var5_5, var4_2)) break block44;
                            var2_4 = var3_3 * 53;
                            var3_3 = evuk.q(var1_1, var7_7);
                            break block45;
                        }
                        case 56: {
                            var2_4 = var3_3;
                            if (!this.S(var1_1, var5_5, var4_2)) break block44;
                            var2_4 = var3_3 * 53;
                            var3_3 = evth.b(evuk.x(var1_1, var7_7));
                            break block45;
                        }
                        case 55: {
                            var2_4 = var3_3;
                            if (!this.S(var1_1, var5_5, var4_2)) break block44;
                            var2_4 = var3_3 * 53;
                            var3_3 = evuk.q(var1_1, var7_7);
                            break block45;
                        }
                        case 54: {
                            var2_4 = var3_3;
                            if (!this.S(var1_1, var5_5, var4_2)) break block44;
                            var2_4 = var3_3 * 53;
                            var3_3 = evth.b(evuk.x(var1_1, var7_7));
                            break block45;
                        }
                        case 53: {
                            var2_4 = var3_3;
                            if (!this.S(var1_1, var5_5, var4_2)) break block44;
                            var2_4 = var3_3 * 53;
                            var3_3 = evth.b(evuk.x(var1_1, var7_7));
                            break block45;
                        }
                        case 52: {
                            var2_4 = var3_3;
                            if (!this.S(var1_1, var5_5, var4_2)) break block44;
                            var2_4 = var3_3 * 53;
                            var3_3 = Float.floatToIntBits(evuk.o(var1_1, var7_7));
                            break block45;
                        }
                        case 51: {
                            var2_4 = var3_3;
                            if (!this.S(var1_1, var5_5, var4_2)) break block44;
                            var2_4 = var3_3 * 53;
                            var3_3 = evth.b(Double.doubleToLongBits(evuk.n(var1_1, var7_7)));
                            break block45;
                        }
                        case 50: {
                            var2_4 = var3_3 * 53;
                            var3_3 = evvz.h(var1_1, var7_7).hashCode();
                            break block45;
                        }
                        case 18: 
                        case 19: 
                        case 20: 
                        case 21: 
                        case 22: 
                        case 23: 
                        case 24: 
                        case 25: 
                        case 26: 
                        case 27: 
                        case 28: 
                        case 29: 
                        case 30: 
                        case 31: 
                        case 32: 
                        case 33: 
                        case 34: 
                        case 35: 
                        case 36: 
                        case 37: 
                        case 38: 
                        case 39: 
                        case 40: 
                        case 41: 
                        case 42: 
                        case 43: 
                        case 44: 
                        case 45: 
                        case 46: 
                        case 47: 
                        case 48: 
                        case 49: {
                            var2_4 = var3_3 * 53;
                            var3_3 = evvz.h(var1_1, var7_7).hashCode();
                            break block45;
                        }
                        case 17: {
                            var5_5 = var3_3 * 53;
                            var9_8 = evvz.h(var1_1, var7_7);
                            var3_3 = var5_5;
                            if (var9_8 != null) {
                                var2_4 = var9_8.hashCode();
                                var3_3 = var5_5;
                            }
                            ** GOTO lbl171
                        }
                        case 16: {
                            var2_4 = var3_3 * 53;
                            var3_3 = evth.b(evvz.f(var1_1, var7_7));
                            break block45;
                        }
                        case 15: {
                            var2_4 = var3_3 * 53;
                            var3_3 = evvz.d(var1_1, var7_7);
                            break block45;
                        }
                        case 14: {
                            var2_4 = var3_3 * 53;
                            var3_3 = evth.b(evvz.f(var1_1, var7_7));
                            break block45;
                        }
                        case 13: {
                            var2_4 = var3_3 * 53;
                            var3_3 = evvz.d(var1_1, var7_7);
                            break block45;
                        }
                        case 12: {
                            var2_4 = var3_3 * 53;
                            var3_3 = evvz.d(var1_1, var7_7);
                            break block45;
                        }
                        case 11: {
                            var2_4 = var3_3 * 53;
                            var3_3 = evvz.d(var1_1, var7_7);
                            break block45;
                        }
                        case 10: {
                            var2_4 = var3_3 * 53;
                            var3_3 = evvz.h(var1_1, var7_7).hashCode();
                            break block45;
                        }
                        case 9: {
                            var5_5 = var3_3 * 53;
                            var9_8 = evvz.h(var1_1, var7_7);
                            var3_3 = var5_5;
                            if (var9_8 != null) {
                                var2_4 = var9_8.hashCode();
                                var3_3 = var5_5;
                            }
lbl171:
                            // 4 sources

                            var2_4 = var3_3 + var2_4;
                            break block44;
                        }
                        case 8: {
                            var2_4 = var3_3 * 53;
                            var3_3 = ((String)evvz.h(var1_1, var7_7)).hashCode();
                            break block45;
                        }
                        case 7: {
                            var2_4 = var3_3 * 53;
                            var3_3 = evth.a(evvz.w(var1_1, var7_7));
                            break block45;
                        }
                        case 6: {
                            var2_4 = var3_3 * 53;
                            var3_3 = evvz.d(var1_1, var7_7);
                            break block45;
                        }
                        case 5: {
                            var2_4 = var3_3 * 53;
                            var3_3 = evth.b(evvz.f(var1_1, var7_7));
                            break block45;
                        }
                        case 4: {
                            var2_4 = var3_3 * 53;
                            var3_3 = evvz.d(var1_1, var7_7);
                            break block45;
                        }
                        case 3: {
                            var2_4 = var3_3 * 53;
                            var3_3 = evth.b(evvz.f(var1_1, var7_7));
                            break block45;
                        }
                        case 2: {
                            var2_4 = var3_3 * 53;
                            var3_3 = evth.b(evvz.f(var1_1, var7_7));
                            break block45;
                        }
                        case 1: {
                            var2_4 = var3_3 * 53;
                            var3_3 = Float.floatToIntBits(evvz.c(var1_1, var7_7));
                            break block45;
                        }
                        case 0: 
                    }
                    var2_4 = var3_3 * 53;
                    var3_3 = evth.b(Double.doubleToLongBits(evvz.b(var1_1, var7_7)));
                }
                var2_4 += var3_3;
            }
            var3_3 = var2_4;
        }
        var2_4 = var3_3 = var3_3 * 53 + evvu.k(var1_1).hashCode();
        if (this.h) {
            var2_4 = var3_3 * 53 + this.n.a(var1_1).hashCode();
        }
        return var2_4;
    }

    /*
     * Exception decompiling
     */
    final int c(Object var1_1, byte[] var2_2, int var3_3, int var4_4, int var5_5, evqf var6_6) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [80[UNCONDITIONALDOLOOP]], but top level block is 81[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doClass(Driver.java:84)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:78)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Override
    public final Object e() {
        return ((evsn)this.g).newMutableInstance();
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final void g(Object var1_1) {
        block8: {
            if (!evuk.R(var1_1)) break block8;
            if (var1_1 instanceof evsn) {
                var6_2 = (evsn)var1_1;
                var6_2.clearMemoizedSerializedSize();
                var6_2.clearMemoizedHashCode();
                var6_2.markImmutable();
            }
            var6_2 = this.c;
            block5: for (var2_3 = 0; var2_3 < ((Object)var6_2).length; var2_3 += 3) {
                var3_4 = this.v(var2_3);
                var4_5 = evuk.w(var3_4);
                if ((var3_4 = evuk.u(var3_4)) == 9) ** GOTO lbl-1000
                if (var3_4 == 60 || var3_4 == 68) ** GOTO lbl26
                switch (var3_4) {
                    default: {
                        continue block5;
                    }
                    case 50: {
                        var7_6 = evuk.b;
                        var8_7 = var7_6.getObject(var1_1, var4_5);
                        if (var8_7 == null) continue block5;
                        ((evub)var8_7).c();
                        var7_6.putObject(var1_1, var4_5, var8_7);
                        continue block5;
                    }
                    case 18: 
                    case 19: 
                    case 20: 
                    case 21: 
                    case 22: 
                    case 23: 
                    case 24: 
                    case 25: 
                    case 26: 
                    case 27: 
                    case 28: 
                    case 29: 
                    case 30: 
                    case 31: 
                    case 32: 
                    case 33: 
                    case 34: 
                    case 35: 
                    case 36: 
                    case 37: 
                    case 38: 
                    case 39: 
                    case 40: 
                    case 41: 
                    case 42: 
                    case 43: 
                    case 44: 
                    case 45: 
                    case 46: 
                    case 47: 
                    case 48: 
                    case 49: {
                        evtr.a(var1_1, var4_5).b();
                        continue block5;
                    }
lbl26:
                    // 1 sources

                    if (!this.S(var1_1, this.p(var2_3), var2_3)) continue block5;
                    this.z(var2_3).g(evuk.b.getObject(var1_1, var4_5));
                    continue block5;
                    case 17: lbl-1000:
                    // 2 sources

                    {
                        if (!this.O(var1_1, var2_3)) continue block5;
                        this.z(var2_3).g(evuk.b.getObject(var1_1, var4_5));
                    }
                }
            }
            this.m.h(var1_1);
            if (this.h) {
                this.n.c(var1_1);
            }
        }
    }

    @Override
    public final void h(Object object, Object object2) {
        evuk.E(object);
        object2.getClass();
        block26: for (int i = 0; i < this.c.length; i += 3) {
            int n = this.v(i);
            long l = evuk.w(n);
            int n2 = this.p(i);
            switch (evuk.u(n)) {
                default: {
                    continue block26;
                }
                case 68: {
                    this.G(object, object2, i);
                    continue block26;
                }
                case 61: 
                case 62: 
                case 63: 
                case 64: 
                case 65: 
                case 66: 
                case 67: {
                    if (!this.S(object2, n2, i)) continue block26;
                    evvz.u(object, l, evvz.h(object2, l));
                    this.J(object, n2, i);
                    continue block26;
                }
                case 60: {
                    this.G(object, object2, i);
                    continue block26;
                }
                case 51: 
                case 52: 
                case 53: 
                case 54: 
                case 55: 
                case 56: 
                case 57: 
                case 58: 
                case 59: {
                    if (!this.S(object2, n2, i)) continue block26;
                    evvz.u(object, l, evvz.h(object2, l));
                    this.J(object, n2, i);
                    continue block26;
                }
                case 50: {
                    Object object3 = evva.a;
                    evvz.u(object, l, evuc.c(evvz.h(object, l), evvz.h(object2, l)));
                    continue block26;
                }
                case 18: 
                case 19: 
                case 20: 
                case 21: 
                case 22: 
                case 23: 
                case 24: 
                case 25: 
                case 26: 
                case 27: 
                case 28: 
                case 29: 
                case 30: 
                case 31: 
                case 32: 
                case 33: 
                case 34: 
                case 35: 
                case 36: 
                case 37: 
                case 38: 
                case 39: 
                case 40: 
                case 41: 
                case 42: 
                case 43: 
                case 44: 
                case 45: 
                case 46: 
                case 47: 
                case 48: 
                case 49: {
                    evtg evtg2 = evtr.a(object, l);
                    evtg evtg3 = evtr.a(object2, l);
                    n = evtg2.size();
                    n2 = evtg3.size();
                    Object object3 = evtg2;
                    if (n > 0) {
                        object3 = evtg2;
                        if (n2 > 0) {
                            object3 = evtg2;
                            if (!evtg2.c()) {
                                object3 = evtg2.e(n2 + n);
                            }
                            object3.addAll(evtg3);
                        }
                    }
                    if (n <= 0) {
                        object3 = evtg3;
                    }
                    evvz.u(object, l, object3);
                    continue block26;
                }
                case 17: {
                    this.F(object, object2, i);
                    continue block26;
                }
                case 16: {
                    if (!this.O(object2, i)) continue block26;
                    evvz.t(object, l, evvz.f(object2, l));
                    this.I(object, i);
                    continue block26;
                }
                case 15: {
                    if (!this.O(object2, i)) continue block26;
                    evvz.s(object, l, evvz.d(object2, l));
                    this.I(object, i);
                    continue block26;
                }
                case 14: {
                    if (!this.O(object2, i)) continue block26;
                    evvz.t(object, l, evvz.f(object2, l));
                    this.I(object, i);
                    continue block26;
                }
                case 13: {
                    if (!this.O(object2, i)) continue block26;
                    evvz.s(object, l, evvz.d(object2, l));
                    this.I(object, i);
                    continue block26;
                }
                case 12: {
                    if (!this.O(object2, i)) continue block26;
                    evvz.s(object, l, evvz.d(object2, l));
                    this.I(object, i);
                    continue block26;
                }
                case 11: {
                    if (!this.O(object2, i)) continue block26;
                    evvz.s(object, l, evvz.d(object2, l));
                    this.I(object, i);
                    continue block26;
                }
                case 10: {
                    if (!this.O(object2, i)) continue block26;
                    evvz.u(object, l, evvz.h(object2, l));
                    this.I(object, i);
                    continue block26;
                }
                case 9: {
                    this.F(object, object2, i);
                    continue block26;
                }
                case 8: {
                    if (!this.O(object2, i)) continue block26;
                    evvz.u(object, l, evvz.h(object2, l));
                    this.I(object, i);
                    continue block26;
                }
                case 7: {
                    if (!this.O(object2, i)) continue block26;
                    evvz.m(object, l, evvz.w(object2, l));
                    this.I(object, i);
                    continue block26;
                }
                case 6: {
                    if (!this.O(object2, i)) continue block26;
                    evvz.s(object, l, evvz.d(object2, l));
                    this.I(object, i);
                    continue block26;
                }
                case 5: {
                    if (!this.O(object2, i)) continue block26;
                    evvz.t(object, l, evvz.f(object2, l));
                    this.I(object, i);
                    continue block26;
                }
                case 4: {
                    if (!this.O(object2, i)) continue block26;
                    evvz.s(object, l, evvz.d(object2, l));
                    this.I(object, i);
                    continue block26;
                }
                case 3: {
                    if (!this.O(object2, i)) continue block26;
                    evvz.t(object, l, evvz.f(object2, l));
                    this.I(object, i);
                    continue block26;
                }
                case 2: {
                    if (!this.O(object2, i)) continue block26;
                    evvz.t(object, l, evvz.f(object2, l));
                    this.I(object, i);
                    continue block26;
                }
                case 1: {
                    if (!this.O(object2, i)) continue block26;
                    evvz.r(object, l, evvz.c(object2, l));
                    this.I(object, i);
                    continue block26;
                }
                case 0: {
                    if (!this.O(object2, i)) continue block26;
                    evvz.q(object, l, evvz.b(object2, l));
                    this.I(object, i);
                }
            }
        }
        evva.J(object, object2);
        if (this.h) {
            evva.n(this.n, object, object2);
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    public final void i(Object var1_1, evut var2_2, evrr var3_10) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [62[TRYBLOCK]], but top level block is 316[CASE]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doClass(Driver.java:84)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:78)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Override
    public final void j(Object object, byte[] byArray, int n, int n2, evqf evqf2) {
        this.c(object, byArray, n, n2, 0, evqf2);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final boolean k(Object var1_1, Object var2_2) {
        block23: for (var3_3 = 0; var3_3 < this.c.length; var3_3 += 3) {
            block43: {
                var4_4 = this.v(var3_3);
                var5_5 = evuk.w(var4_4);
                switch (evuk.u(var4_4)) {
                    default: {
                        continue block23;
                    }
                    case 51: 
                    case 52: 
                    case 53: 
                    case 54: 
                    case 55: 
                    case 56: 
                    case 57: 
                    case 58: 
                    case 59: 
                    case 60: 
                    case 61: 
                    case 62: 
                    case 63: 
                    case 64: 
                    case 65: 
                    case 66: 
                    case 67: 
                    case 68: {
                        var7_6 = this.s(var3_3) & 1048575;
                        if (evvz.d(var1_1, var7_6) == evvz.d(var2_2, var7_6) && evva.o(evvz.h(var1_1, var5_5), evvz.h(var2_2, var5_5))) continue block23;
                        break block43;
                    }
                    case 50: {
                        var9_7 = evva.o(evvz.h(var1_1, var5_5), evvz.h(var2_2, var5_5));
                        ** GOTO lbl16
                    }
                    case 18: 
                    case 19: 
                    case 20: 
                    case 21: 
                    case 22: 
                    case 23: 
                    case 24: 
                    case 25: 
                    case 26: 
                    case 27: 
                    case 28: 
                    case 29: 
                    case 30: 
                    case 31: 
                    case 32: 
                    case 33: 
                    case 34: 
                    case 35: 
                    case 36: 
                    case 37: 
                    case 38: 
                    case 39: 
                    case 40: 
                    case 41: 
                    case 42: 
                    case 43: 
                    case 44: 
                    case 45: 
                    case 46: 
                    case 47: 
                    case 48: 
                    case 49: {
                        var9_7 = evva.o(evvz.h(var1_1, var5_5), evvz.h(var2_2, var5_5));
lbl16:
                        // 2 sources

                        if (var9_7) continue block23;
                        break block43;
                    }
                    case 17: {
                        if (this.M(var1_1, var2_2, var3_3) && evva.o(evvz.h(var1_1, var5_5), evvz.h(var2_2, var5_5))) {
                            continue block23;
                        }
                        break block43;
                    }
                    case 16: {
                        if (this.M(var1_1, var2_2, var3_3) && evvz.f(var1_1, var5_5) == evvz.f(var2_2, var5_5)) {
                            continue block23;
                        }
                        break block43;
                    }
                    case 15: {
                        if (this.M(var1_1, var2_2, var3_3) && evvz.d(var1_1, var5_5) == evvz.d(var2_2, var5_5)) {
                            continue block23;
                        }
                        break block43;
                    }
                    case 14: {
                        if (this.M(var1_1, var2_2, var3_3) && evvz.f(var1_1, var5_5) == evvz.f(var2_2, var5_5)) {
                            continue block23;
                        }
                        break block43;
                    }
                    case 13: {
                        if (this.M(var1_1, var2_2, var3_3) && evvz.d(var1_1, var5_5) == evvz.d(var2_2, var5_5)) {
                            continue block23;
                        }
                        break block43;
                    }
                    case 12: {
                        if (this.M(var1_1, var2_2, var3_3) && evvz.d(var1_1, var5_5) == evvz.d(var2_2, var5_5)) {
                            continue block23;
                        }
                        break block43;
                    }
                    case 11: {
                        if (this.M(var1_1, var2_2, var3_3) && evvz.d(var1_1, var5_5) == evvz.d(var2_2, var5_5)) {
                            continue block23;
                        }
                        break block43;
                    }
                    case 10: {
                        if (this.M(var1_1, var2_2, var3_3) && evva.o(evvz.h(var1_1, var5_5), evvz.h(var2_2, var5_5))) {
                            continue block23;
                        }
                        break block43;
                    }
                    case 9: {
                        if (this.M(var1_1, var2_2, var3_3) && evva.o(evvz.h(var1_1, var5_5), evvz.h(var2_2, var5_5))) {
                            continue block23;
                        }
                        break block43;
                    }
                    case 8: {
                        if (this.M(var1_1, var2_2, var3_3) && evva.o(evvz.h(var1_1, var5_5), evvz.h(var2_2, var5_5))) {
                            continue block23;
                        }
                        break block43;
                    }
                    case 7: {
                        if (this.M(var1_1, var2_2, var3_3) && evvz.w(var1_1, var5_5) == evvz.w(var2_2, var5_5)) {
                            continue block23;
                        }
                        break block43;
                    }
                    case 6: {
                        if (this.M(var1_1, var2_2, var3_3) && evvz.d(var1_1, var5_5) == evvz.d(var2_2, var5_5)) {
                            continue block23;
                        }
                        break block43;
                    }
                    case 5: {
                        if (this.M(var1_1, var2_2, var3_3) && evvz.f(var1_1, var5_5) == evvz.f(var2_2, var5_5)) {
                            continue block23;
                        }
                        break block43;
                    }
                    case 4: {
                        if (this.M(var1_1, var2_2, var3_3) && evvz.d(var1_1, var5_5) == evvz.d(var2_2, var5_5)) {
                            continue block23;
                        }
                        break block43;
                    }
                    case 3: {
                        if (this.M(var1_1, var2_2, var3_3) && evvz.f(var1_1, var5_5) == evvz.f(var2_2, var5_5)) {
                            continue block23;
                        }
                        break block43;
                    }
                    case 2: {
                        if (this.M(var1_1, var2_2, var3_3) && evvz.f(var1_1, var5_5) == evvz.f(var2_2, var5_5)) {
                            continue block23;
                        }
                        break block43;
                    }
                    case 1: {
                        if (this.M(var1_1, var2_2, var3_3) && Float.floatToIntBits(evvz.c(var1_1, var5_5)) == Float.floatToIntBits(evvz.c(var2_2, var5_5))) {
                            continue block23;
                        }
                        break block43;
                    }
                    case 0: 
                }
                if (this.M(var1_1, var2_2, var3_3) && Double.doubleToLongBits(evvz.b(var1_1, var5_5)) == Double.doubleToLongBits(evvz.b(var2_2, var5_5))) continue;
            }
            return false;
        }
        if (!evvu.k(var1_1).equals(evvu.k(var2_2))) {
            return false;
        }
        if (this.h) {
            var10_8 = this.n;
            return var10_8.a(var1_1).equals(var10_8.a(var2_2));
        }
        return true;
    }

    @Override
    public final boolean l(Object object) {
        int n = 0;
        int n2 = 1048575;
        for (int i = 0; i < this.k; ++i) {
            int n3 = this.j[i];
            int n4 = this.p(n3);
            int n5 = this.v(n3);
            int n6 = this.c[n3 + 2];
            int n7 = n6 & 0xFFFFF;
            n6 = 1 << (n6 >>> 20);
            if (n7 != n2) {
                if (n7 != 1048575) {
                    long l = n7;
                    n = b.getInt(object, l);
                }
                n2 = n7;
            }
            if ((0x10000000 & n5) != 0 && !this.P(object, n3, n2, n, n6)) {
                return false;
            }
            n7 = evuk.u(n5);
            if (n7 != 9 && n7 != 17) {
                Object object2;
                Object object3;
                if (n7 != 27) {
                    if (n7 != 60 && n7 != 68) {
                        if (n7 != 49) {
                            if (n7 != 50 || (object3 = (evub)evvz.h(object, evuk.w(n5))).isEmpty() || evuc.a((Object)this.B((int)n3)).c.s != evwi.i) continue;
                            Iterator iterator = object3.values().iterator();
                            object2 = null;
                            while (iterator.hasNext()) {
                                Object v = iterator.next();
                                object3 = object2;
                                if (object2 == null) {
                                    object3 = evuq.a.a(v.getClass());
                                }
                                object2 = object3;
                                if (object3.l(v)) continue;
                                return false;
                            }
                            continue;
                        }
                    } else {
                        if (!this.S(object, n4, n3) || evuk.Q(object, n5, this.z(n3))) continue;
                        return false;
                    }
                }
                if ((object2 = (List)evvz.h(object, evuk.w(n5))).isEmpty()) continue;
                object3 = this.z(n3);
                for (n7 = 0; n7 < object2.size(); ++n7) {
                    if (object3.l(object2.get(n7))) continue;
                    return false;
                }
                continue;
            }
            if (!this.P(object, n3, n2, n, n6) || evuk.Q(object, n5, this.z(n3))) continue;
            return false;
        }
        return !this.h || this.n.a(object).j();
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final void m(Object var1_1, evrg var2_2) {
        var17_3 = this;
        if (var17_3.h && !(var14_4 = var17_3.n.a(var1_1)).i()) {
            var16_5 = var14_4.e();
            var14_4 = (Map.Entry)var16_5.next();
        } else {
            var14_4 = null;
            var16_5 = null;
        }
        var18_6 = var17_3.c;
        var19_7 = evuk.b;
        var4_8 = 1048575;
        var6_9 = 0;
        var3_10 = 0;
        while (true) {
            block101: {
                var15_18 = var14_4;
                if (var6_9 >= var18_6.length) break;
                var10_15 = var17_3.v(var6_9);
                var8_13 = var17_3.p(var6_9);
                var9_14 = evuk.u(var10_15);
                if (var9_14 <= 17) {
                    var11_16 = var18_6[var6_9 + 2];
                    var7_12 = var11_16 & 1048575;
                    var5_11 = var4_8;
                    if (var7_12 != var4_8) {
                        var3_10 = var7_12 == 1048575 ? 0 : var19_7.getInt(var1_1, var7_12);
                        var5_11 = var7_12;
                    }
                    var4_8 = var5_11;
                    var5_11 = var3_10;
                    var7_12 = 1 << (var11_16 >>> 20);
                    var3_10 = var4_8;
                } else {
                    var7_12 = 0;
                    var5_11 = var3_10;
                    var3_10 = var4_8;
                }
                while (var14_4 != null) {
                    var15_18 = var17_3.n;
                    if (((evsk)var14_4.getKey()).b > var8_13) break;
                    var15_18.e(var2_2, (Map.Entry)var14_4);
                    if (var16_5.hasNext()) {
                        var14_4 = (Map.Entry)var16_5.next();
                        continue;
                    }
                    var14_4 = null;
                }
                var12_17 = evuk.w(var10_15);
                switch (var9_14) {
                    default: {
                        var4_8 = var3_10;
lbl47:
                        // 40 sources

                        while (true) {
                            var15_18 = var17_3;
                            break block101;
                            break;
                        }
                    }
                    case 68: {
                        var4_8 = var3_10;
                        if (!var17_3.S(var1_1, var8_13, var6_9)) ** GOTO lbl47
                        var2_2.h(var8_13, var19_7.getObject(var1_1, var12_17), super.z(var6_9));
                        var4_8 = var3_10;
                        ** GOTO lbl47
                    }
                    case 67: {
                        var4_8 = var3_10;
                        if (!var17_3.S(var1_1, var8_13, var6_9)) ** GOTO lbl47
                        var2_2.p(var8_13, evuk.x(var1_1, var12_17));
                        var4_8 = var3_10;
                        ** GOTO lbl47
                    }
                    case 66: {
                        var4_8 = var3_10;
                        if (!var17_3.S(var1_1, var8_13, var6_9)) ** GOTO lbl47
                        var2_2.o(var8_13, evuk.q(var1_1, var12_17));
                        var4_8 = var3_10;
                        ** GOTO lbl47
                    }
                    case 65: {
                        var4_8 = var3_10;
                        if (!var17_3.S(var1_1, var8_13, var6_9)) ** GOTO lbl47
                        var2_2.n(var8_13, evuk.x(var1_1, var12_17));
                        var4_8 = var3_10;
                        ** GOTO lbl47
                    }
                    case 64: {
                        var4_8 = var3_10;
                        if (!var17_3.S(var1_1, var8_13, var6_9)) ** GOTO lbl47
                        var2_2.m(var8_13, evuk.q(var1_1, var12_17));
                        var4_8 = var3_10;
                        ** GOTO lbl47
                    }
                    case 63: {
                        var4_8 = var3_10;
                        if (!var17_3.S(var1_1, var8_13, var6_9)) ** GOTO lbl47
                        var2_2.d(var8_13, evuk.q(var1_1, var12_17));
                        var4_8 = var3_10;
                        ** GOTO lbl47
                    }
                    case 62: {
                        var4_8 = var3_10;
                        if (!var17_3.S(var1_1, var8_13, var6_9)) ** GOTO lbl47
                        var2_2.r(var8_13, evuk.q(var1_1, var12_17));
                        var4_8 = var3_10;
                        ** GOTO lbl47
                    }
                    case 61: {
                        var4_8 = var3_10;
                        if (!var17_3.S(var1_1, var8_13, var6_9)) ** GOTO lbl47
                        var2_2.b(var8_13, (evqs)var19_7.getObject(var1_1, var12_17));
                        var4_8 = var3_10;
                        ** GOTO lbl47
                    }
                    case 60: {
                        var4_8 = var3_10;
                        if (!var17_3.S(var1_1, var8_13, var6_9)) ** GOTO lbl47
                        var2_2.k(var8_13, var19_7.getObject(var1_1, var12_17), super.z(var6_9));
                        var4_8 = var3_10;
                        ** GOTO lbl47
                    }
                    case 59: {
                        var4_8 = var3_10;
                        if (!var17_3.S(var1_1, var8_13, var6_9)) ** GOTO lbl47
                        evuk.V(var8_13, var19_7.getObject(var1_1, var12_17), var2_2);
                        var4_8 = var3_10;
                        ** GOTO lbl47
                    }
                    case 58: {
                        var4_8 = var3_10;
                        if (!var17_3.S(var1_1, var8_13, var6_9)) ** GOTO lbl47
                        var2_2.a(var8_13, evuk.T(var1_1, var12_17));
                        var4_8 = var3_10;
                        ** GOTO lbl47
                    }
                    case 57: {
                        var4_8 = var3_10;
                        if (!var17_3.S(var1_1, var8_13, var6_9)) ** GOTO lbl47
                        var2_2.e(var8_13, evuk.q(var1_1, var12_17));
                        var4_8 = var3_10;
                        ** GOTO lbl47
                    }
                    case 56: {
                        var4_8 = var3_10;
                        if (!var17_3.S(var1_1, var8_13, var6_9)) ** GOTO lbl47
                        var2_2.f(var8_13, evuk.x(var1_1, var12_17));
                        var4_8 = var3_10;
                        ** GOTO lbl47
                    }
                    case 55: {
                        var4_8 = var3_10;
                        if (!var17_3.S(var1_1, var8_13, var6_9)) ** GOTO lbl47
                        var2_2.i(var8_13, evuk.q(var1_1, var12_17));
                        var4_8 = var3_10;
                        ** GOTO lbl47
                    }
                    case 54: {
                        var4_8 = var3_10;
                        if (!var17_3.S(var1_1, var8_13, var6_9)) ** GOTO lbl47
                        var2_2.s(var8_13, evuk.x(var1_1, var12_17));
                        var4_8 = var3_10;
                        ** GOTO lbl47
                    }
                    case 53: {
                        var4_8 = var3_10;
                        if (!var17_3.S(var1_1, var8_13, var6_9)) ** GOTO lbl47
                        var2_2.j(var8_13, evuk.x(var1_1, var12_17));
                        var4_8 = var3_10;
                        ** GOTO lbl47
                    }
                    case 52: {
                        var4_8 = var3_10;
                        if (!var17_3.S(var1_1, var8_13, var6_9)) ** GOTO lbl47
                        var2_2.g(var8_13, evuk.o(var1_1, var12_17));
                        var4_8 = var3_10;
                        ** GOTO lbl47
                    }
                    case 51: {
                        var4_8 = var3_10;
                        if (!var17_3.S(var1_1, var8_13, var6_9)) ** GOTO lbl47
                        var2_2.c(var8_13, evuk.n(var1_1, var12_17));
                        var4_8 = var3_10;
                        ** GOTO lbl47
                    }
                    case 50: {
                        var20_19 = var19_7.getObject(var1_1, var12_17);
                        var4_8 = var3_10;
                        if (var20_19 == null) ** GOTO lbl47
                        var15_18 = evuc.a(super.B(var6_9));
                        var21_20 = (evub)var20_19;
                        var20_19 = var2_2.a;
                        var22_21 = var21_20.entrySet().iterator();
                        while (true) {
                            var4_8 = var3_10;
                            if (!var22_21.hasNext()) ** GOTO lbl47
                            var21_20 = var22_21.next();
                            var20_19.u(var8_13, 2);
                            var20_19.w(evua.a((evtz)var15_18, var21_20.getKey(), var21_20.getValue()));
                            evua.b((evrf)var20_19, (evtz)var15_18, var21_20.getKey(), var21_20.getValue());
                        }
                    }
                    case 49: {
                        evva.y(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, super.z(var6_9));
                        ** GOTO lbl245
                    }
                    case 48: {
                        evva.F(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, true);
                        ** GOTO lbl245
                    }
                    case 47: {
                        evva.E(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, true);
                        ** GOTO lbl245
                    }
                    case 46: {
                        evva.D(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, true);
                        ** GOTO lbl245
                    }
                    case 45: {
                        evva.C(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, true);
                        ** GOTO lbl245
                    }
                    case 44: {
                        evva.u(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, true);
                        ** GOTO lbl245
                    }
                    case 43: {
                        evva.H(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, true);
                        ** GOTO lbl245
                    }
                    case 42: {
                        evva.r(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, true);
                        ** GOTO lbl245
                    }
                    case 41: {
                        evva.v(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, true);
                        ** GOTO lbl245
                    }
                    case 40: {
                        evva.w(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, true);
                        ** GOTO lbl245
                    }
                    case 39: {
                        evva.z(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, true);
                        ** GOTO lbl245
                    }
                    case 38: {
                        evva.I(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, true);
                        ** GOTO lbl245
                    }
                    case 37: {
                        evva.A(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, true);
                        ** GOTO lbl245
                    }
                    case 36: {
                        evva.x(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, true);
                        ** GOTO lbl245
                    }
                    case 35: {
                        evva.t(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, true);
                        ** GOTO lbl245
                    }
                    case 34: {
                        evva.F(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, false);
                        ** GOTO lbl270
                    }
                    case 33: {
                        evva.E(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, false);
                        ** GOTO lbl270
                    }
                    case 32: {
                        evva.D(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, false);
                        ** GOTO lbl270
                    }
                    case 31: {
                        evva.C(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, false);
                        ** GOTO lbl270
                    }
                    case 30: {
                        evva.u(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, false);
                        ** GOTO lbl270
                    }
                    case 29: {
                        evva.H(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, false);
                        ** GOTO lbl270
                    }
                    case 28: {
                        evva.s(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2);
                        ** GOTO lbl245
                    }
                    case 27: {
                        evva.B(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, super.z(var6_9));
                        ** GOTO lbl245
                    }
                    case 26: {
                        evva.G(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2);
lbl245:
                        // 18 sources

                        var4_8 = var3_10;
                        ** continue;
                    }
                    case 25: {
                        evva.r(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, false);
                        ** GOTO lbl270
                    }
                    case 24: {
                        evva.v(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, false);
                        ** GOTO lbl270
                    }
                    case 23: {
                        evva.w(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, false);
                        ** GOTO lbl270
                    }
                    case 22: {
                        evva.z(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, false);
                        ** GOTO lbl270
                    }
                    case 21: {
                        evva.I(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, false);
                        ** GOTO lbl270
                    }
                    case 20: {
                        evva.A(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, false);
                        ** GOTO lbl270
                    }
                    case 19: {
                        evva.x(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, false);
                        ** GOTO lbl270
                    }
                    case 18: {
                        evva.t(var17_3.p(var6_9), (List)var19_7.getObject(var1_1, var12_17), var2_2, false);
lbl270:
                        // 14 sources

                        var15_18 = var17_3;
                        var4_8 = var3_10;
                        break block101;
                    }
                    case 17: {
                        var15_18 = var17_3;
                        var4_8 = var3_10;
                        if (var17_3.P(var1_1, var6_9, var3_10, var5_11, var7_12)) {
                            var2_2.h(var8_13, var19_7.getObject(var1_1, var12_17), super.z(var6_9));
                            var15_18 = var17_3;
                            var4_8 = var3_10;
                        }
                        break block101;
                    }
                    case 16: {
                        if (var17_3.P(var1_1, var6_9, var3_10, var5_11, var7_12)) {
                            var2_2.p(var8_13, var19_7.getLong(var1_1, var12_17));
                        }
                        ** GOTO lbl348
                    }
                    case 15: {
                        if (var17_3.P(var1_1, var6_9, var3_10, var5_11, var7_12)) {
                            var2_2.o(var8_13, var19_7.getInt(var1_1, var12_17));
                        }
                        ** GOTO lbl348
                    }
                    case 14: {
                        if (var17_3.P(var1_1, var6_9, var3_10, var5_11, var7_12)) {
                            var2_2.n(var8_13, var19_7.getLong(var1_1, var12_17));
                        }
                        ** GOTO lbl348
                    }
                    case 13: {
                        if (var17_3.P(var1_1, var6_9, var3_10, var5_11, var7_12)) {
                            var2_2.m(var8_13, var19_7.getInt(var1_1, var12_17));
                        }
                        ** GOTO lbl348
                    }
                    case 12: {
                        if (var17_3.P(var1_1, var6_9, var3_10, var5_11, var7_12)) {
                            var2_2.d(var8_13, var19_7.getInt(var1_1, var12_17));
                        }
                        ** GOTO lbl348
                    }
                    case 11: {
                        if (var17_3.P(var1_1, var6_9, var3_10, var5_11, var7_12)) {
                            var2_2.r(var8_13, var19_7.getInt(var1_1, var12_17));
                        }
                        ** GOTO lbl348
                    }
                    case 10: {
                        if (var17_3.P(var1_1, var6_9, var3_10, var5_11, var7_12)) {
                            var2_2.b(var8_13, (evqs)var19_7.getObject(var1_1, var12_17));
                        }
                        ** GOTO lbl348
                    }
                    case 9: {
                        var15_18 = var17_3;
                        var4_8 = var3_10;
                        if (var17_3.P(var1_1, var6_9, var3_10, var5_11, var7_12)) {
                            var2_2.k(var8_13, var19_7.getObject(var1_1, var12_17), super.z(var6_9));
                            var15_18 = var17_3;
                            var4_8 = var3_10;
                        }
                        break block101;
                    }
                    case 8: {
                        if (var17_3.P(var1_1, var6_9, var3_10, var5_11, var7_12)) {
                            evuk.V(var8_13, var19_7.getObject(var1_1, var12_17), var2_2);
                        }
                        ** GOTO lbl348
                    }
                    case 7: {
                        if (var17_3.P(var1_1, var6_9, var3_10, var5_11, var7_12)) {
                            var2_2.a(var8_13, evvz.w(var1_1, var12_17));
                        }
                        ** GOTO lbl348
                    }
                    case 6: {
                        if (var17_3.P(var1_1, var6_9, var3_10, var5_11, var7_12)) {
                            var2_2.e(var8_13, var19_7.getInt(var1_1, var12_17));
                        }
                        ** GOTO lbl348
                    }
                    case 5: {
                        if (var17_3.P(var1_1, var6_9, var3_10, var5_11, var7_12)) {
                            var2_2.f(var8_13, var19_7.getLong(var1_1, var12_17));
                        }
                        ** GOTO lbl348
                    }
                    case 4: {
                        if (var17_3.P(var1_1, var6_9, var3_10, var5_11, var7_12)) {
                            var2_2.i(var8_13, var19_7.getInt(var1_1, var12_17));
                        }
                        ** GOTO lbl348
                    }
                    case 3: {
                        if (var17_3.P(var1_1, var6_9, var3_10, var5_11, var7_12)) {
                            var2_2.s(var8_13, var19_7.getLong(var1_1, var12_17));
                        }
                        ** GOTO lbl348
                    }
                    case 2: {
                        if (var17_3.P(var1_1, var6_9, var3_10, var5_11, var7_12)) {
                            var2_2.j(var8_13, var19_7.getLong(var1_1, var12_17));
                        }
                        ** GOTO lbl348
                    }
                    case 1: {
                        if (var17_3.P(var1_1, var6_9, var3_10, var5_11, var7_12)) {
                            var2_2.g(var8_13, evvz.c(var1_1, var12_17));
                        }
lbl348:
                        // 17 sources

                        var15_18 = this;
                        var4_8 = var3_10;
                        break block101;
                    }
                    case 0: 
                }
                var15_18 = var17_3;
                var4_8 = var3_10;
                if (var17_3.P(var1_1, var6_9, var3_10, var5_11, var7_12)) {
                    var2_2.c(var8_13, evvz.b(var1_1, var12_17));
                    var4_8 = var3_10;
                    var15_18 = var17_3;
                }
            }
            var6_9 += 3;
            var3_10 = var5_11;
            var17_3 = var15_18;
        }
        while (var15_18 != null) {
            var17_3.n.e(var2_2, (Map.Entry)var15_18);
            if (var16_5.hasNext()) {
                var15_18 = (Map.Entry)var16_5.next();
                continue;
            }
            var15_18 = null;
        }
        evvu.k(var1_1).h(var2_2);
    }
}
