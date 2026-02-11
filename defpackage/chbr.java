package defpackage;

import j$.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chbr implements chbf, cdce {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/pipeline/data/PipelineWorkRepositoryImpl");
    public final feav a;
    private final chbc c;
    private final awgx d;
    private final fcsu e;
    private final fdjx f;
    private final AtomicBoolean g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chbr(chbc chbcVar, awgx awgxVar, fcsu fcsuVar, fdjx fdjxVar) {
        chbcVar.getClass();
        awgxVar.getClass();
        fdjxVar.getClass();
        this.c = chbcVar;
        this.d = awgxVar;
        this.e = fcsuVar;
        this.f = fdjxVar;
        this.a = new feaz();
        this.g = new AtomicBoolean(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdce
    public final void a() {
        ekrw ekrwVarH = b.h();
        ekrwVarH.X(eksq.a, "BuglePipeline");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/data/PipelineWorkRepositoryImpl", "onFcmPhoneTickleReceived", 204, "PipelineWorkRepositoryImpl.kt")).q("Phone Fcm tickle received, precomputing PipelineWorkRepository cache");
        auvw.m(this.f, null, new chbn(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0077 A[Catch: all -> 0x002c, LOOP:0: B:26:0x0071->B:28:0x0077, LOOP_END, TRY_LEAVE, TryCatch #1 {all -> 0x002c, blocks: (B:13:0x0028, B:25:0x0060, B:26:0x0071, B:28:0x0077), top: B:39:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.chbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        chbh chbhVar;
        feav feavVar;
        feav feavVar2;
        Throwable th;
        if (fcxyVar instanceof chbh) {
            chbhVar = (chbh) fcxyVar;
            int i = chbhVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chbhVar.c = i - Integer.MIN_VALUE;
            } else {
                chbhVar = new chbh(this, fcxyVar);
            }
        }
        Object obj = chbhVar.a;
        Object obj2 = fcyl.a;
        int i2 = chbhVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                feavVar = this.a;
                chbhVar.d = (feaz) feavVar;
                chbhVar.c = 1;
                if (feavVar.b(chbhVar) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                feavVar2 = chbhVar.d;
                try {
                    fctl.b(obj);
                    Iterable<chbd> iterable = (Iterable) obj;
                    ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
                    for (chbd chbdVar : iterable) {
                        chbd chbdVarA = chbd.a(chbdVar, null, 0, 2, 127);
                        this.d.d(chbdVar.a, chbdVarA);
                        arrayList.add(chbdVarA);
                    }
                    feavVar2.d();
                    return arrayList;
                } catch (Throwable th2) {
                    th = th2;
                    feavVar2.d();
                    throw th;
                }
            }
            feaz feazVar = chbhVar.d;
            fctl.b(obj);
            feavVar = feazVar;
            chbhVar.d = (feaz) feavVar;
            chbhVar.c = 2;
            Object objK = k(chbhVar);
            if (objK != obj2) {
                feavVar2 = feavVar;
                obj = objK;
                Iterable<chbd> iterable2 = (Iterable) obj;
                ArrayList arrayList2 = new ArrayList(fcva.p(iterable2, 10));
                while (r9.hasNext()) {
                }
                feavVar2.d();
                return arrayList2;
            }
            return obj2;
        } catch (Throwable th3) {
            feavVar2 = feavVar;
            th = th3;
            feavVar2.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.chbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        chbj chbjVar;
        feav feavVar;
        feav feavVar2;
        Throwable th;
        if (fcxyVar instanceof chbj) {
            chbjVar = (chbj) fcxyVar;
            int i = chbjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chbjVar.c = i - Integer.MIN_VALUE;
            } else {
                chbjVar = new chbj(this, fcxyVar);
            }
        }
        Object obj = chbjVar.a;
        Object obj2 = fcyl.a;
        int i2 = chbjVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                feavVar = this.a;
                chbjVar.d = (feaz) feavVar;
                chbjVar.c = 1;
                if (feavVar.b(chbjVar) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                feavVar2 = chbjVar.d;
                try {
                    fctl.b(obj);
                    List list = (List) obj;
                    feavVar2.d();
                    return list;
                } catch (Throwable th2) {
                    th = th2;
                    feavVar2.d();
                    throw th;
                }
            }
            feaz feazVar = chbjVar.d;
            fctl.b(obj);
            feavVar = feazVar;
            chbjVar.d = (feaz) feavVar;
            chbjVar.c = 2;
            Object objK = k(chbjVar);
            if (objK != obj2) {
                feavVar2 = feavVar;
                obj = objK;
                List list2 = (List) obj;
                feavVar2.d();
                return list2;
            }
            return obj2;
        } catch (Throwable th3) {
            feavVar2 = feavVar;
            th = th3;
            feavVar2.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.chbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(cgzx cgzxVar, cgxy cgxyVar, byte[] bArr, String str, fcxy fcxyVar) throws Throwable {
        chbl chblVar;
        cgxy cgxyVar2;
        byte[] bArr2;
        String str2;
        cgzx cgzxVar2;
        feav feavVar;
        String str3;
        cgzx cgzxVar3;
        Instant instant;
        feav feavVar2;
        if (fcxyVar instanceof chbl) {
            chblVar = (chbl) fcxyVar;
            int i = chblVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                chblVar.d = i - Integer.MIN_VALUE;
            } else {
                chblVar = new chbl(this, fcxyVar);
            }
        }
        Object objA = chblVar.b;
        Object obj = fcyl.a;
        int i2 = chblVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objA);
                feav feavVar3 = this.a;
                chblVar.a = cgzxVar;
                cgxyVar2 = cgxyVar;
                chblVar.e = cgxyVar2;
                bArr2 = bArr;
                chblVar.f = bArr2;
                chblVar.g = str;
                chblVar.i = (feaz) feavVar3;
                chblVar.d = 1;
                if (feavVar3.b(chblVar) != obj) {
                    str2 = str;
                    cgzxVar2 = cgzxVar;
                    feavVar = feavVar3;
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    feavVar2 = (feav) chblVar.a;
                    try {
                        fctl.b(objA);
                        fdkf fdkfVar = (fdkf) objA;
                        feavVar2.d();
                        return fdkfVar;
                    } catch (Throwable th) {
                        th = th;
                        feavVar2.d();
                        throw th;
                    }
                }
                Instant instant2 = chblVar.h;
                feaz feazVar = chblVar.i;
                String str4 = chblVar.g;
                byte[] bArr3 = chblVar.f;
                cgxy cgxyVar3 = chblVar.e;
                cgzx cgzxVar4 = (cgzx) chblVar.a;
                try {
                    fctl.b(objA);
                    str3 = str4;
                    cgzxVar3 = cgzxVar4;
                    bArr2 = bArr3;
                    cgxyVar2 = cgxyVar3;
                    instant = instant2;
                    feavVar = feazVar;
                    instant.getClass();
                    ((awgx) objA).d(cgzxVar3, new chbd(cgzxVar3, cgxyVar2, bArr2, str3, instant, instant, 1, 1));
                    cgxy cgxyVar4 = cgxyVar2;
                    cgzx cgzxVar5 = cgzxVar3;
                    chbc chbcVar = this.c;
                    chblVar.a = feavVar;
                    chblVar.e = null;
                    chblVar.f = null;
                    chblVar.g = null;
                    chblVar.i = null;
                    chblVar.h = null;
                    chblVar.d = 3;
                    objA = ejaa.a(chbcVar.b, chbcVar.c, new chaz(chbcVar, cgzxVar5, cgxyVar4, bArr2, str3, cgzv.a, instant, null));
                    if (objA != obj) {
                        feavVar2 = feavVar;
                        fdkf fdkfVar2 = (fdkf) objA;
                        feavVar2.d();
                        return fdkfVar2;
                    }
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    feavVar2 = feazVar;
                    feavVar2.d();
                    throw th;
                }
            }
            feavVar = chblVar.i;
            str2 = chblVar.g;
            byte[] bArr4 = chblVar.f;
            cgxy cgxyVar5 = chblVar.e;
            cgzxVar2 = (cgzx) chblVar.a;
            fctl.b(objA);
            bArr2 = bArr4;
            cgxyVar2 = cgxyVar5;
            Instant instantF = ((cogw) this.e.b()).f();
            chblVar.a = cgzxVar2;
            chblVar.e = cgxyVar2;
            chblVar.f = bArr2;
            chblVar.g = str2;
            chblVar.i = (feaz) feavVar;
            chblVar.h = instantF;
            chblVar.d = 2;
            Object objJ = j(chblVar);
            if (objJ != obj) {
                cgzx cgzxVar6 = cgzxVar2;
                str3 = str2;
                cgzxVar3 = cgzxVar6;
                instant = instantF;
                objA = objJ;
                instant.getClass();
                ((awgx) objA).d(cgzxVar3, new chbd(cgzxVar3, cgxyVar2, bArr2, str3, instant, instant, 1, 1));
                cgxy cgxyVar42 = cgxyVar2;
                cgzx cgzxVar52 = cgzxVar3;
                chbc chbcVar2 = this.c;
                chblVar.a = feavVar;
                chblVar.e = null;
                chblVar.f = null;
                chblVar.g = null;
                chblVar.i = null;
                chblVar.h = null;
                chblVar.d = 3;
                objA = ejaa.a(chbcVar2.b, chbcVar2.c, new chaz(chbcVar2, cgzxVar52, cgxyVar42, bArr2, str3, cgzv.a, instant, null));
                if (objA != obj) {
                }
            }
            return obj;
        } catch (Throwable th3) {
            th = th3;
            feavVar2 = feavVar;
            feavVar2.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0076 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:25:0x006c, B:27:0x0076, B:28:0x00a0), top: B:36:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0 A[Catch: all -> 0x0030, TRY_LEAVE, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:25:0x006c, B:27:0x0076, B:28:0x00a0), top: B:36:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.chbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(cgzx cgzxVar, fcxy fcxyVar) throws Throwable {
        chbm chbmVar;
        feav feavVar;
        Throwable th;
        feav feavVar2;
        cgzx cgzxVar2;
        chbd chbdVar;
        fctx fctxVar;
        if (fcxyVar instanceof chbm) {
            chbmVar = (chbm) fcxyVar;
            int i = chbmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chbmVar.c = i - Integer.MIN_VALUE;
            } else {
                chbmVar = new chbm(this, fcxyVar);
            }
        }
        Object obj = chbmVar.a;
        Object obj2 = fcyl.a;
        int i2 = chbmVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                feavVar = this.a;
                chbmVar.d = cgzxVar;
                chbmVar.e = (feaz) feavVar;
                chbmVar.c = 1;
                if (feavVar.b(chbmVar) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                feavVar2 = chbmVar.e;
                cgzxVar2 = chbmVar.d;
                try {
                    fctl.b(obj);
                    chbdVar = (chbd) ((awgx) obj).a(cgzxVar2);
                    if (chbdVar != null) {
                        ekrw ekrwVarJ = b.j();
                        ekrwVarJ.X(eksq.a, "BuglePipeline");
                        ekrd ekrdVar = (ekrd) ekrwVarJ;
                        ekrz ekrzVar = cgxx.a;
                        ekrdVar.X(cgxx.a, cgzxVar2);
                        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/pipeline/data/PipelineWorkRepositoryImpl", "markAsWaiting", 155, "PipelineWorkRepositoryImpl.kt")).q("Work item not present, skipping marking it as waiting.");
                        fctxVar = fctx.a;
                    } else {
                        this.d.d(cgzxVar2, chbd.a(chbdVar, null, 0, 1, 127));
                        fctxVar = fctx.a;
                    }
                    feavVar2.d();
                    return fctxVar;
                } catch (Throwable th2) {
                    th = th2;
                    feavVar2.d();
                    throw th;
                }
            }
            feaz feazVar = chbmVar.e;
            cgzx cgzxVar3 = chbmVar.d;
            fctl.b(obj);
            feavVar = feazVar;
            cgzxVar = cgzxVar3;
            chbmVar.d = cgzxVar;
            chbmVar.e = (feaz) feavVar;
            chbmVar.c = 2;
            Object objJ = j(chbmVar);
            if (objJ != obj2) {
                cgzxVar2 = cgzxVar;
                feavVar2 = feavVar;
                obj = objJ;
                chbdVar = (chbd) ((awgx) obj).a(cgzxVar2);
                if (chbdVar != null) {
                }
                feavVar2.d();
                return fctxVar;
            }
            return obj2;
        } catch (Throwable th3) {
            feav feavVar3 = feavVar;
            th = th3;
            feavVar2 = feavVar3;
            feavVar2.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:21:0x0041 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:39:0x0021 */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008d, code lost:
    
        if (((defpackage.fdlr) r11).o(r0) == r1) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v0, types: [cgzx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2, types: [feav] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v9, types: [feav] */
    @Override // defpackage.chbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(cgzx cgzxVar, fcxy fcxyVar) throws Throwable {
        chbo chboVar;
        feav feavVar;
        cgzx cgzxVar2;
        feav feavVar2;
        if (fcxyVar instanceof chbo) {
            chboVar = (chbo) fcxyVar;
            int i = chboVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                chboVar.d = i - Integer.MIN_VALUE;
            } else {
                chboVar = new chbo(this, fcxyVar);
            }
        }
        Object obj = chboVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = chboVar.d;
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (i2 == 0) {
                fctl.b(obj);
                feavVar = this.a;
                chboVar.a = cgzxVar;
                chboVar.e = (feaz) feavVar;
                chboVar.d = 1;
                cgzxVar2 = cgzxVar;
                if (feavVar.b(chboVar) != fcylVar) {
                }
                return fcylVar;
            }
            if (i2 == 1) {
                feaz feazVar = chboVar.e;
                cgzx cgzxVar3 = (cgzx) chboVar.a;
                fctl.b(obj);
                feavVar = feazVar;
                cgzxVar2 = cgzxVar3;
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    feav feavVar3 = (feav) chboVar.a;
                    fctl.b(obj);
                    cgzxVar = feavVar3;
                    fctx fctxVar = fctx.a;
                    cgzxVar.d();
                    return fctxVar;
                }
                feav feavVar4 = (feav) chboVar.a;
                fctl.b(obj);
                feavVar2 = feavVar4;
                chboVar.a = feavVar2;
                chboVar.d = 3;
                cgzxVar = feavVar2;
            }
            this.d.e(cgzxVar2);
            chbc chbcVar = this.c;
            chboVar.a = feavVar;
            chboVar.e = null;
            chboVar.d = 2;
            fdkf fdkfVarA = ejaa.a(chbcVar.b, chbcVar.c, new chax(chbcVar, cgzxVar2, null));
            if (fdkfVarA != fcylVar) {
                feav feavVar5 = feavVar;
                obj = fdkfVarA;
                feavVar2 = feavVar5;
                chboVar.a = feavVar2;
                chboVar.d = 3;
                cgzxVar = feavVar2;
            }
            return fcylVar;
        } catch (Throwable th2) {
            feav feavVar6 = feavVar;
            th = th2;
            cgzxVar = feavVar6;
            cgzxVar.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:25:0x005e */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0105, code lost:
    
        if (((defpackage.fdkf) r13).o(r0) != r2) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8 A[Catch: all -> 0x005e, TryCatch #1 {all -> 0x005e, blocks: (B:15:0x0036, B:20:0x004b, B:39:0x00f9, B:23:0x005a, B:33:0x009d, B:35:0x00a8, B:36:0x00d1), top: B:51:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d1 A[Catch: all -> 0x005e, TryCatch #1 {all -> 0x005e, blocks: (B:15:0x0036, B:20:0x004b, B:39:0x00f9, B:23:0x005a, B:33:0x009d, B:35:0x00a8, B:36:0x00d1), top: B:51:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r10v0, types: [chbr] */
    /* JADX WARN: Type inference failed for: r12v0, types: [j$.time.Instant, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v1, types: [feav] */
    /* JADX WARN: Type inference failed for: r12v3 */
    @Override // defpackage.chbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(cgzx cgzxVar, Instant instant, fcxy fcxyVar) throws Throwable {
        chbp chbpVar;
        feav feavVar;
        Instant instant2;
        cgzx cgzxVar2;
        Instant instant3;
        feav feavVar2;
        chbd chbdVar;
        chbd chbdVar2;
        if (fcxyVar instanceof chbp) {
            chbpVar = (chbp) fcxyVar;
            int i = chbpVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                chbpVar.e = i - Integer.MIN_VALUE;
            } else {
                chbpVar = new chbp(this, fcxyVar);
            }
        }
        Object obj = chbpVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = chbpVar.e;
        try {
            try {
                if (i2 == 0) {
                    fctl.b(obj);
                    feavVar = this.a;
                    chbpVar.a = cgzxVar;
                    chbpVar.b = instant;
                    chbpVar.f = (feaz) feavVar;
                    chbpVar.e = 1;
                    instant2 = instant;
                    if (feavVar.b(chbpVar) != fcylVar) {
                    }
                    return fcylVar;
                }
                if (i2 == 1) {
                    feaz feazVar = chbpVar.f;
                    Instant instant4 = (Instant) chbpVar.b;
                    cgzx cgzxVar3 = (cgzx) chbpVar.a;
                    fctl.b(obj);
                    feavVar = feazVar;
                    cgzxVar = cgzxVar3;
                    instant2 = instant4;
                } else {
                    if (i2 == 2) {
                        feavVar2 = chbpVar.f;
                        instant3 = (Instant) chbpVar.b;
                        cgzxVar2 = (cgzx) chbpVar.a;
                        fctl.b(obj);
                        chbdVar = (chbd) ((awgx) obj).a(cgzxVar2);
                        if (chbdVar != null) {
                            ekrw ekrwVarJ = b.j();
                            ekrwVarJ.X(eksq.a, "BuglePipeline");
                            ekrd ekrdVar = (ekrd) ekrwVarJ;
                            ekrz ekrzVar = cgxx.a;
                            ekrdVar.X(cgxx.a, cgzxVar2);
                            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/pipeline/data/PipelineWorkRepositoryImpl", "updateExecuteAfterTimestamp", 134, "PipelineWorkRepositoryImpl.kt")).q("Work item not found, skip updating execute after timestamp.");
                            chbdVar2 = null;
                            feavVar2.d();
                            return chbdVar2;
                        }
                        chbd chbdVarA = chbd.a(chbdVar, instant3, 0, 0, 223);
                        this.d.d(cgzxVar2, chbdVarA);
                        chbc chbcVar = this.c;
                        chbpVar.a = feavVar2;
                        chbpVar.b = chbdVarA;
                        chbpVar.f = null;
                        chbpVar.e = 3;
                        fdkf fdkfVarA = ejaa.a(chbcVar.b, chbcVar.c, new chba(chbcVar, cgzxVar2, instant3, null));
                        if (fdkfVarA != fcylVar) {
                            obj = fdkfVarA;
                            chbdVar2 = chbdVarA;
                            chbpVar.a = feavVar2;
                            chbpVar.b = chbdVar2;
                            chbpVar.e = 4;
                        }
                        return fcylVar;
                    }
                    if (i2 != 3) {
                        if (i2 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        chbdVar2 = (chbd) chbpVar.b;
                        feavVar2 = (feav) chbpVar.a;
                        fctl.b(obj);
                        feavVar2.d();
                        return chbdVar2;
                    }
                    chbdVar2 = (chbd) chbpVar.b;
                    feavVar2 = (feav) chbpVar.a;
                    fctl.b(obj);
                    chbpVar.a = feavVar2;
                    chbpVar.b = chbdVar2;
                    chbpVar.e = 4;
                }
                chbpVar.a = cgzxVar;
                chbpVar.b = instant2;
                chbpVar.f = (feaz) feavVar;
                chbpVar.e = 2;
                Object objJ = j(chbpVar);
                if (objJ != fcylVar) {
                    cgzxVar2 = cgzxVar;
                    instant3 = instant2;
                    feavVar2 = feavVar;
                    obj = objJ;
                    chbdVar = (chbd) ((awgx) obj).a(cgzxVar2);
                    if (chbdVar != null) {
                    }
                }
                return fcylVar;
            } catch (Throwable th) {
                th = th;
                instant = feavVar;
                instant.d();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:25:0x005e */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0107, code lost:
    
        if (((defpackage.fdkf) r13).o(r0) != r2) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8 A[Catch: all -> 0x005e, TryCatch #1 {all -> 0x005e, blocks: (B:15:0x0036, B:20:0x004b, B:39:0x00fb, B:23:0x005a, B:33:0x009d, B:35:0x00a8, B:36:0x00d1), top: B:51:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d1 A[Catch: all -> 0x005e, TryCatch #1 {all -> 0x005e, blocks: (B:15:0x0036, B:20:0x004b, B:39:0x00fb, B:23:0x005a, B:33:0x009d, B:35:0x00a8, B:36:0x00d1), top: B:51:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r10v0, types: [chbr] */
    /* JADX WARN: Type inference failed for: r12v0, types: [j$.time.Instant, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v1, types: [feav] */
    /* JADX WARN: Type inference failed for: r12v3 */
    @Override // defpackage.chbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(cgzx cgzxVar, Instant instant, fcxy fcxyVar) throws Throwable {
        chbq chbqVar;
        feav feavVar;
        Instant instant2;
        cgzx cgzxVar2;
        Instant instant3;
        feav feavVar2;
        chbd chbdVar;
        chbd chbdVar2;
        if (fcxyVar instanceof chbq) {
            chbqVar = (chbq) fcxyVar;
            int i = chbqVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                chbqVar.e = i - Integer.MIN_VALUE;
            } else {
                chbqVar = new chbq(this, fcxyVar);
            }
        }
        Object obj = chbqVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = chbqVar.e;
        try {
            try {
                if (i2 == 0) {
                    fctl.b(obj);
                    feavVar = this.a;
                    chbqVar.a = cgzxVar;
                    chbqVar.b = instant;
                    chbqVar.f = (feaz) feavVar;
                    chbqVar.e = 1;
                    instant2 = instant;
                    if (feavVar.b(chbqVar) != fcylVar) {
                    }
                    return fcylVar;
                }
                if (i2 == 1) {
                    feaz feazVar = chbqVar.f;
                    Instant instant4 = (Instant) chbqVar.b;
                    cgzx cgzxVar3 = (cgzx) chbqVar.a;
                    fctl.b(obj);
                    feavVar = feazVar;
                    cgzxVar = cgzxVar3;
                    instant2 = instant4;
                } else {
                    if (i2 == 2) {
                        feavVar2 = chbqVar.f;
                        instant3 = (Instant) chbqVar.b;
                        cgzxVar2 = (cgzx) chbqVar.a;
                        fctl.b(obj);
                        chbdVar = (chbd) ((awgx) obj).a(cgzxVar2);
                        if (chbdVar != null) {
                            ekrw ekrwVarJ = b.j();
                            ekrwVarJ.X(eksq.a, "BuglePipeline");
                            ekrd ekrdVar = (ekrd) ekrwVarJ;
                            ekrz ekrzVar = cgxx.a;
                            ekrdVar.X(cgxx.a, cgzxVar2);
                            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/pipeline/data/PipelineWorkRepositoryImpl", "updateWorkItemForRetryAfterFailure", 172, "PipelineWorkRepositoryImpl.kt")).q("Work item not found, skip updating for retry.");
                            chbdVar2 = null;
                            feavVar2.d();
                            return chbdVar2;
                        }
                        chbd chbdVarA = chbd.a(chbdVar, instant3, chbdVar.g + 1, 1, 31);
                        this.d.d(cgzxVar2, chbdVarA);
                        chbc chbcVar = this.c;
                        chbqVar.a = feavVar2;
                        chbqVar.b = chbdVarA;
                        chbqVar.f = null;
                        chbqVar.e = 3;
                        fdkf fdkfVarA = ejaa.a(chbcVar.b, chbcVar.c, new chbb(chbcVar, cgzxVar2, instant3, null));
                        if (fdkfVarA != fcylVar) {
                            obj = fdkfVarA;
                            chbdVar2 = chbdVarA;
                            chbqVar.a = feavVar2;
                            chbqVar.b = chbdVar2;
                            chbqVar.e = 4;
                        }
                        return fcylVar;
                    }
                    if (i2 != 3) {
                        if (i2 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        chbdVar2 = (chbd) chbqVar.b;
                        feavVar2 = (feav) chbqVar.a;
                        fctl.b(obj);
                        feavVar2.d();
                        return chbdVar2;
                    }
                    chbdVar2 = (chbd) chbqVar.b;
                    feavVar2 = (feav) chbqVar.a;
                    fctl.b(obj);
                    chbqVar.a = feavVar2;
                    chbqVar.b = chbdVar2;
                    chbqVar.e = 4;
                }
                chbqVar.a = cgzxVar;
                chbqVar.b = instant2;
                chbqVar.f = (feaz) feavVar;
                chbqVar.e = 2;
                Object objJ = j(chbqVar);
                if (objJ != fcylVar) {
                    cgzxVar2 = cgzxVar;
                    instant3 = instant2;
                    feavVar2 = feavVar;
                    obj = objJ;
                    chbdVar = (chbd) ((awgx) obj).a(cgzxVar2);
                    if (chbdVar != null) {
                    }
                }
                return fcylVar;
            } catch (Throwable th) {
                th = th;
                instant = feavVar;
                instant.d();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(fcxy fcxyVar) throws Throwable {
        chbg chbgVar;
        if (fcxyVar instanceof chbg) {
            chbgVar = (chbg) fcxyVar;
            int i = chbgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chbgVar.c = i - Integer.MIN_VALUE;
            } else {
                chbgVar = new chbg(this, fcxyVar);
            }
        }
        Object objJ = chbgVar.a;
        Object obj = fcyl.a;
        int i2 = chbgVar.c;
        if (i2 == 0) {
            fctl.b(objJ);
            chbgVar.c = 1;
            objJ = j(chbgVar);
            if (objJ == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objJ);
        }
        Collection collectionValues = ((awgx) objJ).a.snapshot().values();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : collectionValues) {
            String str = ((chbd) obj2).d;
            Object arrayList = linkedHashMap.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(str, arrayList);
            }
            ((List) arrayList).add(obj2);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(fcwa.a(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Iterator it = ((List) entry.getValue()).iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it.next();
            if (it.hasNext()) {
                Instant instant = ((chbd) next).e;
                do {
                    Object next2 = it.next();
                    Instant instant2 = ((chbd) next2).e;
                    int iCompareTo = instant.compareTo(instant2);
                    if (iCompareTo > 0) {
                        instant = instant2;
                    }
                    if (iCompareTo > 0) {
                        next = next2;
                    }
                } while (it.hasNext());
            }
            linkedHashMap2.put(key, (chbd) next);
        }
        return linkedHashMap2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007d, code lost:
    
        if (r14 != r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(fcxy fcxyVar) throws Throwable {
        chbi chbiVar;
        if (fcxyVar instanceof chbi) {
            chbiVar = (chbi) fcxyVar;
            int i = chbiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chbiVar.c = i - Integer.MIN_VALUE;
            } else {
                chbiVar = new chbi(this, fcxyVar);
            }
        }
        Object objA = chbiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chbiVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            if (!this.g.getAndSet(true)) {
                ekrw ekrwVarH = b.h();
                ekrwVarH.X(eksq.a, "BuglePipeline");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/data/PipelineWorkRepositoryImpl", "getOrComputeWorkItemCache", 46, "PipelineWorkRepositoryImpl.kt")).q("WorkItemCache is not initialized, retrieving records from the db.");
                chbc chbcVar = this.c;
                chbiVar.c = 1;
                objA = ejaa.a(chbcVar.b, chbcVar.c, new chay(chbcVar, null));
                if (objA != fcylVar) {
                }
                return fcylVar;
            }
            return this.d;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            awgx awgxVar = this.d;
            List list = (List) objA;
            LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(((chbe) obj).a, obj);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(fcwa.a(linkedHashMap.size()));
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                Object key = entry.getKey();
                chbe chbeVar = (chbe) entry.getValue();
                cgzx cgzxVar = chbeVar.a;
                cgxy cgxyVar = chbeVar.b;
                String str = chbeVar.d;
                str.getClass();
                linkedHashMap2.put(key, new chbd(cgzxVar, cgxyVar, chbeVar.c, str, chbeVar.e, chbeVar.g, chbeVar.f, 1));
            }
            awgxVar.g(linkedHashMap2);
            return this.d;
        }
        fctl.b(objA);
        chbiVar.c = 2;
        objA = ((fdkf) objA).c(chbiVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(fcxy fcxyVar) throws Throwable {
        chbk chbkVar;
        if (fcxyVar instanceof chbk) {
            chbkVar = (chbk) fcxyVar;
            int i = chbkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chbkVar.c = i - Integer.MIN_VALUE;
            } else {
                chbkVar = new chbk(this, fcxyVar);
            }
        }
        Object objI = chbkVar.a;
        Object obj = fcyl.a;
        int i2 = chbkVar.c;
        if (i2 == 0) {
            fctl.b(objI);
            chbkVar.c = 1;
            objI = i(chbkVar);
            if (objI == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objI);
        }
        Collection collectionValues = ((Map) objI).values();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : collectionValues) {
            if (((chbd) obj2).h != 2) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }
}
