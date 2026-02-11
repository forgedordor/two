package defpackage;

import com.android.vcard.VCardConfig;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzmo {
    public static final cqce a = cqce.g("BugleCms", "DeadLetterQueuePersister");
    public final fcyh b;
    public final fcsu c;
    private final aukz d;
    private final cden e;
    private final apqc f;
    private final byeq g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzmo(byeq byeqVar, aukz aukzVar, cden cdenVar, apqc apqcVar, fcyh fcyhVar, fcsu fcsuVar) {
        byeqVar.getClass();
        aukzVar.getClass();
        cdenVar.getClass();
        apqcVar.getClass();
        fcyhVar.getClass();
        fcsuVar.getClass();
        this.g = byeqVar;
        this.d = aukzVar;
        this.e = cdenVar;
        this.f = apqcVar;
        this.b = fcyhVar;
        this.c = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final Object b(evsf evsfVar, bzmx[] bzmxVarArr, fdat fdatVar) throws Throwable {
        Object objA;
        try {
            for (bzmx bzmxVar : bzmxVarArr) {
                fdatVar.a(bzmxVar, evsfVar);
            }
            objA = evsfVar.build();
        } catch (Throwable th) {
            objA = fctl.a(th);
        }
        Throwable thC = fctk.c(objA);
        if (thC != null) {
            if (!(thC instanceof bzmw)) {
                throw thC;
            }
            objA = null;
        }
        fctl.b(objA);
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
    
        if (r10 != r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
    
        if (defpackage.fdxs.c(r10, r0) != r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008f, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(bzmx[] bzmxVarArr, fcxy fcxyVar) throws Throwable {
        bzml bzmlVar;
        Boolean bool;
        emcx emcxVar;
        emca emcaVar;
        if (fcxyVar instanceof bzml) {
            bzmlVar = (bzml) fcxyVar;
            int i = bzmlVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzmlVar.c = i - Integer.MIN_VALUE;
            } else {
                bzmlVar = new bzml(this, fcxyVar);
            }
        }
        Object objC = bzmlVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzmlVar.c;
        try {
            try {
            } catch (Exception e) {
                if (this.f.a()) {
                    cpri.b("Uncaught exception", e);
                } else {
                    eiju eijuVarB = this.e.b(e);
                    bzmlVar.d = bzmxVarArr;
                    bzmlVar.c = 2;
                }
            }
        } catch (Exception unused) {
        }
        if (i2 == 0) {
            fctl.b(objC);
            String[] strArr = bmqy.a;
            final bmoz bmozVar = new bmoz();
            for (bzmx bzmxVar : bzmxVarArr) {
                bzmxVar.c(bmozVar);
            }
            eiju eijuVarA = this.g.a("DeadLetterQueuePersister#persistFailureInternal", new ejxr() { // from class: bzmg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Type inference failed for: r3v4, types: [cmfo, java.lang.Object] */
                @Override // defpackage.ejxr
                public final Object get() {
                    byiv byivVar;
                    bmoy bmoyVar = bmozVar;
                    boolean z = true;
                    if (bzmi.a(bmoyVar).U()) {
                        cqbd cqbdVarC = bzmo.a.c();
                        cqbdVarC.I("DLQ row already exists for work item");
                        bzmi.c(cqbdVarC, bmoyVar);
                        cqbdVarC.r();
                        if (((Boolean) ((cczi) cpyl.y.get()).e()).booleanValue() && bmoyVar.e == emcn.NO_SQS_STORAGE_QUOTA_FOR_MEDIA && (byivVar = bmoyVar.h) != null) {
                            int i3 = byivVar.h;
                            bmou bmouVar = (bmou) bzmi.a(bmoyVar).l();
                            bmouVar.aA(7, "cms_backup_parameters");
                            byiv byivVar2 = bmouVar.h;
                            if (byivVar2 != null) {
                                byiu byiuVar = (byiu) byivVar2.toBuilder();
                                byiuVar.getClass();
                                byiuVar.copyOnWrite();
                                byiv byivVar3 = (byiv) byiuVar.instance;
                                byivVar3.b |= 32;
                                byivVar3.h = i3;
                                byiv byivVarA = byin.a(byiuVar);
                                String[] strArr2 = bmqy.a;
                                bmqt bmqtVar = new bmqt();
                                int iIntValue = bmqy.c().intValue();
                                int iIntValue2 = bmqy.c().intValue();
                                if (iIntValue2 < 57090) {
                                    dqru.x("cms_backup_parameters", iIntValue2);
                                }
                                if (iIntValue >= 57090) {
                                    bmqtVar.a.put("cms_backup_parameters", byivVarA.toByteArray());
                                }
                                bmouVar.aA(0, "_id");
                                String str = bmouVar.a;
                                bmqx bmqxVar = new bmqx();
                                bmqxVar.ap(new dqpj("cms_dead_letter_queue._id", 1, String.valueOf(str)));
                                bmqtVar.aj(new bmqu(bmqxVar), "cms_dead_letter_queue-buildAndUpdateForId");
                            }
                        }
                        z = false;
                    } else {
                        cqbd cqbdVarC2 = bzmo.a.c();
                        cqbdVarC2.I("Adding DLQ row for work item");
                        bzmi.c(cqbdVarC2, bmoyVar);
                        cqbdVarC2.r();
                        if (((Boolean) ((cczi) cpyl.y.get()).e()).booleanValue() && bmoyVar.e == emcn.NO_SQS_STORAGE_QUOTA_FOR_MEDIA) {
                            aurx aurxVar = (aurx) this.c.b();
                            ecem.b();
                            aurxVar.e.get().m(new ejvr() { // from class: aunk
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj) {
                                    cqce cqceVar = aurx.a;
                                    aumg builder = ((aumq) obj).toBuilder();
                                    aump aumpVar = ((aumq) builder.instance).z;
                                    if (aumpVar == null) {
                                        aumpVar = aump.a;
                                    }
                                    long j = aumpVar.c;
                                    aumo aumoVar = (aumo) aump.a.createBuilder();
                                    aumoVar.copyOnWrite();
                                    aump aumpVar2 = (aump) aumoVar.instance;
                                    aumpVar2.b |= 1;
                                    aumpVar2.c = j + 1;
                                    aump aumpVar3 = (aump) aumoVar.build();
                                    builder.copyOnWrite();
                                    aumq aumqVar = (aumq) builder.instance;
                                    aumpVar3.getClass();
                                    aumqVar.z = aumpVar3;
                                    aumqVar.b |= VCardConfig.FLAG_CONVERT_PHONETIC_NAME_STRINGS;
                                    return builder.build();
                                }
                            });
                            aurxVar.L();
                        }
                        final bmou bmouVarB = bmoyVar.b(new Supplier() { // from class: bmow
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                return new bmov();
                            }
                        });
                        final dqsy dqsyVarB = bmqy.b();
                        dqru.b(bmqy.b(), "cms_dead_letter_queue", bmouVarB, new Function() { // from class: bmot
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return Long.valueOf(dqsyVarB.P("cms_dead_letter_queue", (dqst) obj));
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }, new Consumer() { // from class: bmos
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj) {
                                bmouVarB.k((Long) obj);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                    }
                    return Boolean.valueOf(z);
                }
            });
            eijuVarA.getClass();
            bzmlVar.d = bzmxVarArr;
            bzmlVar.c = 1;
            objC = fdxs.c(eijuVarA, bzmlVar);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bzmxVarArr = bzmlVar.d;
                fctl.b(objC);
                bool = false;
                int i3 = true == bool.booleanValue() ? 8 : 7;
                emcw emcwVar = (emcw) emcx.a.createBuilder();
                emcwVar.copyOnWrite();
                emcx emcxVar2 = (emcx) emcwVar.instance;
                int i4 = i3 - 1;
                emcxVar2.d = i4;
                emcxVar2.b |= 2;
                aukz aukzVar = this.d;
                emcwVar.a(aukzVar.b());
                emcxVar = (emcx) b(emcwVar, bzmxVarArr, bzmm.a);
                if (emcxVar != null) {
                    aukzVar.m(emcxVar);
                }
                embz embzVar = (embz) emca.a.createBuilder();
                embzVar.copyOnWrite();
                emca emcaVar2 = (emca) embzVar.instance;
                emcaVar2.d = i4;
                emcaVar2.b |= 2;
                emcaVar = (emca) b(embzVar, bzmxVarArr, bzmn.a);
                if (emcaVar != null) {
                    aukzVar.f(emcaVar);
                }
                bool.getClass();
                return bool;
            }
            bzmxVarArr = bzmlVar.d;
            fctl.b(objC);
        }
        bool = (Boolean) objC;
        if (true == bool.booleanValue()) {
        }
        emcw emcwVar2 = (emcw) emcx.a.createBuilder();
        emcwVar2.copyOnWrite();
        emcx emcxVar22 = (emcx) emcwVar2.instance;
        int i42 = i3 - 1;
        emcxVar22.d = i42;
        emcxVar22.b |= 2;
        aukz aukzVar2 = this.d;
        emcwVar2.a(aukzVar2.b());
        emcxVar = (emcx) b(emcwVar2, bzmxVarArr, bzmm.a);
        if (emcxVar != null) {
        }
        embz embzVar2 = (embz) emca.a.createBuilder();
        embzVar2.copyOnWrite();
        emca emcaVar22 = (emca) embzVar2.instance;
        emcaVar22.d = i42;
        emcaVar22.b |= 2;
        emcaVar = (emca) b(embzVar2, bzmxVarArr, bzmn.a);
        if (emcaVar != null) {
        }
        bool.getClass();
        return bool;
    }
}
