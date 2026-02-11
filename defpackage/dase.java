package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.gms.wearable.PutDataRequest;
import java.io.Closeable;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dase extends fcyz implements fdat {
    int a;
    final /* synthetic */ ConversationIdType b;
    final /* synthetic */ dasi c;
    Object d;
    Object e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dase(fcxy fcxyVar, ConversationIdType conversationIdType, dasi dasiVar) {
        super(2, fcxyVar);
        this.b = conversationIdType;
        this.c = dasiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dase) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:13:0x002d */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:47:0x00ee */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:49:0x00f1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:51:0x00f3 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:78:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00de  */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r1v0, types: [fcyl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.io.Closeable] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        cbcw cbcwVarM;
        eieu eieuVarH;
        deoj deojVarB;
        Throwable th;
        ?? r0;
        eieu eieuVar;
        deoj deojVar;
        eieu eieuVarH2;
        Throwable th2;
        Closeable closeable;
        Object objL;
        Closeable closeable2;
        ?? r1 = fcyl.a;
        int i = this.a;
        try {
            try {
                try {
                    try {
                        if (i == 0) {
                            fctl.b(obj);
                            eieuVarH = eiiy.h("SyncConversationDataToWearableHandler#notifyConversationDeleted");
                            try {
                                ConversationIdType conversationIdType = this.b;
                                deojVarB = deoj.b("/bugle/rpc/conversation_deleted/" + conversationIdType.a());
                                try {
                                    ekrw ekrwVarO = dasi.a.o();
                                    ekrwVarO.X(cqnc.S, "SyncConversationDataToWearableHandler");
                                    ekrwVarO.X(cqnc.s, conversationIdType);
                                    ekrwVarO.q("Syncing conversation deletion to data client.");
                                    if (((Boolean) ctan.b.e()).booleanValue()) {
                                        eieu eieuVarH3 = eiiy.h("SyncConversationDataToWearableHandler#deleteDataItemsForConversationId");
                                        try {
                                            defn defnVarA = this.c.b.a(deojVarB.a());
                                            this.f = eieuVarH;
                                            this.d = deojVarB;
                                            this.e = eieuVarH3;
                                            this.a = 1;
                                            Object objL2 = dasi.l(defnVarA, this);
                                            if (objL2 != r1) {
                                                eieuVar = eieuVarH;
                                                obj = objL2;
                                                deojVar = deojVarB;
                                                r0 = eieuVarH3;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            r0 = eieuVarH3;
                                            throw th;
                                        }
                                    } else {
                                        eieuVarH2 = eiiy.h("SyncConversationDataToWearableHandler#putDataItemForDeletedConversationId");
                                        PutDataRequest putDataRequestC = deojVarB.c();
                                        putDataRequestC.e();
                                        defn defnVarE = this.c.b.e(putDataRequestC);
                                        this.f = eieuVarH;
                                        this.d = eieuVarH2;
                                        this.e = null;
                                        this.a = 2;
                                        objL = dasi.l(defnVarE, this);
                                        if (objL != r1) {
                                            closeable2 = eieuVarH;
                                            obj = objL;
                                            closeable = eieuVarH2;
                                            fczl.a(closeable, null);
                                            cbcw cbcwVarI = cbcw.i();
                                            fczl.a(closeable2, null);
                                            return cbcwVarI;
                                        }
                                    }
                                    return r1;
                                } catch (dcff e) {
                                    r1 = eieuVarH;
                                    e = e;
                                    eksl ekslVar = (eksl) ((eksl) dasi.a.j()).g(e);
                                    ekslVar.X(cqnc.S, "SyncConversationDataToWearableHandler");
                                    ekslVar.X(cqnc.s, this.b);
                                    ekslVar.D("Failed to sync conversation deletion to data client with ApiException[status=%s, connectionResult=%s]", new dziu(ctah.a(e.a())), new dziu(ctag.a(e)));
                                    cbcwVarM = cbcw.k();
                                    fczl.a(r1, null);
                                    return cbcwVarM;
                                } catch (Exception e2) {
                                    r1 = eieuVarH;
                                    e = e2;
                                    eksl ekslVar2 = (eksl) ((eksl) dasi.a.j()).g(e);
                                    ekslVar2.X(cqnc.S, "SyncConversationDataToWearableHandler");
                                    ekslVar2.X(cqnc.s, this.b);
                                    ekslVar2.q("Failed to sync conversation deletion to data client.");
                                    cbcwVarM = cbcw.m();
                                    fczl.a(r1, null);
                                    return cbcwVarM;
                                }
                            } catch (Throwable th4) {
                                r1 = eieuVarH;
                                th = th4;
                                try {
                                    throw th;
                                } catch (Throwable th5) {
                                    fczl.a(r1, th);
                                    throw th5;
                                }
                            }
                        }
                        if (i != 1) {
                            closeable = (Closeable) this.d;
                            closeable2 = (Closeable) this.f;
                            try {
                                fctl.b(obj);
                                fczl.a(closeable, null);
                                cbcw cbcwVarI2 = cbcw.i();
                                fczl.a(closeable2, null);
                                return cbcwVarI2;
                            } catch (Throwable th6) {
                                th2 = th6;
                                try {
                                    throw th2;
                                } finally {
                                }
                            }
                        }
                        r0 = this.e;
                        deojVar = (deoj) this.d;
                        ?? r3 = (Closeable) this.f;
                        try {
                            fctl.b(obj);
                            r0 = r0;
                            eieuVar = r3;
                        } catch (Throwable th7) {
                            th = th7;
                            try {
                                throw th;
                            } finally {
                            }
                        }
                        PutDataRequest putDataRequestC2 = deojVarB.c();
                        putDataRequestC2.e();
                        defn defnVarE2 = this.c.b.e(putDataRequestC2);
                        this.f = eieuVarH;
                        this.d = eieuVarH2;
                        this.e = null;
                        this.a = 2;
                        objL = dasi.l(defnVarE2, this);
                        if (objL != r1) {
                        }
                        return r1;
                    } catch (Throwable th8) {
                        th2 = th8;
                        closeable = eieuVarH2;
                        throw th2;
                    }
                    fczl.a(r0, null);
                    deojVarB = deojVar;
                    eieuVarH = eieuVar;
                    eieuVarH2 = eiiy.h("SyncConversationDataToWearableHandler#putDataItemForDeletedConversationId");
                } catch (Throwable th9) {
                    th = th9;
                }
            } catch (dcff e3) {
                e = e3;
            } catch (Exception e4) {
                e = e4;
            }
        } catch (dcff e5) {
            e = e5;
            r1 = 1;
        } catch (Exception e6) {
            e = e6;
            r1 = 1;
        } catch (Throwable th10) {
            th = th10;
            r1 = 1;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dase daseVar = new dase(fcxyVar, this.b, this.c);
        daseVar.f = obj;
        return daseVar;
    }
}
