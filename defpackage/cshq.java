package defpackage;

import java.io.Closeable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cshq {
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final feav h;
    private final Map i;
    private final Map j;
    private static final ekrg d = ekrg.c("com/google/android/apps/messaging/shared/util/spam/hades/MoiraiApiInitializationManagerV2");
    public static final cczi a = cdag.e(cdag.b, "moirai_initialization_initial_backoff_duration_millis", 10000);
    public static final cczi b = cdag.e(cdag.b, "moirai_initialization_backoff_scaling_factor", 2);
    public static final cczi c = cdag.e(cdag.b, "moirai_initialization_retry_limit", 10);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cshq(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4) {
        fcsuVar.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.g = fcsuVar4;
        this.h = new feaz();
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:41:0x0029 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0088 A[Catch: all -> 0x0049, PHI: r2 r8
      0x0088: PHI (r2v9 java.util.Iterator) = (r2v13 java.util.Iterator), (r2v14 java.util.Iterator), (r2v15 java.util.Iterator) binds: [B:27:0x007e, B:33:0x00b8, B:14:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x0088: PHI (r8v5 feaz) = (r8v9 ??), (r8v10 ??), (r8v11 ??) binds: [B:27:0x007e, B:33:0x00b8, B:14:0x0035] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0049, blocks: (B:14:0x0035, B:28:0x0088, B:30:0x008e, B:32:0x00a9, B:35:0x00bb, B:19:0x0045, B:27:0x007e), top: B:41:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008e A[Catch: all -> 0x0049, TryCatch #0 {all -> 0x0049, blocks: (B:14:0x0035, B:28:0x0088, B:30:0x008e, B:32:0x00a9, B:35:0x00bb, B:19:0x0045, B:27:0x007e), top: B:41:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bb A[Catch: all -> 0x0049, TRY_LEAVE, TryCatch #0 {all -> 0x0049, blocks: (B:14:0x0035, B:28:0x0088, B:30:0x008e, B:32:0x00a9, B:35:0x00bb, B:19:0x0045, B:27:0x007e), top: B:41:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [feav] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v5, types: [feav] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00b8 -> B:28:0x0088). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        cshm cshmVar;
        feav feavVar;
        feaz feazVar;
        Iterator it;
        Iterator it2;
        if (fcxyVar instanceof cshm) {
            cshmVar = (cshm) fcxyVar;
            int i = cshmVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cshmVar.d = i - Integer.MIN_VALUE;
            } else {
                cshmVar = new cshm(this, fcxyVar);
            }
        }
        Object objInvoke = cshmVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cshmVar.d;
        feaz feazVar2 = 1;
        try {
            if (i2 == 0) {
                fctl.b(objInvoke);
                ekrw ekrwVarH = d.h();
                ekrwVarH.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/spam/hades/MoiraiApiInitializationManagerV2", "close", 87, "MoiraiApiInitializationManagerV2.kt")).q("MoiraiApiWrapper.close closing initialized MoiraiApis");
                feav feavVar2 = this.h;
                cshmVar.e = (feaz) feavVar2;
                cshmVar.d = 1;
                if (feavVar2.b(cshmVar) != fcylVar) {
                    feavVar = feavVar2;
                }
                return fcylVar;
            }
            if (i2 == 1) {
                feaz feazVar3 = cshmVar.e;
                fctl.b(objInvoke);
                feavVar = feazVar3;
            } else {
                if (i2 == 2) {
                    ?? r2 = cshmVar.a;
                    feaz feazVar4 = cshmVar.e;
                    fctl.b(objInvoke);
                    it = r2;
                    feazVar = feazVar4;
                    cshmVar.e = feazVar;
                    cshmVar.a = it;
                    cshmVar.d = 3;
                    it2 = it;
                    feazVar2 = feazVar;
                    if (((cshw) objInvoke).a() == fcylVar) {
                    }
                    return fcylVar;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ?? r22 = cshmVar.a;
                feaz feazVar5 = cshmVar.e;
                fctl.b(objInvoke);
                it2 = r22;
                feazVar2 = feazVar5;
                if (it2.hasNext()) {
                    fdap fdapVar = (fdap) ((Map.Entry) it2.next()).getValue();
                    cshmVar.e = feazVar2;
                    cshmVar.a = it2;
                    cshmVar.d = 2;
                    objInvoke = fdapVar.invoke(cshmVar);
                    it = it2;
                    feazVar = feazVar2;
                    if (objInvoke != fcylVar) {
                        cshmVar.e = feazVar;
                        cshmVar.a = it;
                        cshmVar.d = 3;
                        it2 = it;
                        feazVar2 = feazVar;
                        if (((cshw) objInvoke).a() == fcylVar) {
                            if (it2.hasNext()) {
                                this.i.clear();
                                this.j.clear();
                                feazVar2.d();
                                ekrw ekrwVarE = d.e();
                                ekrwVarE.X(eksq.a, "BugleSpam");
                                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/util/spam/hades/MoiraiApiInitializationManagerV2", "close", 95, "MoiraiApiInitializationManagerV2.kt")).q("MoiraiApiWrapper.close closing finished");
                                return fctx.a;
                            }
                        }
                    }
                    return fcylVar;
                }
            }
            it2 = this.i.entrySet().iterator();
            feazVar2 = feavVar;
            if (it2.hasNext()) {
            }
        } catch (Throwable th) {
            feazVar2.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(cshx cshxVar, fcxy fcxyVar) throws Throwable {
        cshn cshnVar;
        if (fcxyVar instanceof cshn) {
            cshnVar = (cshn) fcxyVar;
            int i = cshnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cshnVar.c = i - Integer.MIN_VALUE;
            } else {
                cshnVar = new cshn(this, fcxyVar);
            }
        }
        Object objA = cshnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cshnVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objA);
                ekrw ekrwVarG = d.g();
                ekrwVarG.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/shared/util/spam/hades/MoiraiApiInitializationManagerV2", "createInitializationResult", 100, "MoiraiApiInitializationManagerV2.kt")).t("Creating initialization result for %s.", cshxVar.c);
                cshv cshvVar = (cshv) this.e.b();
                cshnVar.d = cshxVar;
                cshnVar.c = 1;
                objA = cshvVar.a(cshxVar, cshnVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cshxVar = cshnVar.d;
                fctl.b(objA);
            }
            cshw cshwVar = (cshw) objA;
            Object obj = this.j.get(cshxVar);
            obj.getClass();
            ((cshl) obj).a = true;
            return cshwVar;
        } catch (Throwable th) {
            if (th instanceof dhvf) {
                cshh cshhVar = (cshh) this.g.b();
                int i3 = th.c;
                int i4 = i3 - 1;
                if (i3 == 0) {
                    throw null;
                }
                cshhVar.a(i4);
            } else {
                ((cshh) this.g.b()).a(-1);
            }
            ekrw ekrwVarJ = d.j();
            ekrwVarJ.X(eksq.a, "BugleSpam");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/util/spam/hades/MoiraiApiInitializationManagerV2", "createInitializationResult", 110, "MoiraiApiInitializationManagerV2.kt")).t("Failed to initialize MoiraiApiWrapper.", th);
            Map map = this.j;
            Object obj2 = map.get(cshxVar);
            obj2.getClass();
            map.get(cshxVar).getClass();
            ((cshl) obj2).c = ((cogw) this.f.b()).f().toEpochMilli() + Math.round(((Number) a.e()).doubleValue() * Math.pow(((Number) b.e()).intValue(), ((cshl) r10).b - 1));
            throw th;
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:16:0x0047 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:23:0x005c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:76:0x0030 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r2v6, types: [feav, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2, types: [csho, fcxy, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v23, types: [feav] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [feav] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(cshx cshxVar, fcxy fcxyVar) throws Throwable {
        ?? cshoVar;
        feav feavVar;
        Closeable closeable;
        Object objInvoke;
        feav feavVar2;
        feav feavVar3;
        feav feavVar4;
        cshx cshxVar2 = cshxVar;
        if (fcxyVar instanceof csho) {
            csho cshoVar2 = (csho) fcxyVar;
            int i = cshoVar2.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cshoVar2.e = i - Integer.MIN_VALUE;
                cshoVar = cshoVar2;
            } else {
                cshoVar = new csho(this, fcxyVar);
            }
        }
        Object obj = cshoVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = cshoVar.e;
        try {
            try {
                if (i2 == 0) {
                    fctl.b(obj);
                    ekrw ekrwVarG = d.g();
                    ekrwVarG.X(eksq.a, "BugleSpam");
                    ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/shared/util/spam/hades/MoiraiApiInitializationManagerV2", "initialize", 45, "MoiraiApiInitializationManagerV2.kt")).t("Initializing MoiraiApiWrapper for %s.", cshxVar2.c);
                    ?? r2 = this.h;
                    cshoVar.a = cshxVar2;
                    cshoVar.b = r2;
                    cshoVar.e = 1;
                    Object objB = r2.b(cshoVar);
                    feavVar = r2;
                    if (objB != fcylVar) {
                    }
                    return fcylVar;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        feav feavVar5 = (feav) cshoVar.a;
                        fctl.b(obj);
                        feavVar4 = feavVar5;
                        feavVar4.d();
                        return obj;
                    }
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    closeable = (Closeable) cshoVar.b;
                    cshoVar = (feav) cshoVar.a;
                    try {
                        fctl.b(obj);
                        feavVar2 = cshoVar;
                        fczl.a(closeable, null);
                        feavVar4 = feavVar2;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            ekrw ekrwVarJ = d.j();
                            ekrwVarJ.X(eksq.a, "BugleSpam");
                            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/util/spam/hades/MoiraiApiInitializationManagerV2", "initialize", 78, "MoiraiApiInitializationManagerV2.kt")).t("MoiraiApiWrapper initialization failed. Returning null instance", th);
                            fczl.a(closeable, null);
                            feavVar3 = cshoVar;
                            obj = null;
                            feavVar4 = feavVar3;
                            feavVar4.d();
                            return obj;
                        } finally {
                        }
                    }
                    feavVar4.d();
                    return obj;
                }
                feav feavVar6 = (feav) cshoVar.b;
                cshx cshxVar3 = (cshx) cshoVar.a;
                fctl.b(obj);
                feavVar = feavVar6;
                cshxVar2 = cshxVar3;
                Map map = this.j;
                if (!map.containsKey(cshxVar2)) {
                    ekrw ekrwVarH = d.h();
                    ekrwVarH.X(eksq.a, "BugleSpam");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/spam/hades/MoiraiApiInitializationManagerV2", "initialize", 48, "MoiraiApiInitializationManagerV2.kt")).t("Creating a new MoiraiApiWrapper for %s", cshxVar2.c);
                    map.put(cshxVar2, new cshl(null));
                    this.i.put(cshxVar2, new elge(new cshp(this, cshxVar2, null)));
                }
                Object obj2 = map.get(cshxVar2);
                obj2.getClass();
                cshl cshlVar = (cshl) obj2;
                if (!cshlVar.a) {
                    if (cshlVar.b >= ((Number) c.e()).intValue()) {
                        ekrw ekrwVarJ2 = d.j();
                        ekrwVarJ2.X(eksq.a, "BugleSpam");
                        ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/util/spam/hades/MoiraiApiInitializationManagerV2", "initialize", 63, "MoiraiApiInitializationManagerV2.kt")).q("Retry limit to initialize MoiraiApiWrapper reached.");
                    } else if (((cogw) this.f.b()).f().toEpochMilli() < cshlVar.c) {
                        ekrw ekrwVarJ3 = d.j();
                        ekrwVarJ3.X(eksq.a, "BugleSpam");
                        ((ekrd) ekrwVarJ3.h("com/google/android/apps/messaging/shared/util/spam/hades/MoiraiApiInitializationManagerV2", "initialize", 69, "MoiraiApiInitializationManagerV2.kt")).q("The allowed time for initializing MoiraiApiWrapper wasn't reached.");
                    } else {
                        Object obj3 = map.get(cshxVar2);
                        obj3.getClass();
                        ((cshl) obj3).b++;
                        eieu eieuVarA = eiiy.a("moiraiApiInitializationManager#getInitializationResultFuture");
                        try {
                            Object obj4 = this.i.get(cshxVar2);
                            obj4.getClass();
                            cshoVar.a = feavVar;
                            cshoVar.b = eieuVarA;
                            cshoVar.e = 3;
                            objInvoke = ((fdap) obj4).invoke(cshoVar);
                        } catch (Throwable th2) {
                            th = th2;
                            cshoVar = feavVar;
                            closeable = eieuVarA;
                            ekrw ekrwVarJ4 = d.j();
                            ekrwVarJ4.X(eksq.a, "BugleSpam");
                            ((ekrd) ekrwVarJ4.h("com/google/android/apps/messaging/shared/util/spam/hades/MoiraiApiInitializationManagerV2", "initialize", 78, "MoiraiApiInitializationManagerV2.kt")).t("MoiraiApiWrapper initialization failed. Returning null instance", th);
                            fczl.a(closeable, null);
                            feavVar3 = cshoVar;
                            obj = null;
                            feavVar4 = feavVar3;
                            feavVar4.d();
                            return obj;
                        }
                        if (objInvoke != fcylVar) {
                            feavVar2 = feavVar;
                            closeable = eieuVarA;
                            obj = objInvoke;
                            fczl.a(closeable, null);
                            feavVar4 = feavVar2;
                            feavVar4.d();
                            return obj;
                        }
                    }
                    feavVar3 = feavVar;
                    obj = null;
                    feavVar4 = feavVar3;
                    feavVar4.d();
                    return obj;
                }
                ekrw ekrwVarH2 = d.h();
                ekrwVarH2.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/util/spam/hades/MoiraiApiInitializationManagerV2", "initialize", 57, "MoiraiApiInitializationManagerV2.kt")).t("MoiraiApiWrapper for %s already initialized.", cshxVar2.c);
                Object obj5 = this.i.get(cshxVar2);
                obj5.getClass();
                cshoVar.a = feavVar;
                cshoVar.b = null;
                cshoVar.e = 2;
                Object objInvoke2 = ((fdap) obj5).invoke(cshoVar);
                if (objInvoke2 != fcylVar) {
                    feavVar4 = feavVar;
                    obj = objInvoke2;
                    feavVar4.d();
                    return obj;
                }
                return fcylVar;
            } catch (Throwable th3) {
                th = th3;
                cshoVar = feavVar;
                cshoVar.d();
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            cshoVar.d();
            throw th;
        }
    }
}
