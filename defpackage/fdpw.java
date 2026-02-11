package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final /* synthetic */ class fdpw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:44:0x0020 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0076 A[Catch: all -> 0x009a, TRY_LEAVE, TryCatch #0 {all -> 0x009a, blocks: (B:13:0x002e, B:23:0x0056, B:27:0x006e, B:29:0x0076, B:18:0x0044, B:22:0x0052), top: B:44:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x008d -> B:23:0x0056). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(fdpm fdpmVar, fdou fdouVar, boolean z, fcxy fcxyVar) throws Throwable {
        fdpv fdpvVar;
        fdoc fdocVarR;
        fdou fdouVar2;
        fdpv fdpvVar2;
        fdoc fdocVar;
        if (fcxyVar instanceof fdpv) {
            fdpvVar = (fdpv) fcxyVar;
            int i = fdpvVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdpvVar.e = i - Integer.MIN_VALUE;
            } else {
                fdpvVar = new fdpv(fcxyVar);
            }
        }
        Object obj = fdpvVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = fdpvVar.e;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                fdra.b(fdpmVar);
                fdocVarR = fdouVar.r();
                fdouVar = fdouVar;
            } else {
                if (i2 == 1) {
                    z = fdpvVar.c;
                    fdnq fdnqVar = fdpvVar.f;
                    Object obj2 = fdpvVar.b;
                    Object obj3 = fdpvVar.a;
                    fctl.b(obj);
                    fdpvVar2 = fdpvVar;
                    fdocVar = fdnqVar;
                    fdpmVar = obj3;
                    fdouVar2 = obj2;
                    fdpv fdpvVar3 = fdpvVar2;
                    if (((Boolean) obj).booleanValue()) {
                        if (z) {
                            fdok.a(fdouVar2, null);
                        }
                        return fctx.a;
                    }
                    Object objB = fdocVar.b();
                    fdpvVar3.a = fdpmVar;
                    fdpvVar3.b = fdouVar2;
                    fdpvVar3.f = (fdnq) fdocVar;
                    fdpvVar3.c = z;
                    fdpvVar3.e = 2;
                    if (fdpmVar.fO(objB, fdpvVar3) != fcylVar) {
                        fdocVarR = fdocVar;
                        fdpvVar = fdpvVar3;
                        fdouVar = fdouVar2;
                    }
                    return fcylVar;
                }
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = fdpvVar.c;
                fdnq fdnqVar2 = fdpvVar.f;
                Object obj4 = fdpvVar.b;
                Object obj5 = fdpvVar.a;
                fctl.b(obj);
                fdocVarR = fdnqVar2;
                fdpmVar = obj5;
                fdouVar = obj4;
            }
            fdpvVar.a = fdpmVar;
            fdpvVar.b = fdouVar;
            fdpvVar.f = (fdnq) fdocVarR;
            fdpvVar.c = z;
            fdpvVar.e = 1;
            Object objA = fdocVarR.a(fdpvVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            fdpvVar2 = fdpvVar;
            fdocVar = fdocVarR;
            obj = objA;
            fdouVar2 = fdouVar;
            fdpv fdpvVar32 = fdpvVar2;
            if (((Boolean) obj).booleanValue()) {
            }
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fdou b(fdpl fdplVar, fdjx fdjxVar) {
        fdvt fdwbVar = fdplVar instanceof fdvt ? (fdvt) fdplVar : null;
        if (fdwbVar == null) {
            fdwbVar = new fdwb(fdplVar, null, 0, 0, 14);
        }
        return fdwbVar.e(fdjxVar);
    }
}
