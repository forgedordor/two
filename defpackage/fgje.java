/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 */
import j$.util.Map$_EL;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class fgje
implements fglr,
fgmc {
    public fgme a;
    private final List b;
    private final Map c;
    private final List d;
    private final BitSet e;
    private final BitSet f;
    private Map g;
    private boolean h;
    private int i;
    private fgij j;
    private fgih k;
    private final fgiw l;

    public fgje(fgiw object) {
        this.l = object;
        Iterator iterator = new ArrayList<fgmb>(((fgiw)object).a);
        ((ArrayList)((Object)iterator)).add(new fgjs());
        ((ArrayList)((Object)iterator)).add(new fgju());
        ((ArrayList)((Object)iterator)).add(new fgjy());
        ((ArrayList)((Object)iterator)).add(new fgjq());
        ((ArrayList)((Object)iterator)).add(new fgka());
        this.b = iterator;
        iterator = ((fgiw)object).b;
        Iterator iterator2 = new HashMap();
        fgje.e(fgiz.a(new fgjp(), new fgke()), iterator2);
        fgje.e(iterator, iterator2);
        this.c = iterator2;
        iterator = new ArrayList(((fgiw)object).c);
        ((ArrayList)((Object)iterator)).add(new fgjw());
        this.d = iterator;
        iterator = ((fgiw)object).d;
        object = new BitSet();
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            ((BitSet)object).set(((Character)iterator.next()).charValue());
        }
        ((BitSet)object).set(33);
        this.f = object;
        iterator2 = this.c.keySet();
        iterator = this.b;
        object = (BitSet)((BitSet)object).clone();
        iterator2 = iterator2.iterator();
        while (iterator2.hasNext()) {
            ((BitSet)object).set(((Character)iterator2.next()).charValue());
        }
        iterator2 = iterator.iterator();
        while (iterator2.hasNext()) {
            iterator = ((fgmb)iterator2.next()).a().iterator();
            while (iterator.hasNext()) {
                ((BitSet)object).set(((Character)iterator.next()).charValue());
            }
        }
        ((BitSet)object).set(91);
        ((BitSet)object).set(93);
        ((BitSet)object).set(33);
        ((BitSet)object).set(10);
        this.e = object;
    }

    private final fgle b() {
        int n;
        Object object = this.a.f();
        this.a.h();
        while ((n = this.a.a()) != 0 && !this.e.get(n)) {
            this.a.h();
        }
        Object object2 = this.a;
        fglz fglz2 = ((fgme)object2).e((fgmd)object, ((fgme)object2).f());
        object2 = fglz2.a();
        int n2 = -1;
        if (n == 10) {
            int n3;
            n = ((String)object2).length() - 1;
            while (true) {
                n3 = n2;
                if (n < 0) break;
                if (object2.charAt(n) != ' ') {
                    n3 = n;
                    break;
                }
                --n;
            }
            n = n3 + 1;
            this.i = ((String)object2).length() - n;
            object = ((String)object2).substring(0, n);
        } else {
            object = object2;
            if (n == 0) {
                object = ((String)object2).substring(0, fgmp.d((CharSequence)object2, ((String)object2).length() - 1, 0) + 1);
            }
        }
        object = new fglo((String)object);
        ((fgle)object).j(fglz2.b());
        return object;
    }

    private final void c(fgih fgih2) {
        fgih fgih3 = this.k;
        if (fgih3 != null) {
            fgih3.i = true;
        }
        this.k = fgih2;
    }

    private static void d(char c, fgmm fgmm2, Map map) {
        if (map.put(Character.valueOf(c), fgmm2) == null) {
            return;
        }
        throw new IllegalArgumentException(a.K(c, "Delimiter processor conflict with delimiter char '", "'"));
    }

    private static void e(Iterable object, Map map) {
        Iterator iterator = object.iterator();
        while (iterator.hasNext()) {
            char c;
            fgmm fgmm2 = (fgmm)iterator.next();
            char c2 = fgmm2.b();
            if (c2 == (c = fgmm2.a())) {
                Character c3 = Character.valueOf(c2);
                fgmm fgmm3 = (fgmm)map.get(c3);
                if (fgmm3 != null && fgmm3.b() == fgmm3.a()) {
                    if (fgmm3 instanceof fgjm) {
                        object = (fgjm)fgmm3;
                    } else {
                        object = new fgjm(c2);
                        ((fgjm)object).e(fgmm3);
                    }
                    ((fgjm)object).e(fgmm2);
                    map.put(c3, object);
                    continue;
                }
                fgje.d(c2, fgmm2, map);
                continue;
            }
            fgje.d(c2, fgmm2, map);
            fgje.d(c, fgmm2, map);
        }
    }

    private final void f(fgle fgle2) {
        fgle fgle3 = fgle2.f;
        if (fgle3 != null) {
            int n;
            fgle fgle4;
            fgle fgle5;
            fgle fgle6 = fgle2.g;
            int n2 = 0;
            fgle2 = null;
            fgle fgle7 = null;
            while (true) {
                fgle5 = fgle2;
                fgle4 = fgle7;
                n = n2;
                if (fgle3 == null) break;
                if (fgle3 instanceof fglo) {
                    fgle5 = (fglo)fgle3;
                    fgle7 = fgle2;
                    if (fgle2 == null) {
                        fgle7 = fgle5;
                    }
                    n2 += ((fglo)fgle5).a.length();
                    fgle2 = fgle7;
                    fgle7 = fgle5;
                } else {
                    this.g((fglo)fgle2, (fglo)fgle7, n2);
                    this.f(fgle3);
                    n2 = 0;
                    fgle2 = null;
                    fgle7 = null;
                }
                if (fgle3 == fgle6) {
                    fgle5 = fgle2;
                    fgle4 = fgle7;
                    n = n2;
                    break;
                }
                fgle3 = fgle3.i;
            }
            this.g((fglo)fgle5, (fglo)fgle4, n);
        }
    }

    private final void g(fglo fglo2, fglo fgle2, int n) {
        if (fglo2 != null && fgle2 != null && fglo2 != fgle2) {
            fglm fglm2;
            StringBuilder stringBuilder = new StringBuilder(n);
            stringBuilder.append(fglo2.a);
            if (this.h) {
                fglm2 = new fglm();
                fglm2.b(fglo2.f());
            } else {
                fglm2 = null;
            }
            fgle fgle3 = fglo2.i;
            fgle fgle4 = fgle2.i;
            fgle2 = fgle3;
            while (fgle2 != fgle4) {
                stringBuilder.append(((fglo)fgle2).a);
                if (fglm2 != null) {
                    fglm2.b(fgle2.f());
                }
                fgle3 = fgle2.i;
                fgle2.k();
                fgle2 = fgle3;
            }
            fglo2.a = stringBuilder.toString();
            if (fglm2 != null) {
                fglo2.j(fglm2.a());
            }
        }
    }

    private final void h(fgij fgij2) {
        Object object;
        Object object2;
        HashMap<Character, fgij> hashMap = new HashMap<Character, fgij>();
        Object object3 = this.j;
        while (true) {
            object2 = object3;
            if (object3 == null) break;
            object = ((fgij)object3).f;
            object2 = object3;
            if (object == fgij2) break;
            object3 = object;
        }
        while (true) {
            if (object2 == null) {
                while ((object2 = this.j) != null && object2 != fgij2) {
                    this.i((fgij)object2);
                }
                return;
            }
            object3 = this.c;
            char c = ((fgij)object2).b;
            object = (fgmm)object3.get(Character.valueOf(c));
            if (((fgij)object2).e && object != null) {
                int n;
                int n2;
                int n3;
                block16: {
                    char c2 = object.b();
                    object3 = ((fgij)object2).f;
                    n3 = 0;
                    n2 = 0;
                    while (object3 != null && object3 != fgij2 && object3 != hashMap.get(Character.valueOf(c))) {
                        int n4 = n3;
                        n = n2;
                        if (((fgij)object3).d) {
                            n4 = n3;
                            n = n2;
                            if (((fgij)object3).b == c2) {
                                n2 = object.d((fgij)object3, (fgij)object2);
                                int n5 = 1;
                                n4 = 1;
                                n = n2;
                                if (n2 > 0) {
                                    n3 = 1;
                                    n = n5;
                                    break block16;
                                }
                            }
                        }
                        object3 = ((fgij)object3).f;
                        n3 = n4;
                        n2 = n;
                    }
                    n = 0;
                }
                if (n == 0) {
                    if (n3 == 0) {
                        hashMap.put(Character.valueOf(c), ((fgij)object2).f);
                        if (!((fgij)object2).d) {
                            this.i((fgij)object2);
                        }
                    }
                    object2 = ((fgij)object2).g;
                    continue;
                }
                for (n3 = 0; n3 < n2; ++n3) {
                    object = ((fgij)object3).a;
                    ((fglo)object.remove(object.size() - 1)).k();
                }
                for (n3 = 0; n3 < n2; ++n3) {
                    ((fglo)((fgij)object2).a.remove(0)).k();
                }
                object = ((fgij)object2).f;
                while (object != null && object != object3) {
                    fgij fgij3 = ((fgij)object).f;
                    this.i((fgij)object);
                    object = fgij3;
                }
                if (((fgij)object3).a() == 0) {
                    this.i((fgij)object3);
                }
                if (((fgij)object2).a() != 0) continue;
                object3 = ((fgij)object2).g;
                this.i((fgij)object2);
                object2 = object3;
                continue;
            }
            object2 = ((fgij)object2).g;
        }
    }

    private final void i(fgij fgij2) {
        fgij fgij3 = fgij2.f;
        if (fgij3 != null) {
            fgij3.g = fgij2.g;
        }
        if ((fgij2 = fgij2.g) == null) {
            this.j = fgij3;
            return;
        }
        fgij2.f = fgij3;
    }

    private final void j() {
        this.k = this.k.f;
    }

    private static final fglo k(fglz fglz2) {
        fglo fglo2 = new fglo(fglz2.a());
        fglo2.j(fglz2.b());
        return fglo2;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final void a(fglz var1_1, fgle var2_2) {
        this.a = fgme.g((fglz)var1_1);
        this.h = var1_1.b().isEmpty() ^ true;
        var6_3 = 0;
        this.i = 0;
        this.j = null;
        this.k = null;
        var15_4 = new HashMap<K, V>();
        for (Object var17_6 : this.b) {
            var16_5 = var17_6.b();
            var17_6 = var17_6.a().iterator();
            while (var17_6.hasNext()) {
                ((List)Map$_EL.computeIfAbsent(var15_4, (Character)var17_6.next(), new fgja())).add(var16_5);
            }
        }
        this.g = var15_4;
        block2: while (true) {
            block58: {
                block63: {
                    block64: {
                        block65: {
                            block79: {
                                block62: {
                                    block87: {
                                        block86: {
                                            block61: {
                                                block85: {
                                                    block59: {
                                                        block84: {
                                                            block82: {
                                                                block60: {
                                                                    block83: {
                                                                        block81: {
                                                                            block80: {
                                                                                block78: {
                                                                                    block66: {
                                                                                        block69: {
                                                                                            block71: {
                                                                                                block72: {
                                                                                                    block77: {
                                                                                                        block76: {
                                                                                                            block73: {
                                                                                                                block74: {
                                                                                                                    block75: {
                                                                                                                        block70: {
                                                                                                                            block68: {
                                                                                                                                block67: {
                                                                                                                                    var15_4 = null;
                                                                                                                                    var3_7 = this.a.a();
                                                                                                                                    if (var3_7 == '\u0000') break block63;
                                                                                                                                    var8_11 = 10;
                                                                                                                                    if (var3_7 == '\n') break block64;
                                                                                                                                    if (var3_7 == '[') break block65;
                                                                                                                                    if (var3_7 == ']') break block66;
                                                                                                                                    if (!this.f.get(var3_7)) break block67;
                                                                                                                                    var16_5 = this.a.f();
                                                                                                                                    var15_4 = this.a.f();
                                                                                                                                    this.a.h();
                                                                                                                                    var1_1 = this.a.f();
                                                                                                                                    if (this.a.k('[')) {
                                                                                                                                        var17_6 = this.a.f();
                                                                                                                                        var18_18 = fgje.k(this.a.e((fgmd)var15_4, (fgmd)var1_1));
                                                                                                                                        var19_19 = fgje.k(this.a.e((fgmd)var1_1, (fgmd)var17_6));
                                                                                                                                        this.c(new fgih((fglo)var18_18, (fgmd)var15_4, (fglo)var19_19, (fgmd)var1_1, (fgmd)var17_6, this.k, this.j));
                                                                                                                                        var15_4 = fgiz.a(var18_18, var19_19);
                                                                                                                                    } else {
                                                                                                                                        var15_4 = null;
                                                                                                                                    }
                                                                                                                                    var1_1 = var15_4;
                                                                                                                                    if (var15_4 != null) break block58;
                                                                                                                                    this.a.i((fgmd)var16_5);
                                                                                                                                }
                                                                                                                                if (this.e.get(var3_7)) break block68;
                                                                                                                                var1_1 = fgiy.a(this.b());
                                                                                                                                break block58;
                                                                                                                            }
                                                                                                                            var15_4 = (List)this.g.get(Character.valueOf(var3_7));
                                                                                                                            if (var15_4 != null) {
                                                                                                                                var1_1 = this.a.f();
                                                                                                                                var16_5 = var15_4.iterator();
                                                                                                                                while (var16_5.hasNext()) {
                                                                                                                                    var15_4 = ((fgma)var16_5.next()).a(this);
                                                                                                                                    if (var15_4 instanceof fgkd) {
                                                                                                                                        var16_5 = var15_4.a;
                                                                                                                                        this.a.i(var15_4.b);
                                                                                                                                        if (this.h && var16_5.f().isEmpty()) {
                                                                                                                                            var15_4 = this.a;
                                                                                                                                            var16_5.j(var15_4.e((fgmd)var1_1, var15_4.f()).b());
                                                                                                                                        }
                                                                                                                                        var1_1 = fgiy.a(var16_5);
                                                                                                                                        break block58;
                                                                                                                                    }
                                                                                                                                    this.a.i((fgmd)var1_1);
                                                                                                                                }
                                                                                                                            }
                                                                                                                            if ((var15_4 = (fgmm)this.c.get(Character.valueOf(var3_7))) == null) break block69;
                                                                                                                            var1_1 = this.a;
                                                                                                                            var9_12 = var1_1.c;
                                                                                                                            if (var9_12 > 0) {
                                                                                                                                var10_13 = var9_12 - 1;
                                                                                                                                var4_8 = var1_1.d.a.charAt(var10_13);
                                                                                                                                var7_10 = var4_8;
                                                                                                                                if (Character.isLowSurrogate(var4_8)) {
                                                                                                                                    var7_10 = var4_8;
                                                                                                                                    if (var10_13 > 0) {
                                                                                                                                        var5_9 = var1_1.d.a.charAt(var9_12 - 2);
                                                                                                                                        var7_10 = var4_8;
                                                                                                                                        if (Character.isHighSurrogate(var5_9)) {
                                                                                                                                            var7_10 = Character.toCodePoint(var5_9, var4_8);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                var7_10 = var1_1.b > 0 ? 10 : var6_3;
                                                                                                                            }
                                                                                                                            var1_1 = this.a.f();
                                                                                                                            if (this.a.c(var3_7) >= var15_4.c()) break block70;
                                                                                                                            this.a.i((fgmd)var1_1);
                                                                                                                            var1_1 = null;
                                                                                                                            break block71;
                                                                                                                        }
                                                                                                                        var16_5 = new ArrayList<E>();
                                                                                                                        this.a.i((fgmd)var1_1);
                                                                                                                        while (this.a.k(var3_7)) {
                                                                                                                            var17_6 = this.a;
                                                                                                                            var16_5.add(fgje.k(var17_6.e((fgmd)var1_1, var17_6.f())));
                                                                                                                            var1_1 = this.a.f();
                                                                                                                        }
                                                                                                                        var1_1 = this.a;
                                                                                                                        var9_12 = var1_1.c;
                                                                                                                        if (var9_12 < var1_1.e) {
                                                                                                                            var4_8 = var1_1.d.a.charAt(var9_12);
                                                                                                                            var8_11 = var4_8;
                                                                                                                            if (Character.isHighSurrogate(var4_8)) {
                                                                                                                                var9_12 = var1_1.c + 1;
                                                                                                                                var8_11 = var4_8;
                                                                                                                                if (var9_12 < var1_1.e) {
                                                                                                                                    var5_9 = var1_1.d.a.charAt(var9_12);
                                                                                                                                    var8_11 = var4_8;
                                                                                                                                    if (Character.isLowSurrogate(var5_9)) {
                                                                                                                                        var8_11 = Character.toCodePoint(var4_8, var5_9);
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } else if (var1_1.b >= var1_1.a.size() - 1) {
                                                                                                                            var8_11 = var6_3;
                                                                                                                        }
                                                                                                                        var9_12 = var7_10 != 0 && !fgmp.e(var7_10) ? var6_3 : 1;
                                                                                                                        var7_10 = var7_10 != 0 && !fgmp.g(var7_10) ? var6_3 : 1;
                                                                                                                        var11_14 = var8_11 != 0 && !fgmp.e(var8_11) ? var6_3 : 1;
                                                                                                                        var8_11 = var8_11 != 0 && !fgmp.g(var8_11) ? var6_3 : 1;
                                                                                                                        var10_13 = var8_11 == 0 && (var11_14 == 0 || var7_10 != 0 || var9_12 != 0) ? 1 : var6_3;
                                                                                                                        var8_11 = var7_10 == 0 && (var9_12 == 0 || var8_11 != 0 || var11_14 != 0) ? 1 : var6_3;
                                                                                                                        if (var3_7 != 95) break block72;
                                                                                                                        if (var10_13 == 0) break block73;
                                                                                                                        if (var8_11 == 0) break block74;
                                                                                                                        if (var9_12 == 0) break block75;
                                                                                                                        var8_11 = 1;
                                                                                                                        var7_10 = 1;
                                                                                                                        break block76;
                                                                                                                    }
                                                                                                                    var9_12 = var6_3;
                                                                                                                    var8_11 = 1;
                                                                                                                    var12_15 = 1;
                                                                                                                    break block77;
                                                                                                                }
                                                                                                                var8_11 = var6_3;
                                                                                                                var7_10 = 1;
                                                                                                                break block76;
                                                                                                            }
                                                                                                            var7_10 = var6_3;
                                                                                                        }
                                                                                                        var9_12 = var7_10;
                                                                                                        var12_15 = var7_10;
                                                                                                    }
                                                                                                    var10_13 = var9_12;
                                                                                                    if (var8_11 == 0) ** GOTO lbl-1000
                                                                                                    var7_10 = var9_12;
                                                                                                    if (var12_15 == 0) ** GOTO lbl-1000
                                                                                                    var10_13 = var9_12;
                                                                                                    if (var11_14 == 0) ** GOTO lbl-1000
                                                                                                    var7_10 = var9_12;
                                                                                                    ** GOTO lbl-1000
                                                                                                }
                                                                                                var7_10 = var10_13 != 0 && var3_7 == var15_4.b() ? 1 : var6_3;
                                                                                                var10_13 = var7_10;
                                                                                                if (var8_11 != 0) {
                                                                                                    var10_13 = var7_10;
                                                                                                    ** if (var3_7 != var15_4.a()) goto lbl-1000
                                                                                                }
                                                                                                ** GOTO lbl-1000
lbl-1000:
                                                                                                // 3 sources

                                                                                                {
                                                                                                    var8_11 = 1;
                                                                                                    ** GOTO lbl157
                                                                                                }
lbl-1000:
                                                                                                // 4 sources

                                                                                                {
                                                                                                    var8_11 = var6_3;
                                                                                                    var7_10 = var10_13;
                                                                                                }
lbl157:
                                                                                                // 2 sources

                                                                                                var1_1 = new fgjb((List)var16_5, (boolean)var7_10, (boolean)var8_11);
                                                                                            }
                                                                                            if (var1_1 == null) {
                                                                                                var15_4 = null;
                                                                                            } else {
                                                                                                var16_5 = this.j;
                                                                                                var15_4 = var1_1.a;
                                                                                                this.j = var16_5 = new fgij((List)var15_4, var3_7, var1_1.c, var1_1.b, (fgij)var16_5);
                                                                                                var1_1 = var16_5.f;
                                                                                                if (var1_1 != null) {
                                                                                                    var1_1.g = var16_5;
                                                                                                }
                                                                                            }
                                                                                            var1_1 = var15_4;
                                                                                            if (var15_4 != null) break block58;
                                                                                        }
                                                                                        var1_1 = fgiy.a(this.b());
                                                                                        break block58;
                                                                                    }
                                                                                    var17_6 = this.a.f();
                                                                                    this.a.h();
                                                                                    var18_18 = this.a.f();
                                                                                    var19_19 = this.k;
                                                                                    if (var19_19 != null) break block78;
                                                                                    var1_1 = fgje.k(this.a.e((fgmd)var17_6, (fgmd)var18_18));
                                                                                    break block79;
                                                                                }
                                                                                if (var19_19.h) break block80;
                                                                                this.j();
                                                                                var1_1 = fgje.k(this.a.e((fgmd)var17_6, (fgmd)var18_18));
                                                                                break block79;
                                                                            }
                                                                            var16_5 = this.a.e(var19_19.e, (fgmd)var17_6).a();
                                                                            var20_20 = this.a.f();
                                                                            var21_21 = this.a;
                                                                            if (var21_21.k('(')) break block81;
                                                                            var1_1 = null;
                                                                            break block59;
                                                                        }
                                                                        var21_21.d();
                                                                        var6_3 = var21_21.a();
                                                                        var1_1 = var21_21.f();
                                                                        if (fgkh.a((fgme)var21_21)) {
                                                                            if (var6_3 == 60) {
                                                                                var1_1 = var21_21.e((fgmd)var1_1, var21_21.f()).a();
                                                                                var1_1 = var1_1.substring(1, var1_1.length() - 1);
                                                                            } else {
                                                                                var1_1 = var21_21.e((fgmd)var1_1, var21_21.f()).a();
                                                                            }
                                                                            var15_4 = fgkf.b((String)var1_1);
                                                                        }
                                                                        if (var15_4 == null) {
                                                                            while (true) {
                                                                                var1_1 = null;
                                                                                break block59;
                                                                                break;
                                                                            }
                                                                        }
                                                                        if (var21_21.d() <= 0) break block82;
                                                                        var1_1 = var21_21.f();
                                                                        if (!var21_21.j()) lbl-1000:
                                                                        // 3 sources

                                                                        {
                                                                            while (true) {
                                                                                var1_1 = null;
                                                                                break block60;
                                                                                break;
                                                                            }
                                                                        }
                                                                        var6_3 = var21_21.a();
                                                                        var3_7 = '\"';
                                                                        if (var6_3 == 34) break block83;
                                                                        var3_7 = '\'';
                                                                        if (var6_3 == 39) break block83;
                                                                        if (var6_3 != 40) ** GOTO lbl-1000
                                                                        var3_7 = ')';
                                                                    }
                                                                    var21_21.h();
                                                                    if (fgkh.c((fgme)var21_21, var3_7) && var21_21.j()) ** break;
                                                                    ** continue;
                                                                    var21_21.h();
                                                                    var1_1 = var21_21.e((fgmd)var1_1, var21_21.f()).a();
                                                                    var1_1 = fgkf.b(var1_1.substring(1, var1_1.length() - 1));
                                                                }
                                                                var21_21.d();
                                                                break block84;
                                                            }
                                                            var1_1 = null;
                                                        }
                                                        if (!var21_21.k(')')) ** continue;
                                                        var1_1 = new fgjc((String)var15_4, (String)var1_1);
                                                    }
                                                    if (var1_1 == null) break block85;
                                                    var15_4 = var19_19.a;
                                                    var20_20 = var1_1.b;
                                                    var1_1 = new fgjd((fglo)var15_4, (String)var16_5, null, var1_1.a, (String)var20_20);
                                                    break block86;
                                                }
                                                this.a.i((fgmd)var20_20);
                                                var15_4 = this.a;
                                                if (!var15_4.k('[')) lbl-1000:
                                                // 3 sources

                                                {
                                                    while (true) {
                                                        var1_1 = null;
                                                        break block61;
                                                        break;
                                                    }
                                                }
                                                var21_21 = var15_4.f();
                                                if (!fgkh.b((fgme)var15_4)) ** GOTO lbl-1000
                                                var1_1 = var15_4.f();
                                                if (var15_4.k(']') && (var1_1 = var15_4.e((fgmd)var21_21, (fgmd)var1_1).a()).length() <= 999) ** break;
                                                ** continue;
                                            }
                                            if (var1_1 == null) {
                                                this.a.i((fgmd)var20_20);
                                            }
                                            var6_3 = var1_1 != null && !var1_1.isEmpty() ? 0 : 1;
                                            var1_1 = var19_19.i != false && var6_3 != 0 && var19_19.a == null ? null : new fgjd(var19_19.a, (String)var16_5, (String)var1_1, null, null);
                                        }
                                        if (var1_1 != null) break block87;
                                        var1_1 = null;
                                        break block62;
                                    }
                                    var21_21 = this.a.f();
                                    var20_20 = this.d.iterator();
                                    while (var20_20.hasNext()) {
                                        block92: {
                                            block95: {
                                                block96: {
                                                    block93: {
                                                        block94: {
                                                            block89: {
                                                                block91: {
                                                                    block90: {
                                                                        block88: {
                                                                            var15_4 = (fgjw)var20_20.next();
                                                                            var22_22 = this.a;
                                                                            var23_23 = this.l;
                                                                            var15_4 = var1_1.d;
                                                                            if (var15_4 == null) break block88;
                                                                            var15_4 = fgjw.a((fgjd)var1_1, var22_22, (String)var15_4, var1_1.e);
                                                                            break block89;
                                                                        }
                                                                        var16_5 = var1_1.c;
                                                                        if (var16_5 == null) break block90;
                                                                        var15_4 = var16_5;
                                                                        if (!var16_5.isEmpty()) break block91;
                                                                    }
                                                                    var15_4 = var1_1.b;
                                                                }
                                                                if ((var16_5 = var23_23.e.a(fglb.class)) == null) {
                                                                    var15_4 = null;
                                                                } else {
                                                                    var15_4 = fgkf.a((String)var15_4);
                                                                    var15_4 = var16_5.b.get(var15_4);
                                                                }
                                                                var15_4 = (fglb)var15_4;
                                                                var15_4 = var15_4 != null ? fgjw.a((fgjd)var1_1, var22_22, var15_4.b, var15_4.c) : null;
                                                            }
                                                            if (!(var15_4 instanceof fgkc)) {
                                                                this.a.i((fgmd)var21_21);
                                                                continue;
                                                            }
                                                            var16_5 = var15_4.a;
                                                            var1_1 = var15_4.b;
                                                            var14_17 = var15_4.c;
                                                            var6_3 = var15_4.d;
                                                            this.a.i((fgmd)var1_1);
                                                            var20_20 = var19_19.c;
                                                            var1_1 = var20_20.i;
                                                            while (var1_1 != null) {
                                                                var15_4 = var1_1.i;
                                                                var16_5.h((fgle)var1_1);
                                                                var1_1 = var15_4;
                                                            }
                                                            var13_16 = var14_17;
                                                            if (!this.h) break block92;
                                                            if (!var14_17) break block93;
                                                            var1_1 = var19_19.b;
                                                            if (var1_1 == null) break block94;
                                                            var13_16 = true;
                                                            break block95;
                                                        }
                                                        var13_16 = true;
                                                        break block96;
                                                    }
                                                    var13_16 = false;
                                                }
                                                var1_1 = var19_19.d;
                                            }
                                            var15_4 = this.a;
                                            var16_5.j(var15_4.e((fgmd)var1_1, var15_4.f()).b());
                                        }
                                        this.h(var19_19.g);
                                        this.f((fgle)var16_5);
                                        if (var13_16 && (var1_1 = var19_19.a) != null) {
                                            var1_1.k();
                                        }
                                        var20_20.k();
                                        this.j();
                                        var1_1 = var16_5;
                                        if (var19_19.a == null) {
                                            var15_4 = this.k;
                                            while (true) {
                                                var1_1 = var16_5;
                                                if (var15_4 != null) {
                                                    if (var15_4.a == null) {
                                                        var15_4.h = false;
                                                    }
                                                    var15_4 = var15_4.f;
                                                    continue;
                                                }
                                                ** GOTO lbl345
                                                break;
                                            }
                                        }
                                        break block62;
                                    }
                                    var1_1 = null;
                                }
                                var6_3 = 0;
                                if (var1_1 == null) {
                                    this.a.i((fgmd)var18_18);
                                    this.j();
                                    var1_1 = fgje.k(this.a.e((fgmd)var17_6, (fgmd)var18_18));
                                }
                            }
                            var1_1 = fgiy.a(var1_1);
                            break block58;
                        }
                        var1_1 = this.a.f();
                        this.a.h();
                        var15_4 = this.a.f();
                        var16_5 = fgje.k(this.a.e((fgmd)var1_1, (fgmd)var15_4));
                        this.c(new fgih(null, null, (fglo)var16_5, (fgmd)var1_1, (fgmd)var15_4, this.k, this.j));
                        var1_1 = fgiy.a(var16_5);
                        break block58;
                    }
                    this.a.h();
                    var1_1 = this.i >= 2 ? new fgku() : new fglk();
                    var1_1 = fgiy.a(var1_1);
                    break block58;
                }
                var1_1 = null;
            }
            if (var1_1 == null) {
                this.h(null);
                this.f(var2_2);
                return;
            }
            var1_1 = var1_1.iterator();
            while (true) {
                if (!var1_1.hasNext()) continue block2;
                var2_2.h((fgle)var1_1.next());
            }
            break;
        }
    }
}
