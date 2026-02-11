/* Decompiled by CFR (replacing failed JADX output) */

/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 */
import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.time.Instant;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

public final class awmk
implements awnf {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/core/group/CachingGroupManager");
    public final awjh b;
    public final awgx c;
    public final awgx d;
    public final fcsu e;
    public final fdjx f;
    public final awms g;
    public final eizx h;
    public final eizx i;
    public final awnb j;
    public final awlc k;
    public final arel l;
    private final awzf m;
    private final fcsu n;
    private final fcyh o;
    private final ardq p;
    private final awxo q;

    public awmk(awjh awjh2, awzf awzf2, awgx awgx2, awgx awgx3, fcsu fcsu2, fcsu fcsu3, fdjx fdjx2, fcyh fcyh2, awms awms2, eizx eizx2, eizx eizx3, awnb awnb2, ardq ardq2, awlc awlc2, arel arel2, awxo awxo2) {
        awjh2.getClass();
        awzf2.getClass();
        awgx2.getClass();
        awgx3.getClass();
        fcsu2.getClass();
        fcsu3.getClass();
        fdjx2.getClass();
        fcyh2.getClass();
        eizx2.getClass();
        eizx3.getClass();
        awlc2.getClass();
        awxo2.getClass();
        this.b = awjh2;
        this.m = awzf2;
        this.c = awgx2;
        this.d = awgx3;
        this.e = fcsu2;
        this.n = fcsu3;
        this.f = fdjx2;
        this.o = fcyh2;
        this.g = awms2;
        this.h = eizx2;
        this.i = eizx3;
        this.j = awnb2;
        this.p = ardq2;
        this.k = awlc2;
        this.l = arel2;
        this.q = awxo2;
    }

    public static final boolean t(awpz object) {
        Object object2 = ((awpz)object).a;
        Object object3 = ((awmp)object2).d;
        object = ((awpz)object).b;
        awmv awmv2 = ((awmp)object).d;
        Instant instant = Instant.EPOCH;
        instant.getClass();
        object3 = awmp.c((awmp)object2, null, awmt.a((awmt)object3, null, null, null, null, null, null, instant, null, null, 447), 7);
        object2 = Instant.EPOCH;
        object2.getClass();
        return !fdbq.f(object3, awmp.c((awmp)object, null, awmt.a((awmt)awmv2, null, null, null, null, null, null, (Instant)object2, null, null, 447), 7));
    }

    @Override
    public final awjl a(awpx awpx2) {
        awpx2.getClass();
        return awjg.a(awpx2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object b(awpx var1_1, awnc var2_2, awmr var3_3, fcxy var4_4) {
        block10: {
            block15: {
                block13: {
                    block14: {
                        block12: {
                            block11: {
                                block7: {
                                    block8: {
                                        block9: {
                                            if (!(var4_4 /* !! */  instanceof awlg)) ** GOTO lbl-1000
                                            var6_5 = (awlg)var4_4 /* !! */ ;
                                            var5_6 = var6_5.c;
                                            if ((var5_6 & -2147483648) != 0) {
                                                var6_5.c = var5_6 + -2147483648;
                                            } else lbl-1000:
                                            // 2 sources

                                            {
                                                var6_5 = new awlg(this, (fcxy)var4_4 /* !! */ );
                                            }
                                            var4_4 /* !! */  = var6_5.a;
                                            var9_7 = fcyl.a;
                                            var5_6 = var6_5.c;
                                            if (var5_6 == 0) break block7;
                                            if (var5_6 == 1) break block8;
                                            if (var5_6 != 2) break block9;
                                            var3_3 = var6_5.f;
                                            var2_2 = var6_5.e;
                                            var1_1 = var6_5.d;
                                            fctl.b(var4_4 /* !! */ );
                                            var6_5 = var3_3;
                                            break block10;
                                        }
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    var3_3 = var6_5.f;
                                    var2_2 = var6_5.e;
                                    var1_1 = var6_5.d;
                                    fctl.b(var4_4 /* !! */ );
                                    var7_8 = var4_4 /* !! */ ;
                                    var4_4 /* !! */  = var3_3;
                                    break block11;
                                }
                                fctl.b(var4_4 /* !! */ );
                                if (!this.l.a()) break block12;
                                var6_5.d = var1_1;
                                var6_5.e = var2_2;
                                var6_5.f = var3_3;
                                var6_5.c = 1;
                                var7_8 = var8_9 /* !! */  = this.f((fcxy)var6_5);
                                var4_4 /* !! */  = var3_3;
                                if (var8_9 /* !! */  == var9_7) break block13;
                            }
                            var7_8 = (Map)var7_8;
                            var3_3 = var1_1;
                            var1_1 = var2_2;
                            var2_2 = var4_4 /* !! */ ;
                            break block14;
                        }
                        var4_4 /* !! */  = var1_1;
                        var1_1 = var2_2;
                        var2_2 = var3_3;
                        var7_8 = fcvp.a;
                        var3_3 = var4_4 /* !! */ ;
                    }
                    var4_4 /* !! */  = this.j;
                    var6_5.d = var3_3;
                    var6_5.e = var1_1;
                    var6_5.f = var2_2;
                    var6_5.c = 2;
                    var4_4 /* !! */  = var4_4 /* !! */ .d(var2_2.b, (Map)var7_8, (fcxy)var6_5);
                    if (var4_4 /* !! */  != var9_7) break block15;
                }
                return var9_7;
            }
            var6_5 = var2_2;
            var2_2 = var1_1;
            var1_1 = var3_3;
        }
        var3_3 = var6_5.a;
        var7_8 = (awmt)var3_3;
        var8_9 /* !! */  = var7_8.c;
        var6_5 = (awnn)var4_4 /* !! */ ;
        var4_4 /* !! */  = awmu.c;
        if (var8_9 /* !! */  == var4_4 /* !! */  || var8_9 /* !! */  == awmu.d) {
            var3_3 = var4_4 /* !! */ ;
            if (var6_5.a().isEmpty()) {
                var3_3 = awmu.d;
            }
            var3_3 = awmt.a((awmt)var7_8, null, (awmu)var3_3, null, null, null, null, null, null, null, 509);
        }
        var1_1 = new awmp((awpx)var1_1, (awnc)var2_2, (awnn)var6_5, (awmv)var3_3);
        return var1_1;
    }

    /*
     * Could not resolve type clashes
     * Unable to fully structure code
     */
    public final Object c(Set var1_1, fcxy var2_2) {
        block8: {
            block12: {
                block9: {
                    block10: {
                        block11: {
                            if (!(var2_2 instanceof awlh)) ** GOTO lbl-1000
                            var4_3 = (awlh)var2_2;
                            var3_4 = var4_3.g;
                            if ((var3_4 & -2147483648) != 0) {
                                var4_3.g = var3_4 + -2147483648;
                                var2_2 = var4_3;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var2_2 = new awlh(this, (fcxy)var2_2);
                            }
                            var6_5 = var2_2.e;
                            var14_6 = fcyl.a;
                            var3_4 = var2_2.g;
                            if (var3_4 == 0) break block9;
                            if (var3_4 == 1) break block10;
                            if (var3_4 != 2) break block11;
                            var4_3 = var2_2.h;
                            var1_1 = var2_2.d;
                            var5_7 = var2_2.c;
                            var7_8 = var2_2.b;
                            var8_9 = var2_2.a;
                            fctl.b(var6_5);
                            ** GOTO lbl-1000
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    var4_3 = var2_2.b;
                    var1_1 = var2_2.a;
                    fctl.b(var6_5);
                    break block12;
                }
                fctl.b(var6_5);
                var4_3 = new ArrayList<awjl>(fcva.p((Iterable)var1_1, 10));
                var5_7 = var1_1.iterator();
                while (var5_7.hasNext()) {
                    var4_3.add(((awnk)var5_7.next()).a);
                }
                var5_7 = this.m;
                var2_2.a = var1_1;
                var2_2.b = var4_3;
                var2_2.g = 1;
                var6_5 = var5_7.e((fcxy)var2_2);
                if (var6_5 == var14_6) break block8;
            }
            var6_5 = (Iterable)var6_5;
            var5_7 = new ArrayList<Object>(fcva.p((Iterable)var6_5, 10));
            var6_5 = var6_5.iterator();
            while (var6_5.hasNext()) {
                var5_7.add(((awxn)var6_5.next()).b());
            }
            var9_10 = new ArrayList<E>();
            var10_11 = var5_7.iterator();
            var6_5 = var4_3;
            var4_3 = var1_1;
            var11_12 = var2_2;
            while (var10_11.hasNext()) {
                var13_14 = (axcm)var10_11.next();
                var1_1 = this.b;
                var13_14.getClass();
                var11_12.a = var4_3;
                var11_12.b = var6_5;
                var11_12.c = var9_10;
                var11_12.d = var10_11;
                var11_12.h = var13_14;
                var11_12.g = 2;
                var12_13 = var1_1.d(var13_14, (fcxy)var11_12);
                var2_2 = var11_12;
                var1_1 = var10_11;
                var5_7 = var9_10;
                var7_8 = var6_5;
                var8_9 = var4_3;
                var4_3 = var13_14;
                var6_5 = var12_13;
                if (var12_13 == var14_6) break block8;
            }
lbl-1000:
            // 2 sources

            {
                var6_5 = (awjl)var6_5;
                var12_13 = var6_5 != null ? new fcti<A, B>(var4_3, var6_5) : null;
                var11_12 = var2_2;
                var10_11 = var1_1;
                var9_10 = var5_7;
                var6_5 = var7_8;
                var4_3 = var8_9;
                if (var12_13 == null) continue;
                var5_7.add(var12_13);
                var11_12 = var2_2;
                var10_11 = var1_1;
                var9_10 = var5_7;
                var6_5 = var7_8;
                var4_3 = var8_9;
                continue;
            }
            var2_2 = fcwa.k(var9_10);
            var1_1 = new LinkedHashMap<K, V>();
            for (Object var2_2 : var2_2.entrySet()) {
                if (!var6_5.contains(var2_2.getValue())) continue;
                var1_1.put(var2_2.getKey(), var2_2.getValue());
            }
            return new awnn((Set)var4_3, (Map)var1_1);
        }
        return var14_6;
    }

    @Override
    public final Object d(awmn awmn2, fcxy fcxy2) {
        return fdin.a(this.f.hE(), new awln(this, (awmm)awmn2, null), fcxy2);
    }

    @Override
    public final Object e(List list, fcxy fcxy2) {
        return fdin.a(this.f.hE(), new awlk(this, list, null), fcxy2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object f(fcxy var1_1) {
        block7: {
            block12: {
                block8: {
                    block9: {
                        block10: {
                            block11: {
                                if (!(var1_1 instanceof awlo)) ** GOTO lbl-1000
                                var3_2 = (awlo)var1_1;
                                var2_3 = var3_2.e;
                                if ((var2_3 & -2147483648) != 0) {
                                    var3_2.e = var2_3 + -2147483648;
                                    var1_1 = var3_2;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    var1_1 = new awlo(this, (fcxy)var1_1);
                                }
                                var5_4 = var1_1.c;
                                var9_5 = fcyl.a;
                                var2_3 = var1_1.e;
                                if (var2_3 == 0) break block8;
                                if (var2_3 == 1) break block9;
                                if (var2_3 == 2) break block10;
                                if (var2_3 != 3) break block11;
                                var6_6 = var1_1.f;
                                var4_7 = var1_1.b;
                                var3_2 = var1_1.a;
                                fctl.b(var5_4);
                                ** GOTO lbl71
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        var6_6 = var1_1.f;
                        var4_7 = var1_1.b;
                        var3_2 = var1_1.a;
                        fctl.b(var5_4);
                        ** GOTO lbl62
                    }
                    fctl.b(var5_4);
                    break block12;
                }
                fctl.b(var5_4);
                var3_2 = this.m;
                var1_1.e = 1;
                var5_4 = var3_2.e((fcxy)var1_1);
                if (var5_4 == var9_5) break block7;
            }
            var4_7 = (Iterable)var5_4;
            var3_2 = new ArrayList<E>(fcva.p((Iterable)var4_7, 10));
            var4_7 = var4_7.iterator();
            while (var4_7.hasNext()) {
                var3_2.add(((awxn)var4_7.next()).b());
            }
            var4_7 = new ArrayList<E>();
            var3_2 = var3_2.iterator();
            while (var3_2.hasNext()) {
                block13: {
                    var6_6 = (axcm)var3_2.next();
                    var5_4 = this.q;
                    var6_6.getClass();
                    var1_1.a = var4_7;
                    var1_1.b = var3_2;
                    var1_1.f = var6_6;
                    var1_1.e = 2;
                    var5_4 = var5_4.c((axcm)var6_6, (fcxy)var1_1);
                    if (var5_4 == var9_5) break block7;
                    var7_8 = var3_2;
                    var3_2 = var4_7;
                    var4_7 = var7_8;
lbl62:
                    // 2 sources

                    var5_4 = (aubq)var5_4;
                    if (var5_4 != null) {
                        var7_8 = this.b;
                        var1_1.a = var3_2;
                        var1_1.b = var4_7;
                        var1_1.f = var6_6;
                        var1_1.e = 3;
                        if ((var5_4 = var7_8.c((aubq)var5_4, (fcxy)var1_1)) == var9_5) break block7;
                    }
                    break block13;
lbl71:
                    // 2 sources

                    var6_6 = new fcti<A, B>(var6_6, var5_4);
                    var5_4 = var1_1;
lbl73:
                    // 2 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
                var6_6 = null;
                var5_4 = var1_1;
                ** continue;
                var7_8 = var4_7;
                var8_9 = var3_2;
                var1_1 = var5_4;
                var3_2 = var7_8;
                var4_7 = var8_9;
                if (var6_6 == null) continue;
                var8_9.add((Object)var6_6);
                var1_1 = var5_4;
                var3_2 = var7_8;
                var4_7 = var8_9;
            }
            return fcwa.k((Iterable)var4_7);
        }
        return var9_5;
    }

    /*
     * Unable to fully structure code
     */
    public final Object g(awpx var1_1, String var2_2, fcxy var3_3) {
        if (!(var3_3 instanceof awlq)) ** GOTO lbl-1000
        var5_4 = (awlq)var3_3;
        var4_5 = var5_4.c;
        if ((var4_5 & -2147483648) != 0) {
            var5_4.c = var4_5 + -2147483648;
            var3_3 = var5_4;
        } else lbl-1000:
        // 2 sources

        {
            var3_3 = new awlq(this, (fcxy)var3_3);
        }
        var5_4 = var3_3.a;
        var6_6 = fcyl.a;
        var4_5 = var3_3.c;
        if (var4_5 == 0) ** GOTO lbl18
        if (var4_5 == 1) {
            fctl.b(var5_4);
            var1_1 = var5_4;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
lbl18:
            // 1 sources

            fctl.b(var5_4);
            var5_4 = botm.e();
            var5_4.A("CachingGroupManager#subscribeConversationChange");
            var5_4.f(new awld());
            var5_4.i(new awle((String)var2_2));
            var5_4.a().M(new awme(this, (awpx)var1_1));
            var1_1 = eicg.a(this.o);
            var2_2 = new awlp(null, (String)var2_2);
            var3_3.c = 1;
            var1_1 = var2_2 = fdin.a((fcyh)var1_1, (fdat)var2_2, (fcxy)var3_3);
            if (var2_2 == var6_6) {
                return var6_6;
            }
        }
        var1_1 = (ekgb)var1_1;
        var1_1.getClass();
        return fcva.P((List)var1_1);
    }

    @Override
    public final /* synthetic */ Object h(awpx awpx2, fcxy fcxy2) {
        return awnd.a(this, awpx2, fcxy2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object i(awpx var1_1, fcxy var2_2) {
        block23: {
            block24: {
                block20: {
                    block21: {
                        block22: {
                            block16: {
                                block17: {
                                    block18: {
                                        block19: {
                                            if (!(var2_2 /* !! */  instanceof awlt)) ** GOTO lbl-1000
                                            var4_3 = (awlt)var2_2 /* !! */ ;
                                            var3_4 = var4_3.e;
                                            if ((var3_4 & -2147483648) != 0) {
                                                var4_3.e = var3_4 + -2147483648;
                                            } else lbl-1000:
                                            // 2 sources

                                            {
                                                var4_3 = new awlt(this, (fcxy)var2_2 /* !! */ );
                                            }
                                            var2_2 /* !! */  = var4_3.c;
                                            var7_5 /* !! */  = fcyl.a;
                                            var3_4 = var4_3.e;
                                            if (var3_4 == 0) break block16;
                                            if (var3_4 == 1) break block17;
                                            if (var3_4 == 2) break block18;
                                            if (var3_4 != 3) break block19;
                                            var7_5 /* !! */  = var4_3.f;
                                            var1_1 = (awpx)var4_3.b;
                                            var5_6 = (bojh)var4_3.a;
                                            fctl.b(var2_2 /* !! */ );
                                            var6_7 = var2_2 /* !! */ ;
                                            var2_2 /* !! */  = var7_5 /* !! */ ;
                                            var4_3 = var1_1;
                                            break block20;
                                        }
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    var6_7 = (awjb)var4_3.b;
                                    var1_1 = (awpx)var4_3.a;
                                    fctl.b(var2_2 /* !! */ );
                                    var5_6 = var2_2 /* !! */ ;
                                    var2_2 /* !! */  = var6_7;
                                    break block21;
                                }
                                var1_1 = (awpx)var4_3.a;
                                fctl.b(var2_2 /* !! */ );
                                break block22;
                            }
                            fctl.b(var2_2 /* !! */ );
                            var5_6 = this.b;
                            var2_2 /* !! */  = awjg.a((awpx)var1_1);
                            var4_3.a = var1_1;
                            var4_3.e = 1;
                            var2_2 /* !! */  = var5_6.e((awjl)var2_2 /* !! */ , (fcxy)var4_3);
                            if (var2_2 /* !! */  == var7_5 /* !! */ ) break block23;
                        }
                        var2_2 /* !! */  = (awjb)var2_2 /* !! */ ;
                        if (var2_2 /* !! */ .b != awja.c) break block24;
                        var5_6 = var2_2 /* !! */ .c;
                        var4_3.a = var1_1;
                        var4_3.b = var2_2 /* !! */ ;
                        var4_3.e = 2;
                        if ((var5_6 = this.g((awpx)var1_1, (String)var5_6, (fcxy)var4_3)) == var7_5 /* !! */ ) break block23;
                    }
                    var5_6 = (bojh)var5_6;
                    var2_2 /* !! */  = new awnc(var2_2 /* !! */ .c);
                    var4_3.a = var5_6;
                    var4_3.b = var1_1;
                    var4_3.f = var2_2 /* !! */ ;
                    var4_3.e = 3;
                    var6_7 = this.j((awpx)var1_1, (bojh)var5_6, (fcxy)var4_3);
                    if (var6_7 == var7_5 /* !! */ ) break block23;
                    var4_3 = var1_1;
                }
                var12_8 = (awnn)var6_7;
                if (var5_6 == null) ** GOTO lbl120
                if (var5_6.k() == 2) {
                    var1_1 = var5_6.ad();
                    var9_9 = null;
                    var6_7 = var1_1 != null ? new awml((String)var1_1) : null;
                    if (var5_6.A() == avoe.d) {
                        var1_1 = awmu.e;
                    } else {
                        switch (var5_6.n()) {
                            default: {
                                Objects.toString(var5_6);
                                throw new IllegalArgumentException("Unsupported ConversationJoinState ".concat(var5_6.toString()));
                            }
                            case 8: {
                                var1_1 = awmu.b;
                                break;
                            }
                            case 2: 
                            case 5: 
                            case 6: {
                                var1_1 = awmu.d;
                                break;
                            }
                            case 1: 
                            case 3: 
                            case 4: 
                            case 7: {
                                var1_1 = awmu.a;
                                break;
                            }
                            case 0: {
                                var1_1 = awmu.c;
                                break;
                            }
                        }
                    }
                    var7_5 /* !! */  = var5_6.Y();
                    if (var5_6.H() != bvdp.a) {
                        var7_5 /* !! */  = null;
                    }
                    if ((var8_10 = var5_6.z()) == null || fdbq.f(var8_10, Uri.EMPTY)) {
                        var8_10 = null;
                    }
                    if ((var10_11 = var5_6.av()) != null) {
                        var9_9 = evwm.a((byte[])var10_11);
                    }
                    var13_12 = var5_6.L();
                    var13_12.getClass();
                    var10_11 = var5_6.P();
                    var10_11.getClass();
                    var11_13 = (Instant)fdct.b((Optional)var10_11);
                    var10_11 = var11_13;
                    if (var11_13 == null) {
                        var10_11 = Instant.EPOCH;
                    }
                    var10_11.getClass();
                    var5_6 = var5_6.w() != -1L ? Instant.ofEpochMilli(var5_6.w()) : Instant.EPOCH;
                    var5_6.getClass();
                    var1_1 = new awmt((awml)var6_7, (awmu)var1_1, (String)var7_5 /* !! */ , var8_10, var9_9, var13_12, (Instant)var10_11, (Instant)var5_6, null, 256);
                } else {
                    var3_4 = var5_6.k();
                    var1_1 = new StringBuilder("Unsupported conversation type {");
                    var1_1.append(var3_4);
                    var1_1.append("}");
                    throw new IllegalStateException(var1_1.toString());
lbl120:
                    // 1 sources

                    var1_1 = new awmt(null, null, null, null, null, null, null, null, null, 511);
                }
                return new awmp((awpx)var4_3, (awnc)var2_2 /* !! */ , var12_8, (awmv)var1_1);
            }
            throw new IllegalStateException("Check failed.");
        }
        return var7_5 /* !! */ ;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object j(awpx var1_1, bojh var2_2, fcxy var3_3) {
        block18: {
            block20: {
                block14: {
                    block13: {
                        block19: {
                            block15: {
                                block16: {
                                    block17: {
                                        if (!(var3_3 instanceof awlv)) ** GOTO lbl-1000
                                        var5_5 = (awlv)var3_3;
                                        var4_6 = var5_5.f;
                                        if ((var4_6 & -2147483648) != 0) {
                                            var5_5.f = var4_6 + -2147483648;
                                            var3_3 = var5_5;
                                        } else lbl-1000:
                                        // 2 sources

                                        {
                                            var3_3 = new awlv(this, (fcxy)var3_3);
                                        }
                                        var9_7 = var3_3.d;
                                        var11_8 = fcyl.a;
                                        var4_6 = var3_3.f;
                                        if (var4_6 == 0) break block15;
                                        if (var4_6 == 1) break block16;
                                        if (var4_6 == 2) break block17;
                                        if (var4_6 != 3) {
                                            if (var4_6 != 4) {
                                                if (var4_6 != 5) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                fctl.b(var9_7);
                                                return var9_7;
                                            }
                                            fctl.b(var9_7);
                                            return var9_7;
                                        }
                                        var2_2 = (Set)var3_3.b;
                                        var1_1 = (awnb)var3_3.a;
                                        fctl.b(var9_7);
                                        break block18;
                                    }
                                    var10_9 = var3_3.c;
                                    var7_10 = (Iterator<T>)var3_3.b;
                                    var6_11 = (Collection)var3_3.a;
                                    var1_1 = var3_3;
                                    var2_2 = var6_11;
                                    var8_12 = var10_9;
                                    var5_5 = var7_10;
                                    try {
                                        fctl.b(var9_7);
                                        var8_12 = var10_9;
                                        var10_9 = var9_7;
                                        ** GOTO lbl116
                                    }
                                    catch (asrb var3_4) {
                                        break block13;
                                    }
                                }
                                fctl.b(var9_7);
                                break block19;
                            }
                            fctl.b(var9_7);
                            if (var2_2 == null) {
                                return new awnn(fcvq.a, fcvp.a);
                            }
                            var5_5 = eicg.a(this.o);
                            var1_1 = new awlu(null, this, (awpx)var1_1, (bojh)var2_2);
                            var3_3.f = 1;
                            var9_7 = var1_1 = fdin.a((fcyh)var5_5, (fdat)var1_1, (fcxy)var3_3);
                            if (var1_1 == var11_8) {
                                return var11_8;
                            }
                        }
                        var1_1 = (List)var9_7;
                        var1_1.getClass();
                        var6_11 = new ArrayList<E>();
                        var7_10 = var1_1.iterator();
lbl60:
                        // 3 sources

                        while (var7_10.hasNext()) {
                            var9_7 = (ParticipantsTable.BindData)var7_10.next();
                            var1_1 = var3_3;
                            var2_2 = var6_11;
                            var8_12 = var9_7;
                            var5_5 = var7_10;
                            {
                                var10_9 = this.b;
                                var1_1 = var3_3;
                                var2_2 = var6_11;
                                var8_12 = var9_7;
                                var5_5 = var7_10;
                                var13_14 = (asqx)this.n.b();
                                var1_1 = var3_3;
                                var2_2 = var6_11;
                                var8_12 = var9_7;
                                var5_5 = var7_10;
                                var12_13 = var9_7.T();
                                if (var12_13 == null) ** GOTO lbl125
                                var1_1 = var3_3;
                                var2_2 = var6_11;
                                var8_12 = var9_7;
                                var5_5 = var7_10;
                                var12_13 = var13_14.c((String)var12_13);
                                var1_1 = var3_3;
                                var2_2 = var6_11;
                                var8_12 = var9_7;
                                var5_5 = var7_10;
                                var12_13.getClass();
                                var1_1 = var3_3;
                                var2_2 = var6_11;
                                var8_12 = var9_7;
                                var5_5 = var7_10;
                                var3_3.a = var6_11;
                                var1_1 = var3_3;
                                var2_2 = var6_11;
                                var8_12 = var9_7;
                                var5_5 = var7_10;
                                var3_3.b = var7_10;
                                var1_1 = var3_3;
                                var2_2 = var6_11;
                                var8_12 = var9_7;
                                var5_5 = var7_10;
                                var3_3.c = var9_7;
                                var1_1 = var3_3;
                                var2_2 = var6_11;
                                var8_12 = var9_7;
                                var5_5 = var7_10;
                                var3_3.f = 2;
                                var1_1 = var3_3;
                                var2_2 = var6_11;
                                var8_12 = var9_7;
                                var5_5 = var7_10;
                                var10_9 = var10_9.c((aubq)var12_13, (fcxy)var3_3);
                                if (var10_9 == var11_8) return var11_8;
                                var8_12 = var9_7;
                            }
lbl116:
                            // 2 sources

                            var1_1 = var3_3;
                            var2_2 = var6_11;
                            var5_5 = var7_10;
                            {
                                var9_7 = (awjl)var10_9;
                                var1_1 = var3_3;
                                var2_2 = var6_11;
                                var5_5 = var7_10;
                                var8_12 = var9_7;
                                break block14;
lbl125:
                                // 1 sources

                                var1_1 = var3_3;
                                var2_2 = var6_11;
                                var8_12 = var9_7;
                                var5_5 = var7_10;
                                var1_1 = var3_3;
                                var2_2 = var6_11;
                                var8_12 = var9_7;
                                var5_5 = var7_10;
                                var10_9 = new IllegalStateException("Required value was null.");
                                var1_1 = var3_3;
                                var2_2 = var6_11;
                                var8_12 = var9_7;
                                var5_5 = var7_10;
                                throw var10_9;
                            }
                        }
                        break block20;
                    }
                    var6_11 = awmk.a.j();
                    var6_11.X(eksq.a, "BugleCME");
                    ((ekrd)((ekrd)var6_11).g(var3_4).h("com/google/android/apps/messaging/shared/core/group/CachingGroupManager", "getGroupMembersFromLegacy", 410, "CachingGroupManager.kt")).t("participant %s has no E.164 number", ((ParticipantsTable.BindData)var8_12).R());
                    var8_12 = null;
                }
                var3_3 = var1_1;
                var6_11 = var2_2;
                var7_10 = var5_5;
                if (var8_12 == null) ** GOTO lbl60
                var2_2.add(var8_12);
                var3_3 = var1_1;
                var6_11 = var2_2;
                var7_10 = var5_5;
                ** GOTO lbl60
            }
            var2_2 = (List)var6_11;
            var1_1 = new ArrayList<E>(fcva.p(var2_2, 10));
            var2_2 = var2_2.iterator();
            while (var2_2.hasNext()) {
                var1_1.add(new awnk((awjl)var2_2.next()));
            }
            var2_2 = fcva.av((Iterable)var1_1);
            if (!this.l.a()) {
                var3_3.a = null;
                var3_3.b = null;
                var3_3.c = null;
                var3_3.f = 5;
                var1_1 = this.c((Set)var2_2, (fcxy)var3_3);
                if (var1_1 == var11_8) return var11_8;
                return var1_1;
            }
            var3_3.a = var1_1 = this.j;
            var3_3.b = var2_2;
            var3_3.c = null;
            var3_3.f = 3;
            var9_7 = this.f((fcxy)var3_3);
            if (var9_7 == var11_8) return var11_8;
        }
        var5_5 = (Map)var9_7;
        var3_3.a = null;
        var3_3.b = null;
        var3_3.f = 4;
        var1_1 = var1_1.d((Set)var2_2, (Map)var5_5, (fcxy)var3_3);
        if (var1_1 != var11_8) return var1_1;
        return var11_8;
    }

    @Override
    public final Object k(awjl object, fcxy fcxy2) {
        object = ((cpec)object).b;
        object.getClass();
        return new awpx((UUID)object);
    }

    @Override
    public final /* synthetic */ Object l(ezol object, fcxy fcxy2) {
        felm felm2;
        felm felm3 = felm2 = felm.b(((ezol)object).b);
        if (felm2 == null) {
            felm3 = felm.Q;
        }
        if (felm3 == felm.c) {
            object = ((ezol)object).c;
            object.getClass();
            return this.m((String)object, fcxy2);
        }
        throw new IllegalArgumentException("Id type is not GROUP_ID");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object m(String var1_1, fcxy var2_2) {
        if (!(var2_2 instanceof awlw)) ** GOTO lbl-1000
        var4_3 = (awlw)var2_2;
        var3_4 = var4_3.c;
        if ((var3_4 & -2147483648) != 0) {
            var4_3.c = var3_4 + -2147483648;
            var2_2 = var4_3;
        } else lbl-1000:
        // 2 sources

        {
            var2_2 = new awlw(this, (fcxy)var2_2);
        }
        var4_3 = var2_2.a;
        var5_5 = fcyl.a;
        var3_4 = var2_2.c;
        if (var3_4 == 0) ** GOTO lbl18
        if (var3_4 == 1) {
            fctl.b(var4_3);
            var1_1 = var4_3;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
lbl18:
            // 1 sources

            fctl.b(var4_3);
            var4_3 = this.b;
            var6_6 = (ezok)ezol.a.createBuilder();
            var6_6.getClass();
            eymt.c((String)var1_1, var6_6);
            eymt.d(felm.c, var6_6);
            var1_1 = eymt.a(var6_6);
            var2_2.c = 1;
            var1_1 = var2_2 = var4_3.g((ezol)var1_1, (fcxy)var2_2);
            if (var2_2 == var5_5) {
                return var5_5;
            }
        }
        var1_1 = ((awjl)var1_1).b;
        var1_1.getClass();
        return new awpx((UUID)var1_1);
    }

    @Override
    public final Object n(List list, Boolean object, fcxy fcxy2) {
        if (object != null ? ((Boolean)object).booleanValue() : !((eoth)((arbn)this.p).a.b()).a("bugle.enable_retrieve_from_group_data_access")) {
            object = this.f;
            eizx eizx2 = this.i;
            return ejaa.a(fdjy.b(eicg.a(object.hE())), eizx2, new awma(null, list, this)).c(fcxy2);
        }
        return this.p(list, fcxy2);
    }

    /*
     * Could not resolve type clashes
     * Unable to fully structure code
     */
    public final Object o(List var1_1, fcxy var2_2) {
        block11: {
            block17: {
                block18: {
                    block12: {
                        block13: {
                            block14: {
                                block15: {
                                    block16: {
                                        if (!(var2_2 instanceof awlx)) ** GOTO lbl-1000
                                        var4_3 = (awlx)var2_2;
                                        var3_4 = var4_3.h;
                                        if ((var3_4 & -2147483648) != 0) {
                                            var4_3.h = var3_4 + -2147483648;
                                            var2_2 = var4_3;
                                        } else lbl-1000:
                                        // 2 sources

                                        {
                                            var2_2 = new awlx(this, (fcxy)var2_2);
                                        }
                                        var4_3 = var2_2.f;
                                        var10_5 = fcyl.a;
                                        var3_4 = var2_2.h;
                                        if (var3_4 == 0) break block12;
                                        if (var3_4 == 1) break block13;
                                        if (var3_4 == 2) break block14;
                                        if (var3_4 == 3) break block15;
                                        if (var3_4 != 4) break block16;
                                        var9_6 = var2_2.e;
                                        var8_7 = var2_2.d;
                                        var5_8 = (Iterator)var2_2.c;
                                        var7_9 = (Map)var2_2.b;
                                        var6_10 = var2_2.a;
                                        fctl.b(var4_3);
                                        var1_1 = var2_2;
                                        var2_2 = var7_9;
                                        var7_9 = var4_3;
                                        ** GOTO lbl112
                                    }
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                var1_1 = var2_2.a;
                                fctl.b(var4_3);
                                break block17;
                            }
                            var8_7 = var2_2.d;
                            var6_10 = var2_2.c;
                            var5_8 = (Iterator)var2_2.b;
                            var1_1 = var2_2.a;
                            fctl.b(var4_3);
                            var7_9 = var4_3;
                            ** GOTO lbl75
                        }
                        fctl.b(var4_3);
                        break block18;
                    }
                    fctl.b(var4_3);
                    var4_3 = this.b;
                    var5_8 = new ArrayList<E>(fcva.p((Iterable)var1_1, 10));
                    var1_1 = var1_1.iterator();
                    while (var1_1.hasNext()) {
                        var5_8.add(awjg.a((awpx)var1_1.next()));
                    }
                    var2_2.h = 1;
                    if ((var4_3 = var4_3.f((Iterable)var5_8, (fcxy)var2_2)) == var10_5) break block11;
                }
                var4_3 = (Iterable)var4_3;
                var1_1 = new LinkedHashMap<K, V>(fddu.f(fcwa.a(fcva.p((Iterable)var4_3, 10)), 16));
                var4_3 = var4_3.iterator();
                while (var4_3.hasNext()) {
                    block19: {
                        var6_10 = var4_3.next();
                        var5_8 = (awjb)var6_10;
                        if (var5_8.b != awja.c) break block19;
                        var5_8 = var5_8.a;
                        var2_2.a = var1_1;
                        var2_2.b = var4_3;
                        var2_2.c = var6_10;
                        var2_2.d = var1_1;
                        var2_2.h = 2;
                        var7_9 = this.k((awjl)var5_8, (fcxy)var2_2);
                        if (var7_9 == var10_5) break block11;
                        var5_8 = var1_1;
                        var8_7 = var1_1;
                        var1_1 = var5_8;
                        var5_8 = var4_3;
lbl75:
                        // 2 sources

                        var8_7.put((awpx)var7_9, var6_10);
                        var4_3 = var5_8;
                        continue;
                    }
                    throw new IllegalStateException("Check failed.");
                }
                var5_8 = this.g;
                var4_3 = fcva.ao(var1_1.keySet());
                var2_2.a = var1_1;
                var2_2.b = null;
                var2_2.c = null;
                var2_2.d = null;
                var2_2.h = 3;
                if ((var4_3 = var5_8.a((List)var4_3, (fcxy)var2_2)) == var10_5) break block11;
            }
            var5_8 = (Map)var4_3;
            var4_3 = new LinkedHashMap<K, V>(fcwa.a(var5_8.size()));
            var5_8 = var5_8.entrySet().iterator();
            var6_10 = var1_1;
            var1_1 = var4_3;
            var4_3 = var2_2;
            while (var5_8.hasNext()) {
                var7_9 = (Map.Entry)var5_8.next();
                var9_6 = var7_9.getKey();
                var2_2 = (awpx)var7_9.getKey();
                var8_7 = (awmr)var7_9.getValue();
                var7_9 = new awnc(((awjb)fcwa.e((Map)var6_10, (Object)var2_2)).c);
                var4_3.a = var6_10;
                var4_3.b = var1_1;
                var4_3.c = var5_8;
                var4_3.d = var1_1;
                var4_3.e = var9_6;
                var4_3.h = 4;
                if ((var7_9 = this.b((awpx)var2_2, (awnc)var7_9, (awmr)var8_7, (fcxy)var4_3)) == var10_5) break block11;
                var2_2 = var1_1;
                var8_7 = var1_1;
                var1_1 = var4_3;
lbl112:
                // 2 sources

                var8_7.put(var9_6, (awmp)var7_9);
                var4_3 = var1_1;
                var1_1 = var2_2;
            }
            var5_8 = new ArrayList<E>(var6_10.size());
            for (Object var2_2 : var6_10.entrySet()) {
                var7_9 = (awpx)var2_2.getKey();
                var8_7 = (awjb)var2_2.getValue();
                var2_2 = var4_3 = (awmp)var1_1.get(var7_9);
                if (var4_3 == null) {
                    var2_2 = new awmp((awpx)var7_9, new awnc(var8_7.c), awnn.a, awmt.a);
                }
                var5_8.add(var2_2);
            }
            return var5_8;
        }
        return var10_5;
    }

    /*
     * Unable to fully structure code
     */
    public final Object p(List var1_1, fcxy var2_2) {
        if (!(var2_2 instanceof awly)) ** GOTO lbl-1000
        var4_3 = (awly)var2_2;
        var3_4 = var4_3.c;
        if ((var3_4 & -2147483648) != 0) {
            var4_3.c = var3_4 + -2147483648;
            var2_2 = var4_3;
        } else lbl-1000:
        // 2 sources

        {
            var2_2 = new awly(this, (fcxy)var2_2);
        }
        var4_3 = var2_2.a;
        var5_5 = fcyl.a;
        var3_4 = var2_2.c;
        if (var3_4 == 0) ** GOTO lbl18
        if (var3_4 == 1) {
            fctl.b(var4_3);
            var1_1 = var4_3;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
lbl18:
            // 1 sources

            fctl.b(var4_3);
            var4_3 = this.c;
            var6_6 = fcva.av((Iterable)var1_1);
            var1_1 = new awlz((List)var1_1, this, null);
            var2_2.c = 1;
            var1_1 = var2_2 = var4_3.c(var6_6, (fdat)var1_1, (fcxy)var2_2);
            if (var2_2 == var5_5) {
                return var5_5;
            }
        }
        return fcva.ao(((Map)var1_1).values());
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final Object q(awjl var1_1, fcxy var2_2) {
        block9: {
            block8: {
                block6: {
                    block7: {
                        if (!(var2_2 instanceof awmc)) ** GOTO lbl-1000
                        var5_3 = (awmc)var2_2;
                        var3_4 = var5_3.c;
                        if ((var3_4 & -2147483648) != 0) {
                            var5_3.c = var3_4 + -2147483648;
                            var2_2 = var5_3;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var2_2 = new awmc(this, (fcxy)var2_2);
                        }
                        var5_3 = var2_2.a;
                        var6_5 = fcyl.a;
                        var3_4 = var2_2.c;
                        var4_6 = true;
                        if (var3_4 == 0) break block6;
                        if (var3_4 != 1) break block7;
                        fctl.b(var5_3);
                        var1_1 = var5_3;
                        break block8;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(var5_3);
                var5_3 = this.b;
                var2_2.c = 1;
                var1_1 = var5_3.e((awjl)var1_1, (fcxy)var2_2);
                if (var1_1 == var6_5) break block9;
            }
            if (((awjb)var1_1).b != awja.c) {
                var4_6 = false;
            }
            return var4_6;
        }
        return var6_5;
    }

    @Override
    public final Object r(axcm axcm2, fcxy fcxy2) {
        this.c.f();
        return fctx.a;
    }

    @Override
    public final Object s(List list, fcxy fcxy2) {
        return fdin.a(this.f.hE(), new awmj(list, this, null), fcxy2);
    }
}
