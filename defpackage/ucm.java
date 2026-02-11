package defpackage;

import j$.util.function.Function$CC;
import java.util.Set;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ucm {
    private final Set a;
    private final fcsu b;
    private final fcsu c;
    private final eksp d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ucm(Set set, fcsu fcsuVar, fcsu fcsuVar2) {
        set.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.a = set;
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = eksp.c("BugleCms");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:44:0x0021 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
    
        if (r12 != r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0109, code lost:
    
        if (defpackage.fdxs.c(r12, r0) != r1) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d6 A[Catch: all -> 0x011e, TryCatch #0 {all -> 0x011e, blocks: (B:14:0x002f, B:38:0x010b, B:28:0x00ac, B:30:0x00b0, B:31:0x00c0, B:33:0x00ce, B:35:0x00d6, B:36:0x00e8, B:19:0x0042), top: B:44:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e8 A[Catch: all -> 0x011e, TryCatch #0 {all -> 0x011e, blocks: (B:14:0x002f, B:38:0x010b, B:28:0x00ac, B:30:0x00b0, B:31:0x00c0, B:33:0x00ce, B:35:0x00d6, B:36:0x00e8, B:19:0x0042), top: B:44:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [uck] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v6, types: [uck] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00d6 -> B:25:0x008a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0109 -> B:38:0x010b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        ucl uclVar;
        Object obj;
        uck uckVar;
        ?? it;
        Object obj2;
        if (fcxyVar instanceof ucl) {
            uclVar = (ucl) fcxyVar;
            int i = uclVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                uclVar.f = i - Integer.MIN_VALUE;
            } else {
                uclVar = new ucl(this, fcxyVar);
            }
        }
        Object objC = uclVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = uclVar.f;
        ?? r5 = 1;
        try {
        } catch (Throwable unused) {
            ((eksl) this.d.j()).t("CmsDailySynclet task failed for %s!", r5.d());
            it = obj2;
        }
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarA = ((aurx) this.b.b()).A(new Function() { // from class: aunt
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj3) {
                    aumg aumgVar = (aumg) obj3;
                    cqce cqceVar = aurx.a;
                    int i3 = ((aumq) aumgVar.instance).E + 1;
                    aumgVar.copyOnWrite();
                    aumq aumqVar = (aumq) aumgVar.instance;
                    aumqVar.c |= 1;
                    aumqVar.E = i3;
                    return aumgVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }, new Function() { // from class: aunv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj3) {
                    return Integer.valueOf(((aumq) obj3).E);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            uclVar.f = 1;
            objC = fdxs.c(eijuVarA, uclVar);
        } else if (i2 == 1) {
            fctl.b(objC);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = uclVar.a;
                Object obj3 = uclVar.c;
                Object obj4 = uclVar.b;
                fctl.b(objC);
                r5 = obj3;
                obj2 = obj4;
                ((eksl) this.d.h()).t("CmsDailySynclet task completed for %s.", r5.d());
                it = obj2;
                while (it.hasNext()) {
                    uck uckVar2 = (uck) it.next();
                    int iA = uckVar2.a();
                    eksp ekspVar = this.d;
                    ((eksl) ekspVar.h()).B("CmsDailySynclet task starting for %s that runs every %s synclet runs.", uckVar2.d(), iA);
                    if (i2 % iA == 0) {
                        uclVar.b = it;
                        uclVar.c = uckVar2;
                        uclVar.a = i2;
                        uclVar.f = 2;
                        objC = uckVar2.c(uclVar);
                        uckVar = uckVar2;
                        obj = it;
                        if (objC != fcylVar) {
                            if (((Boolean) objC).booleanValue()) {
                                ((eksl) this.d.h()).t("CmsDailySynclet task should not run for %s.", uckVar.d());
                                it = obj;
                                while (it.hasNext()) {
                                }
                            } else {
                                ((ains) this.c.b()).e("Bugle.Cms.Synclet.Task.Count", uckVar.e());
                                eiju eijuVarB = uckVar.b();
                                uclVar.b = obj;
                                uclVar.c = uckVar;
                                uclVar.a = i2;
                                uclVar.f = 3;
                                r5 = uckVar;
                                obj2 = obj;
                            }
                        }
                        return fcylVar;
                    }
                    ((eksl) ekspVar.h()).t("CmsDailySynclet task skipped for %s.", uckVar2.d());
                }
                return fctx.a;
            }
            i2 = uclVar.a;
            ?? r52 = uclVar.c;
            Object obj5 = uclVar.b;
            fctl.b(objC);
            uckVar = r52;
            obj = obj5;
            if (((Boolean) objC).booleanValue()) {
            }
        }
        objC.getClass();
        int iIntValue = ((Number) objC).intValue();
        ((eksl) this.d.h()).r("CmsDailySynclet run count: %d", iIntValue);
        it = this.a.iterator();
        i2 = iIntValue;
        while (it.hasNext()) {
        }
        return fctx.a;
    }
}
