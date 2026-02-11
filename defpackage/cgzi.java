package defpackage;

import j$.time.Duration;
import j$.time.Instant;
import j$.util.DesugarCollections;
import j$.util.Map;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cgzi implements cgxw {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/pipeline/PwqBackedPipelineManager");
    public final cgyb b;
    public final cgzo c;
    public final chaw d;
    public final cgxu e;
    public final chbf f;
    public final fcyh g;
    public final fdjx h;
    public final fdjx i;
    private final Map j;
    private final cogw k;
    private final chab l;
    private final arrm m;
    private final aryk n;
    private final cgxi o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cgzi(Map map, cgyb cgybVar, cgzo cgzoVar, chaw chawVar, cgxi cgxiVar, cgxu cgxuVar, chbf chbfVar, cogw cogwVar, chab chabVar, arrm arrmVar, fcyh fcyhVar, fdjx fdjxVar, fdjx fdjxVar2, aryk arykVar) {
        cogwVar.getClass();
        fcyhVar.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        arykVar.getClass();
        this.j = map;
        this.b = cgybVar;
        this.c = cgzoVar;
        this.d = chawVar;
        this.o = cgxiVar;
        this.e = cgxuVar;
        this.f = chbfVar;
        this.k = cogwVar;
        this.l = chabVar;
        this.m = arrmVar;
        this.g = fcyhVar;
        this.h = fdjxVar;
        this.i = fdjxVar2;
        this.n = arykVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final cgyh r(cgxv cgxvVar, cgxy cgxyVar) {
        cgyh cgyhVarG = cgxvVar.g();
        if (cgyhVarG != null) {
            return cgyhVarG;
        }
        throw new IllegalStateException("Pipeline " + cgxyVar.name() + " does not have a serializer.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ Object s(cgzi cgziVar, fcxy fcxyVar) {
        long j = fdhi.a;
        return cgziVar.t(fdhk.f(0, fdhl.d), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object t(long j, fcxy fcxyVar) {
        Object objA = eicj.a(this.g, new cgzc(this, j, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean u(cgxy cgxyVar) {
        return this.n.a() && cgxyVar == cgxy.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxw
    public final Object a(cgxy cgxyVar, Object obj, fcxy fcxyVar) {
        cgxv cgxvVar = (cgxv) this.j.get(cgxyVar);
        if (cgxvVar != null) {
            return p(cgzw.b(), cgxyVar, new cgyl(this, cgxyVar, cgxvVar, obj, null), fcxyVar);
        }
        this.e.c(cgxyVar, 3);
        Objects.toString(cgxyVar);
        throw new IllegalStateException("No pipeline found for type ".concat(String.valueOf(cgxyVar)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if (defpackage.fdii.c((java.util.Collection) r6, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cgxw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        cgym cgymVar;
        if (fcxyVar instanceof cgym) {
            cgymVar = (cgym) fcxyVar;
            int i = cgymVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgymVar.c = i - Integer.MIN_VALUE;
            } else {
                cgymVar = new cgym(this, fcxyVar);
            }
        }
        Object objI = cgymVar.a;
        Object obj = fcyl.a;
        int i2 = cgymVar.c;
        if (i2 == 0) {
            fctl.b(objI);
            cgymVar.c = 1;
            objI = i(cgymVar);
            if (objI != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objI);
            return fctx.a;
        }
        fctl.b(objI);
        cgymVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cgxw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(cgxy cgxyVar, Object obj, fcxy fcxyVar) throws Throwable {
        cgyq cgyqVar;
        cgxv cgxvVarF;
        Object objC;
        ClassCastException e;
        if (fcxyVar instanceof cgyq) {
            cgyqVar = (cgyq) fcxyVar;
            int i = cgyqVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgyqVar.e = i - Integer.MIN_VALUE;
            } else {
                cgyqVar = new cgyq(this, fcxyVar);
            }
        }
        Object obj2 = cgyqVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = cgyqVar.e;
        if (i2 == 0) {
            fctl.b(obj2);
            cgxvVarF = f(cgxyVar);
            if (cgxvVarF == null) {
                throw new IllegalStateException("Required value was null.");
            }
            try {
                cgxk cgxkVarA = cgxvVarF.a();
                cgxu cgxuVar = this.e;
                cgxyVar.getClass();
                cgxuVar.a.e(cgxu.b(cgxyVar), 2);
                cgyqVar.f = cgxyVar;
                cgyqVar.a = obj;
                cgyqVar.b = cgxvVarF;
                cgyqVar.e = 1;
                objC = cgxkVarA.c(obj, cgyqVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } catch (ClassCastException e2) {
                e = e2;
                this.e.c(cgxyVar, 1);
                Class<?> cls = obj.getClass();
                int i3 = fdcj.a;
                throw new IllegalStateException("Type mismatch. Provided subject is " + new fdbi(cls) + " but the pipeline requires a " + cgxvVarF.f(), e);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = cgyqVar.b;
            obj = cgyqVar.a;
            cgxy cgxyVar2 = cgyqVar.f;
            try {
                fctl.b(obj2);
                cgxvVarF = obj3;
                cgxyVar = cgxyVar2;
                objC = obj2;
            } catch (ClassCastException e3) {
                cgxvVarF = obj3;
                cgxyVar = cgxyVar2;
                e = e3;
                this.e.c(cgxyVar, 1);
                Class<?> cls2 = obj.getClass();
                int i32 = fdcj.a;
                throw new IllegalStateException("Type mismatch. Provided subject is " + new fdbi(cls2) + " but the pipeline requires a " + cgxvVarF.f(), e);
            }
        }
        cgxu cgxuVar2 = this.e;
        cgxyVar.getClass();
        cgxuVar2.a.e(cgxu.b(cgxyVar), 3);
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cgxw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(cgzx cgzxVar, fcxy fcxyVar) throws Throwable {
        cgyr cgyrVar;
        cgyg cgygVar;
        if (fcxyVar instanceof cgyr) {
            cgyrVar = (cgyr) fcxyVar;
            int i = cgyrVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgyrVar.d = i - Integer.MIN_VALUE;
            } else {
                cgyrVar = new cgyr(this, fcxyVar);
            }
        }
        Object objA = cgyrVar.b;
        Object obj = fcyl.a;
        int i2 = cgyrVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BuglePipeline");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrz ekrzVar = cgxx.a;
            ekrdVar.X(cgxx.a, cgzxVar);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/pipeline/PwqBackedPipelineManager", "executeSavedWork", 112, "PwqBackedPipelineManager.kt")).q("Starting execution for saved pipeline work");
            chaw chawVar = this.d;
            cgyrVar.a = cgzxVar;
            cgyrVar.d = 1;
            objA = eicj.a(chawVar.a, new chap(cgzxVar, null), cgyrVar);
            if (objA != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cgyg cgygVar2 = (cgyg) cgyrVar.a;
                fctl.b(objA);
                return cgygVar2;
            }
            cgzxVar = (cgzx) cgyrVar.a;
            fctl.b(objA);
            cgygVar = (cgyg) objA;
            if (cgygVar.c != 2) {
                chaw chawVar2 = this.d;
                cgyrVar.a = cgygVar;
                cgyrVar.d = 3;
                if (chawVar2.a(cgzxVar, cgyrVar) == obj) {
                    return obj;
                }
            }
            return cgygVar;
        }
        cgzxVar = (cgzx) cgyrVar.a;
        fctl.b(objA);
        chbe chbeVar = (chbe) objA;
        if (chbeVar == null) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BuglePipeline");
            ekrd ekrdVar2 = (ekrd) ekrwVarJ;
            ekrz ekrzVar2 = cgxx.a;
            ekrdVar2.X(cgxx.a, cgzxVar);
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/pipeline/PwqBackedPipelineManager", "executeSavedWork", 118, "PwqBackedPipelineManager.kt")).q("No data for this work id in the pipeline work table.");
            this.e.c(null, 2);
            return new cgyg(3, null, 6);
        }
        fdap cgysVar = new cgys(this, chbeVar, null);
        cgyrVar.a = cgzxVar;
        cgyrVar.d = 2;
        objA = p(cgzxVar, chbeVar.b, cgysVar, cgyrVar);
        if (objA != obj) {
            cgygVar = (cgyg) objA;
            if (cgygVar.c != 2) {
            }
            return cgygVar;
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v18, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0107 A[PHI: r0 r3
      0x0107: PHI (r0v16 cgzx) = (r0v15 cgzx), (r0v20 cgzx) binds: [B:48:0x0105, B:21:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x0107: PHI (r3v9 cgxy) = (r3v8 cgxy), (r3v15 cgxy) binds: [B:48:0x0105, B:21:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0119 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // defpackage.cgxw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(cgxy cgxyVar, Object obj, fcxy fcxyVar) throws Throwable {
        cgyy cgyyVar;
        cgyh cgyhVarG;
        cgzx cgzxVar;
        cgxy cgxyVar2;
        fdlr fdlrVar;
        if (fcxyVar instanceof cgyy) {
            cgyyVar = (cgyy) fcxyVar;
            int i = cgyyVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgyyVar.e = i - Integer.MIN_VALUE;
            } else {
                cgyyVar = new cgyy(this, fcxyVar);
            }
        }
        cgyy cgyyVar2 = cgyyVar;
        Object objD = cgyyVar2.c;
        Object obj2 = fcyl.a;
        int i2 = cgyyVar2.e;
        if (i2 == 0) {
            fctl.b(objD);
            cgxv cgxvVarF = f(cgxyVar);
            if (cgxvVarF == null) {
                throw new IllegalStateException("Required value was null.");
            }
            fcsu fcsuVar = ((arrj) this.m).a;
            cgzk cgzkVarB = cgxvVarF.b();
            String strValueOf = ((eoth) fcsuVar.b()).a("bugle.hash_pipeline_sequencing_key") ? String.valueOf(cgzkVarB.a(cgxyVar, obj).hashCode()) : cgzkVarB.a(cgxyVar, obj);
            if (u(cgxyVar)) {
                cgyhVarG = r(cgxvVarF, cgxyVar);
            } else {
                if (cgxvVarF.g() == null) {
                    this.e.c(cgxyVar, 5);
                    throw new IllegalStateException("Pipeline " + cgxyVar.name() + " does not have a serializer.");
                }
                cgyhVarG = cgxvVarF.g();
                if (true != (cgyhVarG instanceof cgyh)) {
                    cgyhVarG = null;
                }
                if (cgyhVarG == null) {
                    this.e.c(cgxyVar, 6);
                    throw new IllegalStateException("Invalid serializer for subject ".concat(String.valueOf(obj.getClass().getSimpleName())));
                }
            }
            byte[] bArrA = cgyhVarG.a(obj);
            cgzx cgzxVarB = cgzw.b();
            if (u(cgxyVar)) {
                chbf chbfVar = this.f;
                byte[] bArrA2 = cgyhVarG.a(obj);
                cgyyVar2.a = cgxyVar;
                cgyyVar2.f = cgzxVarB;
                cgyyVar2.e = 1;
                objD = chbfVar.d(cgzxVarB, cgxyVar, bArrA2, strValueOf, cgyyVar2);
                if (objD != obj2) {
                    cgzxVar = cgzxVarB;
                    cgxyVar2 = cgxyVar;
                }
            } else {
                fdap cgzbVar = new cgzb(this, cgzxVarB, cgxyVar, bArrA, strValueOf, null);
                cgyyVar2.a = cgzxVarB;
                cgyyVar2.e = 5;
                if (p(cgzxVarB, cgxyVar, cgzbVar, cgyyVar2) != obj2) {
                    return cgzxVarB;
                }
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4 && i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj3 = cgyyVar2.a;
                    cgzx cgzxVar2 = (cgzx) obj3;
                    fctl.b(objD);
                    return cgzxVar2;
                }
                cgzxVar = cgyyVar2.f;
                cgxyVar2 = (cgxy) cgyyVar2.a;
                fctl.b(objD);
                fdap cgyzVar = new cgyz(this, cgxyVar2, null);
                cgyyVar2.a = cgzxVar;
                cgyyVar2.f = null;
                cgyyVar2.e = 4;
                return p(cgzxVar, cgxyVar2, cgyzVar, cgyyVar2) != obj2 ? obj2 : cgzxVar;
            }
            Object obj4 = cgyyVar2.b;
            cgzx cgzxVar3 = cgyyVar2.f;
            cgxy cgxyVar3 = (cgxy) cgyyVar2.a;
            fctl.b(objD);
            fdlrVar = obj4;
            cgzxVar = cgzxVar3;
            cgxyVar2 = cgxyVar3;
            cgyyVar2.a = cgxyVar2;
            cgyyVar2.f = cgzxVar;
            cgyyVar2.b = null;
            cgyyVar2.e = 3;
            if (fdlrVar.o(cgyyVar2) != obj2) {
                fdap cgyzVar2 = new cgyz(this, cgxyVar2, null);
                cgyyVar2.a = cgzxVar;
                cgyyVar2.f = null;
                cgyyVar2.e = 4;
                if (p(cgzxVar, cgxyVar2, cgyzVar2, cgyyVar2) != obj2) {
                }
            }
        }
        cgzxVar = cgyyVar2.f;
        cgxyVar2 = (cgxy) cgyyVar2.a;
        fctl.b(objD);
        fdlrVar = (fdlr) objD;
        cgyyVar2.a = cgxyVar2;
        cgyyVar2.f = cgzxVar;
        cgyyVar2.b = fdlrVar;
        cgyyVar2.e = 2;
        if (l(cgyyVar2) != obj2) {
            cgyyVar2.a = cgxyVar2;
            cgyyVar2.f = cgzxVar;
            cgyyVar2.b = null;
            cgyyVar2.e = 3;
            if (fdlrVar.o(cgyyVar2) != obj2) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cgxv f(cgxy cgxyVar) {
        cgxv cgxvVar = (cgxv) this.j.get(cgxyVar);
        if (cgxvVar == null) {
            this.e.c(cgxyVar, 3);
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BuglePipeline");
            ekrd ekrdVar = (ekrd) ekrwVarJ;
            ekrz ekrzVar = cgxx.a;
            ekrdVar.X(cgxx.b, cgxyVar);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/pipeline/PwqBackedPipelineManager", "getEntry", 479, "PwqBackedPipelineManager.kt")).q("No pipeline entry found");
        }
        return cgxvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cgyg g(cgyg cgygVar, int i, cgxy cgxyVar) {
        if (cgygVar.c != 2) {
            return cgygVar;
        }
        cgxi cgxiVar = this.o;
        Integer num = (Integer) Map.EL.getOrDefault(DesugarCollections.unmodifiableMap(((cgxr) cgxiVar.a.b()).b), cgxyVar.name(), Integer.valueOf(cgxiVar.a()));
        num.getClass();
        if (i < Math.min(num.intValue(), cgxiVar.a())) {
            return cgygVar;
        }
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BuglePipeline");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/PwqBackedPipelineManager", "enforceRetryLimit", 456, "PwqBackedPipelineManager.kt")).q("Retries exhausted.");
        cgxu cgxuVar = this.e;
        cgxuVar.a.e(cgxu.b(cgxyVar), 9);
        Throwable th = cgygVar.a;
        chhl chhlVar = cgygVar.b;
        return new cgyg(3, th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(fcxy fcxyVar) throws Throwable {
        cgyj cgyjVar;
        Instant instant;
        long j;
        if (fcxyVar instanceof cgyj) {
            cgyjVar = (cgyj) fcxyVar;
            int i = cgyjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgyjVar.c = i - Integer.MIN_VALUE;
            } else {
                cgyjVar = new cgyj(this, fcxyVar);
            }
        }
        Object objC = cgyjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cgyjVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            chbf chbfVar = this.f;
            cgyjVar.c = 1;
            objC = chbfVar.c(cgyjVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        Iterator it = ((Iterable) objC).iterator();
        if (it.hasNext()) {
            Instant instant2 = ((chbd) it.next()).f;
            while (it.hasNext()) {
                Instant instant3 = ((chbd) it.next()).f;
                if (instant2.compareTo(instant3) > 0) {
                    instant2 = instant3;
                }
            }
            instant = instant2;
        } else {
            instant = null;
        }
        if (instant != null) {
            Instant instantF = this.k.f();
            instantF.getClass();
            Duration durationA = eooc.a(instant, instantF);
            j = fdhi.j(fdhk.g(durationA.getSeconds(), fdhl.d), fdhk.f(durationA.getNano(), fdhl.a));
        } else {
            long j2 = fdhi.a;
            j = 0;
        }
        return fcxl.c(new fdhi(j), new fdhi(0L));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
    
        if (r10 != r1) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0087 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [cgzi] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007f -> B:24:0x0080). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(fcxy fcxyVar) throws Throwable {
        cgyn cgynVar;
        Iterator it;
        ArrayList arrayList;
        if (fcxyVar instanceof cgyn) {
            cgynVar = (cgyn) fcxyVar;
            int i = cgynVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgynVar.f = i - Integer.MIN_VALUE;
            } else {
                cgynVar = new cgyn(this, fcxyVar);
            }
        }
        Object objB = cgynVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = cgynVar.f;
        if (i2 == 0) {
            fctl.b(objB);
            chbf chbfVar = this.f;
            cgynVar.f = 1;
            objB = chbfVar.b(cgynVar);
        } else if (i2 == 1) {
            fctl.b(objB);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r2 = cgynVar.c;
            ?? r4 = cgynVar.b;
            ?? r5 = cgynVar.a;
            fctl.b(objB);
            ArrayList arrayList2 = r2;
            Iterator it2 = r4;
            arrayList2.add((fdlr) objB);
            arrayList = r5;
            it = it2;
            if (it.hasNext()) {
                chbd chbdVar = (chbd) it.next();
                cgzx cgzxVar = chbdVar.a;
                cgxy cgxyVar = chbdVar.b;
                cgyo cgyoVar = new cgyo(this, chbdVar, null);
                cgynVar.a = arrayList;
                cgynVar.b = it;
                cgynVar.c = arrayList;
                cgynVar.f = 2;
                objB = p(cgzxVar, cgxyVar, cgyoVar, cgynVar);
                if (objB != fcylVar) {
                    r5 = arrayList;
                    arrayList2 = arrayList;
                    it2 = it;
                    arrayList2.add((fdlr) objB);
                    arrayList = r5;
                    it = it2;
                    if (it.hasNext()) {
                        return arrayList;
                    }
                }
                return fcylVar;
            }
        }
        Iterable iterable = (Iterable) objB;
        ArrayList arrayList3 = new ArrayList(fcva.p(iterable, 10));
        it = iterable.iterator();
        arrayList = arrayList3;
        if (it.hasNext()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v8, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(cgxy cgxyVar, cgxv cgxvVar, Object obj, fcxy fcxyVar) {
        cgyp cgypVar;
        cgyg cgygVar;
        cgxv cgxvVar2;
        if (fcxyVar instanceof cgyp) {
            cgypVar = (cgyp) fcxyVar;
            int i = cgypVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgypVar.d = i - Integer.MIN_VALUE;
            } else {
                cgypVar = new cgyp(this, fcxyVar);
            }
        }
        Object objC = cgypVar.b;
        Object obj2 = fcyl.a;
        int i2 = cgypVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BuglePipeline");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/PwqBackedPipelineManager", "executeInternal", 170, "PwqBackedPipelineManager.kt")).q("Starting pipeline execution");
                cgypVar.e = cgxyVar;
                cgypVar.a = cgxvVar;
                cgypVar.d = 1;
                objC = c(cgxyVar, obj, cgypVar);
                cgxvVar2 = cgxvVar;
                if (objC == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj3 = cgypVar.a;
                cgxyVar = cgypVar.e;
                fctl.b(objC);
                cgxvVar2 = obj3;
            }
            cgygVar = cgxvVar2.c().a(objC);
        } catch (Throwable th) {
            ekrw ekrwVarI = a.i();
            ekrwVarI.X(eksq.a, "BuglePipeline");
            ((ekrd) ((ekrd) ekrwVarI).g(th).h("com/google/android/apps/messaging/shared/pipeline/PwqBackedPipelineManager", "executeInternal", 178, "PwqBackedPipelineManager.kt")).q("Pipeline execution failed");
            this.e.c(cgxyVar, 9);
            cgygVar = new cgyg(3, th, 4);
        }
        ekrw ekrwVarH2 = a.h();
        ekrwVarH2.X(eksq.a, "BuglePipeline");
        ekrd ekrdVar = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/pipeline/PwqBackedPipelineManager", "executeInternal", 183, "PwqBackedPipelineManager.kt");
        int i3 = cgygVar.c;
        ekrdVar.t("Finished pipeline execution. Result: %s", cgyf.a(i3));
        cgxu cgxuVar = this.e;
        cgxyVar.getClass();
        cgxy cgxyVar2 = cgxy.a;
        int i4 = i3 - 1;
        cgxuVar.a.e(cgxu.b(cgxyVar), i4 != 0 ? i4 != 1 ? 6 : 5 : 4);
        return cgygVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(chbe chbeVar, fcxy fcxyVar) throws Throwable {
        cgyu cgyuVar;
        Object objA;
        cgyh cgyhVarG;
        if (fcxyVar instanceof cgyu) {
            cgyuVar = (cgyu) fcxyVar;
            int i = cgyuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgyuVar.c = i - Integer.MIN_VALUE;
            } else {
                cgyuVar = new cgyu(this, fcxyVar);
            }
        }
        Object objJ = cgyuVar.a;
        Object obj = fcyl.a;
        int i2 = cgyuVar.c;
        if (i2 == 0) {
            fctl.b(objJ);
            cgxy cgxyVar = chbeVar.b;
            cgxv cgxvVarF = f(cgxyVar);
            if (cgxvVarF != null) {
                if (u(cgxyVar)) {
                    try {
                        objA = r(cgxvVarF, cgxyVar);
                    } catch (Throwable th) {
                        objA = fctl.a(th);
                    }
                    if (fctk.c(objA) == null) {
                        cgyhVarG = (cgyh) objA;
                    }
                } else {
                    cgyhVarG = cgxvVarF.g();
                    if (cgyhVarG == null) {
                        ekrw ekrwVarJ = a.j();
                        ekrwVarJ.X(eksq.a, "BuglePipeline");
                        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/pipeline/PwqBackedPipelineManager", "executeWorkItem", 145, "PwqBackedPipelineManager.kt")).q("Cannot run pipeline work without corresponding serializer.");
                        this.e.c(chbeVar.b, 5);
                        return new cgyg(3, null, 6);
                    }
                }
                byte[] bArr = chbeVar.c;
                cgxy cgxyVar2 = chbeVar.b;
                Object objQ = q(cgyhVarG, bArr, cgxyVar2);
                Throwable thC = fctk.c(objQ);
                if (thC != null) {
                    return new cgyg(3, thC, 4);
                }
                cgyuVar.d = chbeVar;
                cgyuVar.c = 1;
                objJ = j(cgxyVar2, cgxvVarF, objQ, cgyuVar);
                if (objJ == obj) {
                    return obj;
                }
            }
            return new cgyg(3, null, 6);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        chbeVar = cgyuVar.d;
        fctl.b(objJ);
        return g((cgyg) objJ, chbeVar.f, chbeVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object l(fcxy fcxyVar) {
        Object objA = fdjy.a(new cgyx(this, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v10, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b5, code lost:
    
        if (r11.t(r12, r0) != r1) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(chbd chbdVar, cgxv cgxvVar, fcxy fcxyVar) throws Throwable {
        cgzd cgzdVar;
        cgxv cgxvVar2;
        cgzi cgziVar;
        if (fcxyVar instanceof cgzd) {
            cgzdVar = (cgzd) fcxyVar;
            int i = cgzdVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgzdVar.e = i - Integer.MIN_VALUE;
            } else {
                cgzdVar = new cgzd(this, fcxyVar);
            }
        }
        Object objH = cgzdVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = cgzdVar.e;
        if (i2 == 0) {
            fctl.b(objH);
            chbf chbfVar = this.f;
            cgzx cgzxVar = chbdVar.a;
            cgzdVar.a = chbdVar;
            cgzdVar.b = cgxvVar;
            cgzdVar.e = 1;
            cgxvVar2 = cgxvVar;
            if (chbfVar.e(cgzxVar, cgzdVar) != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            Object obj = cgzdVar.b;
            chbdVar = (chbd) cgzdVar.a;
            fctl.b(objH);
            cgxvVar2 = obj;
        } else {
            if (i2 == 2) {
                fctl.b(objH);
                cgzdVar.a = this;
                cgzdVar.e = 3;
                objH = h(cgzdVar);
                if (objH != fcylVar) {
                    cgziVar = this;
                    long j = ((fdhi) objH).c;
                    cgzdVar.a = null;
                    cgzdVar.e = 4;
                }
                return fcylVar;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objH);
                return fctx.a;
            }
            cgziVar = (cgzi) cgzdVar.a;
            fctl.b(objH);
            long j2 = ((fdhi) objH).c;
            cgzdVar.a = null;
            cgzdVar.e = 4;
        }
        chhp chhpVarE = cgxvVar2.e();
        long jA = chhpVarE.b.a(chhpVarE.a, chbdVar.g);
        chbf chbfVar2 = this.f;
        Instant instantF = this.k.f();
        Duration durationOfSeconds = Duration.ofSeconds(fdhi.h(jA), fdhi.d(jA));
        durationOfSeconds.getClass();
        Instant instantPlus = instantF.plus(durationOfSeconds);
        instantPlus.getClass();
        cgzdVar.a = null;
        cgzdVar.b = null;
        cgzdVar.e = 2;
        if (chbfVar2.g(chbdVar.a, instantPlus, cgzdVar) != fcylVar) {
            cgzdVar.a = this;
            cgzdVar.e = 3;
            objH = h(cgzdVar);
            if (objH != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0091, code lost:
    
        if (r10.t(r11, r0) != r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(chbd chbdVar, cgxv cgxvVar, fcxy fcxyVar) throws Throwable {
        cgze cgzeVar;
        cgzi cgziVar;
        if (fcxyVar instanceof cgze) {
            cgzeVar = (cgze) fcxyVar;
            int i = cgzeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgzeVar.c = i - Integer.MIN_VALUE;
            } else {
                cgzeVar = new cgze(this, fcxyVar);
            }
        }
        Object objH = cgzeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cgzeVar.c;
        if (i2 == 0) {
            fctl.b(objH);
            chhp chhpVarE = cgxvVar.e();
            long jA = chhpVarE.b.a(chhpVarE.a, chbdVar.g);
            chbf chbfVar = this.f;
            cgzx cgzxVar = chbdVar.a;
            Instant instantF = this.k.f();
            Duration durationOfSeconds = Duration.ofSeconds(fdhi.h(jA), fdhi.d(jA));
            durationOfSeconds.getClass();
            Instant instantPlus = instantF.plus(durationOfSeconds);
            instantPlus.getClass();
            cgzeVar.c = 1;
            if (chbfVar.h(cgzxVar, instantPlus, cgzeVar) != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fctl.b(objH);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objH);
                return fctx.a;
            }
            cgziVar = cgzeVar.d;
            fctl.b(objH);
            long j = ((fdhi) objH).c;
            cgzeVar.d = null;
            cgzeVar.c = 3;
        }
        cgzeVar.d = this;
        cgzeVar.c = 2;
        objH = h(cgzeVar);
        if (objH != fcylVar) {
            cgziVar = this;
            long j2 = ((fdhi) objH).c;
            cgzeVar.d = null;
            cgzeVar.c = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(Object obj, cgxv cgxvVar, chbd chbdVar, fcxy fcxyVar) throws Throwable {
        cgzf cgzfVar;
        Object objA;
        if (fcxyVar instanceof cgzf) {
            cgzfVar = (cgzf) fcxyVar;
            int i = cgzfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgzfVar.c = i - Integer.MIN_VALUE;
            } else {
                cgzfVar = new cgzf(this, fcxyVar);
            }
        }
        Object objB = cgzfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cgzfVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objB);
                chab chabVar = this.l;
                chbdVar.getClass();
                fdpl fdplVarA = new chaf(new chai[]{new chaa(chbdVar, chabVar), cgxvVar.d()}).a(obj);
                cgzg cgzgVar = new cgzg(null);
                cgzfVar.c = 1;
                objB = fdtc.b(fdplVarA, cgzgVar, cgzfVar);
                if (objB == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objB);
            }
            objA = (chah) objB;
        } catch (Throwable th) {
            objA = fctl.a(th);
        }
        Throwable thC = fctk.c(objA);
        if (thC == null) {
            return objA;
        }
        if (!(thC instanceof NoSuchElementException)) {
            throw thC;
        }
        ekrw ekrwVarJ = a.j();
        ekrwVarJ.X(eksq.a, "BuglePipeline");
        ((ekrd) ((ekrd) ekrwVarJ).g(thC).h("com/google/android/apps/messaging/shared/pipeline/PwqBackedPipelineManager", "waitForConstraints", 348, "PwqBackedPipelineManager.kt")).q("Pipeline execution constraints were not met.");
        return chah.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:28:0x001f */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v0, types: [cgzx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(cgzx cgzxVar, cgxy cgxyVar, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        cgzh cgzhVar;
        if (fcxyVar instanceof cgzh) {
            cgzhVar = (cgzh) fcxyVar;
            int i = cgzhVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgzhVar.d = i - Integer.MIN_VALUE;
            } else {
                cgzhVar = new cgzh(this, fcxyVar);
            }
        }
        Object objInvoke = cgzhVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cgzhVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objInvoke);
                ekvr ekvrVarA = ekvw.a();
                ekrz ekrzVar = cgxx.a;
                ekvrVarA.b(cgxx.a, cgzxVar);
                ekvrVarA.b(cgxx.b, cgxyVar);
                ekvt ekvtVarA = ekvrVarA.a();
                cgzhVar.a = ekvtVarA;
                cgzhVar.d = 1;
                objInvoke = fdapVar.invoke(cgzhVar);
                cgzxVar = ekvtVarA;
                if (objInvoke == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj = cgzhVar.a;
                fctl.b(objInvoke);
                cgzxVar = obj;
            }
            fczl.a(cgzxVar, null);
            return objInvoke;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object q(cgyh cgyhVar, byte[] bArr, cgxy cgxyVar) {
        try {
            try {
                evuo evuoVar = (evuo) cgyhVar.b.b();
                if (bArr == null) {
                    bArr = new byte[0];
                }
                Object objH = evuoVar.h(bArr);
                ejvj ejvjVarFH = ((ejvj) cgyhVar.a.b()).fH();
                objH.getClass();
                return ejvk.a(ejvjVarFH, objH);
            } catch (evtj e) {
                throw new cgzr(e);
            }
        } catch (cgzs e2) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BuglePipeline");
            ((ekrd) ((ekrd) ekrwVarJ).g(e2).h("com/google/android/apps/messaging/shared/pipeline/PwqBackedPipelineManager", "attemptDeserialize-0E7RQCE", 378, "PwqBackedPipelineManager.kt")).q("Unable to deserialize pipeline subject.");
            this.e.c(cgxyVar, 8);
            return fctl.a(e2);
        }
    }
}
