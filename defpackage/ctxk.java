package defpackage;

import java.io.Closeable;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctxk extends fcyz implements fdat {
    int a;
    final /* synthetic */ ctxr b;
    final /* synthetic */ alqm c;
    final /* synthetic */ aoer d;
    final /* synthetic */ fdau e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ctxk(fcxy fcxyVar, ctxr ctxrVar, alqm alqmVar, aoer aoerVar, fdau fdauVar) {
        super(2, fcxyVar);
        this.b = ctxrVar;
        this.c = alqmVar;
        this.d = aoerVar;
        this.e = fdauVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ctxk) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:49:0x0008 */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b5, code lost:
    
        if (r10.f(r2, r3, r9) != r0) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005c A[Catch: all -> 0x002a, TryCatch #3 {all -> 0x002a, blocks: (B:12:0x001e, B:28:0x006c, B:31:0x0075, B:15:0x0026, B:23:0x0052, B:26:0x005c), top: B:49:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0075 A[Catch: all -> 0x002a, TRY_LEAVE, TryCatch #3 {all -> 0x002a, blocks: (B:12:0x001e, B:28:0x006c, B:31:0x0075, B:15:0x0026, B:23:0x0052, B:26:0x005c), top: B:49:0x0008 }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Closeable closeable;
        Closeable closeable2;
        Closeable closeable3;
        fcyl fcylVar = fcyl.a;
        ?? r1 = this.a;
        try {
            if (r1 == 0) {
                fctl.b(obj);
                eieu eieuVarH = eiiy.h("ChatStarterImpl.startChat");
                try {
                    ctxw ctxwVar = this.b.f;
                    alqm alqmVar = this.c;
                    aoer aoerVar = this.d;
                    fdau fdauVar = this.e;
                    this.f = eieuVarH;
                    this.a = 1;
                    Object objA = ctxwVar.a(alqmVar, aoerVar, fdauVar, this);
                    if (objA != fcylVar) {
                        closeable2 = eieuVarH;
                        obj = objA;
                        closeable3 = closeable2;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                        closeable = closeable3;
                    }
                    return fcylVar;
                } catch (Throwable th) {
                    closeable = eieuVarH;
                    th = th;
                    throw th;
                }
            }
            if (r1 == 1) {
                Closeable closeable4 = (Closeable) this.f;
                fctl.b(obj);
                closeable2 = closeable4;
                closeable3 = closeable2;
                if (!((Boolean) obj).booleanValue()) {
                    ctxr ctxrVar = this.b;
                    alqm alqmVar2 = this.c;
                    aoer aoerVar2 = this.d;
                    this.f = closeable2;
                    this.a = 2;
                    obj = ctxrVar.e(alqmVar2, aoerVar2, this);
                    r1 = closeable2;
                    if (obj != fcylVar) {
                        if (((Boolean) obj).booleanValue()) {
                        }
                    }
                    return fcylVar;
                }
                closeable = closeable3;
            } else if (r1 != 2) {
                closeable = (Closeable) this.f;
                try {
                    fctl.b(obj);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        fczl.a(closeable, th);
                        throw th3;
                    }
                }
            } else {
                Closeable closeable5 = (Closeable) this.f;
                fctl.b(obj);
                r1 = closeable5;
                if (((Boolean) obj).booleanValue()) {
                    ekrw ekrwVarH = ctxr.a.h();
                    ekrwVarH.X(eksq.a, "BugleContacts");
                    ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/startchat/starter/ChatStarterImpl$startChatInternal$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 125, "ChatStarterImpl.kt");
                    alqm alqmVar3 = this.c;
                    ekrdVar.t("Starting 1-1 chat: %s", cqcv.c(alqmVar3));
                    ctxr ctxrVar2 = this.b;
                    ekgb ekgbVarR = ekgb.r(ctxrVar2.m.b(alqmVar3).a);
                    ekgbVarR.getClass();
                    aoer aoerVar3 = this.d;
                    this.f = r1;
                    this.a = 3;
                    closeable3 = r1;
                } else {
                    closeable3 = r1;
                }
                closeable = closeable3;
            }
            fczl.a(closeable, null);
            return fctx.a;
        } catch (Throwable th4) {
            th = th4;
            closeable = r1;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ctxk ctxkVar = new ctxk(fcxyVar, this.b, this.c, this.d, this.e);
        ctxkVar.f = obj;
        return ctxkVar;
    }
}
