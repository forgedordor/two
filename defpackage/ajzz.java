package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.ims.rcsservice.group.GroupInfo;
import j$.time.Instant;
import java.io.Closeable;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ajzz extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    Object f;
    int g;
    final /* synthetic */ akaf h;
    final /* synthetic */ ekgb i;
    final /* synthetic */ boolean j;
    final /* synthetic */ aoer k;
    final /* synthetic */ auib l;
    final /* synthetic */ Uri m;
    final /* synthetic */ String n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ajzz(akaf akafVar, ekgb ekgbVar, boolean z, aoer aoerVar, auib auibVar, Uri uri, String str, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.h = akafVar;
        this.i = ekgbVar;
        this.j = z;
        this.k = aoerVar;
        this.l = auibVar;
        this.m = uri;
        this.n = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ajzz) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:132:? */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01b0, code lost:
    
        if (r1 != r8) goto L83;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x024e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0250 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x017c  */
    /* JADX WARN: Type inference failed for: r0v48, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v33, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v34, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v40 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Instant instantF;
        String strB;
        fdkf fdkfVarC;
        eieu eieuVarH;
        Object objC;
        ?? r1;
        fdkf fdkfVar;
        Uri uri;
        Object objF;
        ekgb ekgbVar;
        String str;
        fdkf fdkfVar2;
        eieu eieuVarH2;
        ConversationIdType conversationIdType;
        Uri uri2;
        Object objC2;
        akaf akafVar;
        akaf akafVar2;
        ConversationIdType conversationIdType2;
        Uri uri3;
        Uri uri4;
        ConversationIdType conversationIdType3;
        Uri uri5;
        ekgb ekgbVar2;
        String str2;
        Throwable th;
        Closeable closeable;
        fcyl fcylVar = fcyl.a;
        int i = this.g;
        if (i == 0) {
            fctl.b(obj);
            akaf akafVar3 = this.h;
            instantF = akafVar3.c.f();
            instantF.getClass();
            strB = ebmh.b();
            if (!((crnp) akafVar3.f.b()).d()) {
                throw new IllegalStateException("Not the default SMS app.");
            }
            ekgb ekgbVar3 = this.i;
            if (ekgbVar3.isEmpty()) {
                throw new IllegalArgumentException("Empty recipients when creating conversation.");
            }
            if (this.j) {
                if (this.k == null) {
                    throw new IllegalArgumentException("Creating an RCS group requires a SelfIdentity.");
                }
                if (ekgbVar3.size() < 2) {
                    throw new IllegalArgumentException("Creating an RCS group requires at least 3 members (2 recipients + creator).");
                }
                if (this.l == null) {
                    throw new IllegalArgumentException("Creating an RCS group requires a TraceId");
                }
            } else if (this.m != null) {
                throw new IllegalArgumentException("groupIcon can be set only for RCS group.");
            }
            if (!akafVar3.h.a() || (uri = this.m) == null) {
                fdkfVarC = null;
            } else {
                aoer aoerVar = this.k;
                auib auibVar = this.l;
                if (aoerVar == null || auibVar == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                fdkfVarC = fdil.c(akafVar3.b, null, new akae(aoerVar, akafVar3, uri, auibVar, null), 3);
            }
            if (!eicg.b(u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieuVarH = eiiy.h("resolveRecipients");
            try {
                eiju eijuVarS = ((anty) akafVar3.e.b()).s(ekgbVar3);
                eijuVarS.getClass();
                this.a = instantF;
                this.b = strB;
                this.c = fdkfVarC;
                this.d = eieuVarH;
                this.g = 1;
                objC = fdxs.c(eijuVarS, this);
                if (objC != fcylVar) {
                    r1 = eieuVarH;
                    fdkfVar = fdkfVarC;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
        if (i == 1) {
            r1 = (Closeable) this.d;
            fdkf fdkfVar3 = (fdkf) this.c;
            strB = (String) this.b;
            instantF = (Instant) this.a;
            try {
                fctl.b(obj);
                fdkfVar = fdkfVar3;
                objC = obj;
                r1 = r1;
            } catch (Throwable th3) {
                th = th3;
                eieuVarH = r1;
                try {
                    throw th;
                } finally {
                }
            }
        } else {
            if (i != 2) {
                try {
                    if (i != 3) {
                        if (i != 4) {
                            ConversationIdType conversationIdType4 = (ConversationIdType) this.a;
                            fctl.b(obj);
                            return conversationIdType4;
                        }
                        closeable = (Closeable) this.b;
                        conversationIdType2 = (ConversationIdType) this.a;
                        fctl.b(obj);
                        fczl.a(closeable, null);
                        return conversationIdType2;
                    }
                    ?? r12 = this.f;
                    ?? r0 = this.e;
                    uri2 = (Uri) this.d;
                    conversationIdType = (ConversationIdType) this.c;
                    ekgbVar = (ekgb) this.b;
                    str = (String) this.a;
                    fctl.b(obj);
                    eieuVarH2 = r12;
                    objC2 = obj;
                    akafVar = r0;
                    Uri uri6 = (Uri) objC2;
                    akafVar2 = akafVar;
                    conversationIdType2 = conversationIdType;
                    uri3 = uri2;
                    uri4 = uri6;
                    if (uri3 == null && uri4 == null) {
                        eksl ekslVar = (eksl) akaf.a.j();
                        ekslVar.X(cqnc.s, conversationIdType2);
                        ekslVar.q("groupIconUri is provided but failed to upload.");
                        eiju eijuVarO = akafVar2.d.O(new BugleConversationId(conversationIdType2), 5);
                        this.a = conversationIdType2;
                        this.b = eieuVarH2;
                        this.c = null;
                        this.d = null;
                        this.e = null;
                        this.f = null;
                        this.g = 4;
                        if (fdxs.c(eijuVarO, this) != fcylVar) {
                            closeable = eieuVarH2;
                            fczl.a(closeable, null);
                            return conversationIdType2;
                        }
                    }
                    fczl.a(eieuVarH2, null);
                    String str3 = str;
                    conversationIdType3 = conversationIdType2;
                    str2 = str3;
                    ekgb ekgbVar4 = ekgbVar;
                    uri5 = uri4;
                    ekgbVar2 = ekgbVar4;
                    GroupInfo groupInfo = new GroupInfo();
                    String str4 = this.n;
                    groupInfo.a(str2);
                    groupInfo.a = str4;
                    akaf akafVar4 = this.h;
                    aoer aoerVar2 = this.k;
                    aoerVar2.getClass();
                    ekgbVar2.getClass();
                    auib auibVar2 = this.l;
                    auibVar2.getClass();
                    this.a = conversationIdType3;
                    this.b = null;
                    this.c = null;
                    this.d = null;
                    this.e = null;
                    this.f = null;
                    this.g = 5;
                    return akafVar4.b(aoerVar2, ekgbVar2, groupInfo, uri5, conversationIdType3, auibVar2, this) != fcylVar ? conversationIdType3 : fcylVar;
                } catch (Throwable th4) {
                    th = th4;
                    eieuVarH2 = 1;
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            ekgb ekgbVar5 = (ekgb) this.c;
            fdkfVar2 = (fdkf) this.b;
            String str5 = (String) this.a;
            fctl.b(obj);
            ekgbVar = ekgbVar5;
            str = str5;
            objF = obj;
            conversationIdType = (ConversationIdType) objF;
            if (!conversationIdType.b()) {
                ((eksl) akaf.a.j()).q("Failed to create the conversation.");
                return conversationIdType;
            }
            if (!this.j) {
                return conversationIdType;
            }
            akaf akafVar5 = this.h;
            if (akafVar5.h.a()) {
                uri2 = this.m;
                if (!eicg.b(u())) {
                    throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                }
                eieuVarH2 = eiiy.h("awaitUploadIcon");
                if (fdkfVar2 != null) {
                    try {
                        this.a = str;
                        this.b = ekgbVar;
                        this.c = conversationIdType;
                        this.d = uri2;
                        this.e = akafVar5;
                        this.f = eieuVarH2;
                        this.g = 3;
                        objC2 = fdkfVar2.c(this);
                        akafVar = akafVar5;
                    } catch (Throwable th5) {
                        th = th5;
                        throw th;
                    }
                } else {
                    akafVar2 = akafVar5;
                    conversationIdType2 = conversationIdType;
                    uri3 = uri2;
                    uri4 = null;
                    if (uri3 == null) {
                    }
                    fczl.a(eieuVarH2, null);
                    String str32 = str;
                    conversationIdType3 = conversationIdType2;
                    str2 = str32;
                    ekgb ekgbVar42 = ekgbVar;
                    uri5 = uri4;
                    ekgbVar2 = ekgbVar42;
                    GroupInfo groupInfo2 = new GroupInfo();
                    String str42 = this.n;
                    groupInfo2.a(str2);
                    groupInfo2.a = str42;
                    akaf akafVar42 = this.h;
                    aoer aoerVar22 = this.k;
                    aoerVar22.getClass();
                    ekgbVar2.getClass();
                    auib auibVar22 = this.l;
                    auibVar22.getClass();
                    this.a = conversationIdType3;
                    this.b = null;
                    this.c = null;
                    this.d = null;
                    this.e = null;
                    this.f = null;
                    this.g = 5;
                    if (akafVar42.b(aoerVar22, ekgbVar2, groupInfo2, uri5, conversationIdType3, auibVar22, this) != fcylVar) {
                    }
                }
            } else {
                ekgbVar2 = ekgbVar;
                str2 = str;
                uri5 = null;
                conversationIdType3 = conversationIdType;
                GroupInfo groupInfo22 = new GroupInfo();
                String str422 = this.n;
                groupInfo22.a(str2);
                groupInfo22.a = str422;
                akaf akafVar422 = this.h;
                aoer aoerVar222 = this.k;
                aoerVar222.getClass();
                ekgbVar2.getClass();
                auib auibVar222 = this.l;
                auibVar222.getClass();
                this.a = conversationIdType3;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = 5;
                if (akafVar422.b(aoerVar222, ekgbVar2, groupInfo22, uri5, conversationIdType3, auibVar222, this) != fcylVar) {
                }
            }
        }
        String str6 = strB;
        ekgb ekgbVar6 = (ekgb) objC;
        fczl.a(r1, null);
        akaf akafVar6 = this.h;
        String str7 = this.n;
        boolean z = this.j;
        Instant instant = instantF;
        aoer aoerVar3 = this.k;
        ekgbVar6.getClass();
        this.a = str6;
        this.b = fdkfVar;
        this.c = ekgbVar6;
        this.d = null;
        this.g = 2;
        objF = akafVar6.f(instant, str7, z, aoerVar3, ekgbVar6, str6, this);
        if (objF != fcylVar) {
            ekgbVar = ekgbVar6;
            str = str6;
            fdkfVar2 = fdkfVar;
            conversationIdType = (ConversationIdType) objF;
            if (!conversationIdType.b()) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ajzz(this.h, this.i, this.j, this.k, this.l, this.m, this.n, fcxyVar);
    }
}
