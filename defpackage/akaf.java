package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.DefaultConversation;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.ims.rcsservice.group.GroupInfo;
import j$.time.Instant;
import j$.util.DesugarCollections;
import j$.util.Optional;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akaf implements akag {
    public static final eksp a = eksp.c("BugleConversation");
    public final fdjx b;
    public final cogw c;
    public final ajvr d;
    public final fcsu e;
    public final fcsu f;
    public final atut g;
    public final ardj h;
    public final cifw i;
    private final fcyh j;
    private final asre k;
    private final avpc l;
    private final fcsu m;
    private final dzuc n;
    private final fcsu o;
    private final fcsu p;
    private final fcsu q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public akaf(fcyh fcyhVar, fdjx fdjxVar, cogw cogwVar, ajvr ajvrVar, fcsu fcsuVar, fcsu fcsuVar2, asre asreVar, avpc avpcVar, fcsu fcsuVar3, dzuc dzucVar, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, atut atutVar, ardj ardjVar, cifw cifwVar) {
        fcyhVar.getClass();
        fdjxVar.getClass();
        cogwVar.getClass();
        ajvrVar.getClass();
        fcsuVar.getClass();
        asreVar.getClass();
        avpcVar.getClass();
        fcsuVar3.getClass();
        dzucVar.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        ardjVar.getClass();
        cifwVar.getClass();
        this.j = fcyhVar;
        this.b = fdjxVar;
        this.c = cogwVar;
        this.d = ajvrVar;
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.k = asreVar;
        this.l = avpcVar;
        this.m = fcsuVar3;
        this.n = dzucVar;
        this.o = fcsuVar4;
        this.p = fcsuVar5;
        this.q = fcsuVar6;
        this.g = atutVar;
        this.h = ardjVar;
        this.i = cifwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.akag
    public final eiju a(aoer aoerVar, ekgb ekgbVar, boolean z, String str, Uri uri, auib auibVar) {
        ekgbVar.getClass();
        return auvw.c(this.b, fcyi.a, fdjz.a, new akaa(this, aoerVar, ekgbVar, z, str, uri, auibVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:101:0x002b */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:105:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:72:0x01da */
    /* JADX DEBUG: Type inference failed for r0v7. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r12v1. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r12v19. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r13v5. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r14v0. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [eieu] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(aoer aoerVar, ekgb ekgbVar, GroupInfo groupInfo, Uri uri, ConversationIdType conversationIdType, auib auibVar, fcxy fcxyVar) throws Throwable {
        ajzx ajzxVar;
        ?? r4;
        Throwable th;
        ConversationIdType conversationIdType2;
        ?? r2;
        eieu eieuVarH;
        ?? r42;
        eieu eieuVar;
        Throwable th2;
        if (fcxyVar instanceof ajzx) {
            ajzx ajzxVar2 = (ajzx) fcxyVar;
            int i = ajzxVar2.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ajzxVar2.d = i - Integer.MIN_VALUE;
                ajzxVar = ajzxVar2;
            } else {
                ajzxVar = new ajzx(this, fcxyVar);
            }
        }
        Object obj = ajzxVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ajzxVar.d;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                if (!eicg.b(ajzxVar.u())) {
                    throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                }
                eieu eieuVarH2 = eiiy.h("createRcsGroupWithChatApi");
                try {
                    asre asreVar = this.k;
                    aucd aucdVar = (aucd) auce.a.createBuilder();
                    aucdVar.getClass();
                    String str = groupInfo.c;
                    str.getClass();
                    aucf.b(str, aucdVar);
                    auibVar.getClass();
                    aucdVar.copyOnWrite();
                    auce auceVar = (auce) aucdVar.instance;
                    auceVar.j = auibVar;
                    auceVar.b |= 64;
                    String str2 = groupInfo.a;
                    String str3 = "";
                    if (str2 == null) {
                        str2 = "";
                    }
                    aucdVar.copyOnWrite();
                    auce auceVar2 = (auce) aucdVar.instance;
                    auceVar2.b |= 2;
                    auceVar2.d = str2;
                    if (this.h.a()) {
                        String string = uri != null ? uri.toString() : null;
                        if (string != null) {
                            str3 = string;
                        }
                        aucdVar.copyOnWrite();
                        auce auceVar3 = (auce) aucdVar.instance;
                        auceVar3.b |= 4;
                        auceVar3.e = str3;
                    }
                    aucf.d((aubq) ((alqm) aoerVar.o().get()).e().get(), aucdVar);
                    DesugarCollections.unmodifiableList(((auce) aucdVar.instance).g).getClass();
                    ArrayList arrayList = new ArrayList(fcva.p(ekgbVar, 10));
                    Iterator it = ekgbVar.iterator();
                    while (it.hasNext()) {
                        arrayList.add((aubq) ((ResolvedRecipient) it.next()).g().e().get());
                    }
                    aucf.e(arrayList, aucdVar);
                    auca aucaVar = (auca) aucb.a.createBuilder();
                    aucaVar.getClass();
                    String str4 = groupInfo.c;
                    str4.getClass();
                    aucc.b(str4, aucaVar);
                    auibVar.getClass();
                    aucaVar.copyOnWrite();
                    aucb aucbVar = (aucb) aucaVar.instance;
                    aucbVar.e = auibVar;
                    aucbVar.b |= 4;
                    aucf.c(aucc.a(aucaVar).toByteString(), aucdVar);
                    eiju eijuVarB = asreVar.b(aucf.a(aucdVar));
                    eijuVarB.getClass();
                    ajzxVar.a = conversationIdType;
                    ajzxVar.e = eieuVarH2;
                    ajzxVar.d = 1;
                    Object objC = fdxs.c(eijuVarB, ajzxVar);
                    if (objC != fcylVar) {
                        obj = objC;
                        conversationIdType2 = conversationIdType;
                        r2 = eieuVarH2;
                    }
                    return fcylVar;
                } catch (Throwable th3) {
                    th = th3;
                    r4 = eieuVarH2;
                    throw th;
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eieuVar = ajzxVar.e;
                r42 = (Closeable) ajzxVar.a;
                try {
                    fctl.b(obj);
                    r42 = r42;
                    fczl.a(eieuVar, null);
                    r2 = r42;
                    fctx fctxVar = fctx.a;
                    fczl.a(r2, null);
                    return fctxVar;
                } catch (Throwable th4) {
                    th = th4;
                    eieuVarH = eieuVar;
                    ajzxVar = r42;
                    th2 = th;
                    try {
                        throw th2;
                    } catch (Throwable th5) {
                        fczl.a(eieuVarH, th2);
                        throw th5;
                    }
                }
            }
            r2 = ajzxVar.e;
            conversationIdType2 = (ConversationIdType) ajzxVar.a;
            try {
                fctl.b(obj);
            } catch (Throwable th6) {
                th = th6;
                ajzxVar = r2;
                th = th;
                r4 = ajzxVar;
                try {
                    throw th;
                } catch (Throwable th7) {
                    fczl.a(r4, th);
                    throw th7;
                }
            }
            aubl aublVar = ((auch) obj).c;
            if (aublVar == null) {
                aublVar = aubl.a;
            }
            aublVar.getClass();
            aubk aubkVar = aubk.OK;
            int i3 = aublVar.c;
            aubk aubkVarB = aubk.b(i3);
            if (aubkVarB == null) {
                aubkVarB = aubk.UNKNOWN_STATUS;
            }
            if (aubkVar != aubkVarB) {
                aubk aubkVar2 = aubk.PENDING;
                aubk aubkVarB2 = aubk.b(i3);
                if (aubkVarB2 == null) {
                    aubkVarB2 = aubk.UNKNOWN_STATUS;
                }
                if (aubkVar2 != aubkVarB2) {
                    eksl ekslVar = (eksl) a.j();
                    ekslVar.X(cqnc.s, conversationIdType2);
                    aubk aubkVarB3 = aubk.b(aublVar.c);
                    if (aubkVarB3 == null) {
                        aubkVarB3 = aubk.UNKNOWN_STATUS;
                    }
                    ekslVar.t("Failed to create RCS group with ChatAPI, disabling the conversation. Status: %s", aubkVarB3);
                    if (!eicg.b(ajzxVar.u())) {
                        throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                    }
                    eieuVarH = eiiy.h("setConversationJoinState");
                    try {
                        eiju eijuVarO = this.d.O(new BugleConversationId(conversationIdType2), 5);
                        ajzxVar.a = r2;
                        ajzxVar.e = eieuVarH;
                        ajzxVar.d = 2;
                        Object objC2 = fdxs.c(eijuVarO, ajzxVar);
                        if (objC2 != fcylVar) {
                            r42 = r2;
                            eieuVar = eieuVarH;
                            obj = objC2;
                            fczl.a(eieuVar, null);
                            r2 = r42;
                        }
                        return fcylVar;
                    } catch (Throwable th8) {
                        th = th8;
                        ajzxVar = r2;
                        th2 = th;
                        throw th2;
                    }
                }
            }
            fctx fctxVar2 = fctx.a;
            fczl.a(r2, null);
            return fctxVar2;
        } catch (Throwable th9) {
            th = th9;
            th = th;
            r4 = ajzxVar;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(aoer aoerVar, ekgb ekgbVar, boolean z, String str, Uri uri, auib auibVar, fcxy fcxyVar) {
        ajzy ajzyVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof ajzy) {
            ajzyVar = (ajzy) fcxyVar;
            int i = ajzyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ajzyVar.c = i - Integer.MIN_VALUE;
            } else {
                ajzyVar = new ajzy(this, fcxyVar);
            }
        }
        Object objA = ajzyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ajzyVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            if (!eicg.b(ajzyVar.u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("getOrCreateConversation");
            try {
                fcyh fcyhVar = this.j;
                ajzz ajzzVar = new ajzz(this, ekgbVar, z, aoerVar, auibVar, uri, str, null);
                ajzyVar.d = eieuVarH;
                ajzyVar.c = 1;
                objA = fdin.a(fcyhVar, ajzzVar, ajzyVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                eieuVar = eieuVarH;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarH;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = ajzyVar.d;
            try {
                fctl.b(objA);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        ConversationIdType conversationIdType = (ConversationIdType) objA;
        fczl.a(eieuVar, null);
        return conversationIdType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(BugleConversationId bugleConversationId, String str, fcxy fcxyVar) throws Throwable {
        akad akadVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof akad) {
            akadVar = (akad) fcxyVar;
            int i = akadVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                akadVar.c = i - Integer.MIN_VALUE;
            } else {
                akadVar = new akad(this, fcxyVar);
            }
        }
        Object obj = akadVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = akadVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = akadVar.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return fctx.a;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(obj);
        if (!eicg.b(akadVar.u())) {
            throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
        }
        eieu eieuVarH = eiiy.h("updateExistingConversation");
        if (str != null) {
            try {
                if (str.length() != 0) {
                    eiju eijuVarR = this.d.R(bugleConversationId, str);
                    akadVar.d = eieuVarH;
                    akadVar.c = 1;
                    if (fdxs.c(eijuVarR, akadVar) == fcylVar) {
                        return fcylVar;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                eieuVar = eieuVarH;
                throw th;
            }
        }
        eieuVar = eieuVarH;
        fczl.a(eieuVar, null);
        return fctx.a;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:189:0x04b2 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:239:0x044d */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:249:0x002a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:255:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:260:0x048b */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:38:0x00cf */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Type inference failed for r11v16. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r12v1. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r12v6. Raw type applied. Possible types: E */
    /* JADX DEBUG: Type inference failed for r3v9. Raw type applied. Possible types: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02c8 A[Catch: all -> 0x0043, TryCatch #7 {all -> 0x0043, blocks: (B:13:0x003d, B:95:0x028a, B:97:0x0296, B:102:0x02b1, B:154:0x03d5, B:158:0x03e0, B:160:0x03f8, B:218:0x04fd, B:219:0x0502, B:110:0x02c4, B:111:0x02c7, B:112:0x02c8, B:113:0x02cd, B:76:0x01e9, B:78:0x01f2, B:80:0x01fa, B:83:0x0209, B:87:0x0221, B:89:0x0245, B:114:0x02ce, B:115:0x02d5, B:118:0x02d9, B:120:0x02ec, B:123:0x0304, B:125:0x0318, B:130:0x0326, B:131:0x0337, B:133:0x033d, B:134:0x034e, B:140:0x0365, B:141:0x0368, B:142:0x0369, B:143:0x036e, B:144:0x036f, B:146:0x037b, B:153:0x03b9, B:224:0x0507, B:225:0x050a, B:226:0x050b, B:227:0x0510, B:98:0x029a, B:100:0x02ac, B:104:0x02b8, B:105:0x02bf, B:121:0x02f0, B:147:0x037f, B:148:0x0390, B:150:0x0396, B:151:0x03ab, B:108:0x02c2, B:138:0x0363, B:222:0x0505), top: B:249:0x002a, inners: #0, #1, #4, #6, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03e0 A[Catch: all -> 0x0043, TRY_ENTER, TryCatch #7 {all -> 0x0043, blocks: (B:13:0x003d, B:95:0x028a, B:97:0x0296, B:102:0x02b1, B:154:0x03d5, B:158:0x03e0, B:160:0x03f8, B:218:0x04fd, B:219:0x0502, B:110:0x02c4, B:111:0x02c7, B:112:0x02c8, B:113:0x02cd, B:76:0x01e9, B:78:0x01f2, B:80:0x01fa, B:83:0x0209, B:87:0x0221, B:89:0x0245, B:114:0x02ce, B:115:0x02d5, B:118:0x02d9, B:120:0x02ec, B:123:0x0304, B:125:0x0318, B:130:0x0326, B:131:0x0337, B:133:0x033d, B:134:0x034e, B:140:0x0365, B:141:0x0368, B:142:0x0369, B:143:0x036e, B:144:0x036f, B:146:0x037b, B:153:0x03b9, B:224:0x0507, B:225:0x050a, B:226:0x050b, B:227:0x0510, B:98:0x029a, B:100:0x02ac, B:104:0x02b8, B:105:0x02bf, B:121:0x02f0, B:147:0x037f, B:148:0x0390, B:150:0x0396, B:151:0x03ab, B:108:0x02c2, B:138:0x0363, B:222:0x0505), top: B:249:0x002a, inners: #0, #1, #4, #6, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x043d A[Catch: all -> 0x00cf, TRY_ENTER, TryCatch #12 {all -> 0x00cf, blocks: (B:187:0x04ac, B:193:0x04b7, B:194:0x04ba, B:178:0x0472, B:180:0x047b, B:182:0x0487, B:195:0x04bb, B:196:0x04c0, B:197:0x04c1, B:207:0x04e8, B:208:0x04eb, B:166:0x0434, B:170:0x043d, B:172:0x0449, B:209:0x04ec, B:210:0x04f1, B:216:0x04f9, B:217:0x04fc, B:36:0x00ca, B:92:0x0279, B:205:0x04e6, B:191:0x04b5, B:214:0x04f7), top: B:249:0x002a, inners: #11, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x047b A[Catch: all -> 0x00cf, TryCatch #12 {all -> 0x00cf, blocks: (B:187:0x04ac, B:193:0x04b7, B:194:0x04ba, B:178:0x0472, B:180:0x047b, B:182:0x0487, B:195:0x04bb, B:196:0x04c0, B:197:0x04c1, B:207:0x04e8, B:208:0x04eb, B:166:0x0434, B:170:0x043d, B:172:0x0449, B:209:0x04ec, B:210:0x04f1, B:216:0x04f9, B:217:0x04fc, B:36:0x00ca, B:92:0x0279, B:205:0x04e6, B:191:0x04b5, B:214:0x04f7), top: B:249:0x002a, inners: #11, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x04c1 A[Catch: all -> 0x00cf, TRY_LEAVE, TryCatch #12 {all -> 0x00cf, blocks: (B:187:0x04ac, B:193:0x04b7, B:194:0x04ba, B:178:0x0472, B:180:0x047b, B:182:0x0487, B:195:0x04bb, B:196:0x04c0, B:197:0x04c1, B:207:0x04e8, B:208:0x04eb, B:166:0x0434, B:170:0x043d, B:172:0x0449, B:209:0x04ec, B:210:0x04f1, B:216:0x04f9, B:217:0x04fc, B:36:0x00ca, B:92:0x0279, B:205:0x04e6, B:191:0x04b5, B:214:0x04f7), top: B:249:0x002a, inners: #11, #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e9 A[Catch: all -> 0x0043, TRY_ENTER, TryCatch #7 {all -> 0x0043, blocks: (B:13:0x003d, B:95:0x028a, B:97:0x0296, B:102:0x02b1, B:154:0x03d5, B:158:0x03e0, B:160:0x03f8, B:218:0x04fd, B:219:0x0502, B:110:0x02c4, B:111:0x02c7, B:112:0x02c8, B:113:0x02cd, B:76:0x01e9, B:78:0x01f2, B:80:0x01fa, B:83:0x0209, B:87:0x0221, B:89:0x0245, B:114:0x02ce, B:115:0x02d5, B:118:0x02d9, B:120:0x02ec, B:123:0x0304, B:125:0x0318, B:130:0x0326, B:131:0x0337, B:133:0x033d, B:134:0x034e, B:140:0x0365, B:141:0x0368, B:142:0x0369, B:143:0x036e, B:144:0x036f, B:146:0x037b, B:153:0x03b9, B:224:0x0507, B:225:0x050a, B:226:0x050b, B:227:0x0510, B:98:0x029a, B:100:0x02ac, B:104:0x02b8, B:105:0x02bf, B:121:0x02f0, B:147:0x037f, B:148:0x0390, B:150:0x0396, B:151:0x03ab, B:108:0x02c2, B:138:0x0363, B:222:0x0505), top: B:249:0x002a, inners: #0, #1, #4, #6, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01f2 A[Catch: all -> 0x0043, TryCatch #7 {all -> 0x0043, blocks: (B:13:0x003d, B:95:0x028a, B:97:0x0296, B:102:0x02b1, B:154:0x03d5, B:158:0x03e0, B:160:0x03f8, B:218:0x04fd, B:219:0x0502, B:110:0x02c4, B:111:0x02c7, B:112:0x02c8, B:113:0x02cd, B:76:0x01e9, B:78:0x01f2, B:80:0x01fa, B:83:0x0209, B:87:0x0221, B:89:0x0245, B:114:0x02ce, B:115:0x02d5, B:118:0x02d9, B:120:0x02ec, B:123:0x0304, B:125:0x0318, B:130:0x0326, B:131:0x0337, B:133:0x033d, B:134:0x034e, B:140:0x0365, B:141:0x0368, B:142:0x0369, B:143:0x036e, B:144:0x036f, B:146:0x037b, B:153:0x03b9, B:224:0x0507, B:225:0x050a, B:226:0x050b, B:227:0x0510, B:98:0x029a, B:100:0x02ac, B:104:0x02b8, B:105:0x02bf, B:121:0x02f0, B:147:0x037f, B:148:0x0390, B:150:0x0396, B:151:0x03ab, B:108:0x02c2, B:138:0x0363, B:222:0x0505), top: B:249:0x002a, inners: #0, #1, #4, #6, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0296 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #7 {all -> 0x0043, blocks: (B:13:0x003d, B:95:0x028a, B:97:0x0296, B:102:0x02b1, B:154:0x03d5, B:158:0x03e0, B:160:0x03f8, B:218:0x04fd, B:219:0x0502, B:110:0x02c4, B:111:0x02c7, B:112:0x02c8, B:113:0x02cd, B:76:0x01e9, B:78:0x01f2, B:80:0x01fa, B:83:0x0209, B:87:0x0221, B:89:0x0245, B:114:0x02ce, B:115:0x02d5, B:118:0x02d9, B:120:0x02ec, B:123:0x0304, B:125:0x0318, B:130:0x0326, B:131:0x0337, B:133:0x033d, B:134:0x034e, B:140:0x0365, B:141:0x0368, B:142:0x0369, B:143:0x036e, B:144:0x036f, B:146:0x037b, B:153:0x03b9, B:224:0x0507, B:225:0x050a, B:226:0x050b, B:227:0x0510, B:98:0x029a, B:100:0x02ac, B:104:0x02b8, B:105:0x02bf, B:121:0x02f0, B:147:0x037f, B:148:0x0390, B:150:0x0396, B:151:0x03ab, B:108:0x02c2, B:138:0x0363, B:222:0x0505), top: B:249:0x002a, inners: #0, #1, #4, #6, #8, #9 }] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v14, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r17v0, types: [akaf] */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v33, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r4v5, types: [eieu, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v26, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29, types: [java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v31, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v40 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v44 */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference failed for: r8v48 */
    /* JADX WARN: Type inference failed for: r8v49 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Instant instant, String str, boolean z, aoer aoerVar, ekgb ekgbVar, String str2, fcxy fcxyVar) throws Throwable {
        akab akabVar;
        ?? r8;
        Throwable th;
        Closeable closeable;
        int i;
        Optional optionalE;
        String str3;
        aoer aoerVar2;
        baqz baqzVar;
        Instant instant2;
        ekgb ekgbVar2;
        int i2;
        String str4;
        int i3;
        ?? r14;
        baqz baqzVar2;
        Optional optionalO;
        alqm alqmVar;
        ConversationIdType conversationIdType;
        int i4;
        cicq cicqVarW;
        int i5;
        cicq cicqVar;
        String str5;
        Instant instant3;
        ekgb ekgbVar3;
        ?? r82;
        awnf awnfVar;
        int i6;
        cicq cicqVar2;
        ?? r2;
        BugleConversation bugleConversationL;
        eieu eieuVarH;
        ?? r22;
        Instant instant4;
        String str6;
        Closeable closeableH;
        BugleConversation bugleConversation;
        ConversationIdType conversationIdType2;
        Closeable closeable2;
        Throwable th2;
        Boolean bool;
        Throwable th3;
        ConversationIdType conversationIdType3;
        Closeable closeable3;
        Closeable closeableH2;
        Throwable th4;
        Throwable th5;
        Throwable th6;
        int i7;
        boolean z2 = z;
        aoer aoerVar3 = aoerVar;
        if (!(fcxyVar instanceof akab) || (r8 = (i7 = (akabVar = (akab) fcxyVar).m) & Integer.MIN_VALUE) == 0) {
            akabVar = new akab(this, fcxyVar);
        } else {
            akabVar.m = i7 - Integer.MIN_VALUE;
        }
        Object objC = akabVar.k;
        fcyl fcylVar = fcyl.a;
        try {
            try {
                switch (akabVar.m) {
                    case 0:
                        fctl.b(objC);
                        if (!eicg.b(akabVar.u())) {
                            throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                        }
                        ?? H = eiiy.h("getOrCreateConversationInternal");
                        try {
                            i = ekgbVar.size() == 1 ? 1 : 0;
                            int i8 = true != z2 ? 0 : 8;
                            optionalE = (aoerVar3 == null || (optionalO = aoerVar3.o()) == null || (alqmVar = (alqm) fdct.b(optionalO)) == null) ? null : alqmVar.e();
                            baqz baqzVarZ = bara.z();
                            ArrayList arrayList = new ArrayList(fcva.p(ekgbVar, 10));
                            Iterator it = ekgbVar.iterator();
                            while (it.hasNext()) {
                                ResolvedRecipient resolvedRecipient = (ResolvedRecipient) it.next();
                                resolvedRecipient.getClass();
                                arrayList.add(((anug) resolvedRecipient).n());
                            }
                            baqzVarZ.p(arrayList);
                            baqzVarZ.x(new cnqj());
                            baqzVarZ.m(i8);
                            ((bake) baqzVarZ).b = Optional.ofNullable(str);
                            baqzVarZ.k(false);
                            baqzVarZ.l(false);
                            if (i != 0) {
                                eiju eijuVarR = ((ResolvedRecipient) ekgbVar.get(0)).r();
                                eijuVarR.getClass();
                                akabVar.a = instant;
                                akabVar.b = str;
                                akabVar.c = aoerVar3;
                                akabVar.d = ekgbVar;
                                str3 = str2;
                                akabVar.e = str3;
                                akabVar.f = H;
                                akabVar.g = optionalE;
                                akabVar.n = (bake) baqzVarZ;
                                akabVar.h = z2;
                                akabVar.i = 1;
                                akabVar.j = i8;
                                akabVar.m = 1;
                                Object objC2 = fdxs.c(eijuVarR, akabVar);
                                if (objC2 != fcylVar) {
                                    objC = objC2;
                                    i3 = i8;
                                    str4 = str;
                                    r14 = H;
                                    ekgbVar2 = ekgbVar;
                                    baqzVar2 = baqzVarZ;
                                    instant2 = instant;
                                    aoerVar2 = aoerVar;
                                    baqzVar2.j((awjl) objC);
                                    baqzVar = baqzVar2;
                                    i2 = i3;
                                    aoerVar3 = r14;
                                    if (aoerVar2 != null) {
                                        baqzVar.u(aoerVar2.h());
                                    }
                                    baqzVar.i(Optional.ofNullable(optionalE != null ? (aubq) fdct.b(optionalE) : null));
                                    final bara baraVarY = baqzVar.y();
                                    if (!z2) {
                                        int i9 = 1;
                                        if (i != 0) {
                                            ResolvedRecipient resolvedRecipient2 = (ResolvedRecipient) ekgbVar2.get(0);
                                            if (!eicg.b(akabVar.u())) {
                                                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                                            }
                                            eieu eieuVarH2 = eiiy.h("findOrCreate1to1ConversationSync");
                                            try {
                                                ConversationIdType conversationIdTypeC = this.l.a(resolvedRecipient2.g(), new fcsu() { // from class: ajzv
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.fcsu
                                                    public final Object b() {
                                                        eksp ekspVar = akaf.a;
                                                        return baraVarY;
                                                    }
                                                }).C();
                                                fczl.a(eieuVarH2, null);
                                                conversationIdTypeC.getClass();
                                                if (!((aqbh) this.p.b()).a() || !resolvedRecipient2.g().B()) {
                                                    i9 = 0;
                                                }
                                                if (i9 != 0) {
                                                    ekrw ekrwVarN = a.n();
                                                    ekrwVarN.X(cqnc.s, conversationIdTypeC);
                                                    ekrwVarN.q("Created an eSOS satellite conversation.");
                                                } else if (resolvedRecipient2.D()) {
                                                    ekrw ekrwVarN2 = a.n();
                                                    ekrwVarN2.X(cqnc.s, conversationIdTypeC);
                                                    ekrwVarN2.q("Created an RBM bot conversation.");
                                                } else {
                                                    ekrw ekrwVarN3 = a.n();
                                                    ekrwVarN3.X(cqnc.s, conversationIdTypeC);
                                                    ekrwVarN3.q("Created a 1:1 conversation.");
                                                }
                                                conversationIdType = conversationIdTypeC;
                                                i4 = i9;
                                                r2 = aoerVar3;
                                            } finally {
                                                try {
                                                    throw th;
                                                } finally {
                                                }
                                            }
                                        } else {
                                            if (!eicg.b(akabVar.u())) {
                                                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                                            }
                                            eieu eieuVarH3 = eiiy.h("findOrCreateConversationSync");
                                            try {
                                                avpc avpcVar = this.l;
                                                ArrayList arrayList2 = new ArrayList(fcva.p(ekgbVar2, 10));
                                                Iterator it2 = ekgbVar2.iterator();
                                                while (it2.hasNext()) {
                                                    String strL = ((ResolvedRecipient) it2.next()).g().l();
                                                    strL.getClass();
                                                    arrayList2.add(strL);
                                                }
                                                bojh bojhVarD = avpcVar.d(ekfv.a(arrayList2), new fcsu() { // from class: ajzw
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.fcsu
                                                    public final Object b() {
                                                        eksp ekspVar = akaf.a;
                                                        return baraVarY;
                                                    }
                                                });
                                                fczl.a(eieuVarH3, null);
                                                ConversationIdType conversationIdTypeC2 = bojhVarD.C();
                                                conversationIdTypeC2.getClass();
                                                ekrw ekrwVarN4 = a.n();
                                                ekrwVarN4.X(cqnc.s, conversationIdTypeC2);
                                                ekrwVarN4.q("Created an xMS group conversation.");
                                                conversationIdType = conversationIdTypeC2;
                                                i4 = 0;
                                                r2 = aoerVar3;
                                            } finally {
                                                try {
                                                    throw th;
                                                } finally {
                                                }
                                            }
                                        }
                                        if (!conversationIdType.b()) {
                                        }
                                    } else {
                                        if (str3 == null) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        cicqVarW = cicr.w();
                                        cicqVarW.q(true);
                                        cicqVarW.u(str3);
                                        cicqVarW.r(((bakf) baraVarY).e);
                                        cicqVarW.n(str4 == null ? "" : str4);
                                        cicqVarW.j(true);
                                        cicqVarW.p(false);
                                        cicqVarW.v(i2);
                                        cicqVarW.w(emaf.GET_OR_CREATE_CONVERSATION_ACTION);
                                        cicqVarW.l(optionalE);
                                        if (((aqnw) this.q.b()).a()) {
                                            fcsu fcsuVar = this.o;
                                            awnf awnfVar2 = (awnf) fcsuVar.b();
                                            awnf awnfVar3 = (awnf) fcsuVar.b();
                                            akabVar.a = instant2;
                                            akabVar.b = str4;
                                            akabVar.c = ekgbVar2;
                                            akabVar.d = aoerVar3;
                                            akabVar.e = cicqVarW;
                                            akabVar.f = cicqVarW;
                                            akabVar.g = awnfVar2;
                                            akabVar.n = null;
                                            akabVar.i = 0;
                                            akabVar.m = 2;
                                            Object objM = awnfVar3.m(str3, akabVar);
                                            if (objM != fcylVar) {
                                                cicqVar = cicqVarW;
                                                str5 = str4;
                                                instant3 = instant2;
                                                ekgbVar3 = ekgbVar2;
                                                r82 = aoerVar3;
                                                awnfVar = awnfVar2;
                                                i6 = 0;
                                                objC = objM;
                                                cicqVar2 = cicqVar;
                                                cicqVar2.m(awnfVar.a((awpx) objC));
                                                i5 = i6;
                                                cicqVarW = cicqVar;
                                                aoerVar3 = r82;
                                                ekgbVar2 = ekgbVar3;
                                                str4 = str5;
                                                instant2 = instant3;
                                                if (!eicg.b(akabVar.u())) {
                                                    throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                                                }
                                                eieu eieuVarH4 = eiiy.h("getConversationIdAndThreadId");
                                                try {
                                                    cpeb cpebVarC = ((cicm) this.m.b()).c(cicqVarW.D());
                                                    if (cpebVarC == null) {
                                                        throw new IllegalStateException("Required value was null.");
                                                    }
                                                    ConversationIdType conversationIdTypeA = cpebVarC.a();
                                                    fczl.a(eieuVarH4, null);
                                                    conversationIdType = conversationIdTypeA;
                                                    i4 = i5;
                                                    r2 = aoerVar3;
                                                    if (!conversationIdType.b()) {
                                                        fczl.a(r2, null);
                                                        return conversationIdType;
                                                    }
                                                    bugleConversationL = this.d.L(new BugleConversationId(conversationIdType), false);
                                                    if (!eicg.b(akabVar.u())) {
                                                        throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                                                    }
                                                    eieuVarH = eiiy.h("setAllRecipientsForConversation");
                                                    try {
                                                        eiju eijuVarU = ((anty) this.e.b()).u(((DefaultConversation) bugleConversationL).a, ekgbVar2);
                                                        akabVar.a = instant2;
                                                        akabVar.b = str4;
                                                        akabVar.c = r2;
                                                        akabVar.d = conversationIdType;
                                                        akabVar.e = bugleConversationL;
                                                        akabVar.f = eieuVarH;
                                                        akabVar.g = null;
                                                        akabVar.n = null;
                                                        akabVar.i = i4;
                                                        akabVar.m = 3;
                                                        Object objC3 = fdxs.c(eijuVarU, akabVar);
                                                        if (objC3 != fcylVar) {
                                                            String str7 = str4;
                                                            r8 = r2;
                                                            r22 = eieuVarH;
                                                            objC = objC3;
                                                            instant4 = instant2;
                                                            str6 = str7;
                                                            fczl.a(r22, null);
                                                            if (i4 == 0) {
                                                                fczl.a(r8, null);
                                                                return conversationIdType;
                                                            }
                                                            if (!eicg.b(akabVar.u())) {
                                                                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                                                            }
                                                            closeableH = eiiy.h("isEmptyConversation");
                                                            try {
                                                                eiju eijuVarY = bugleConversationL.m().y();
                                                                eijuVarY.getClass();
                                                                akabVar.a = instant4;
                                                                akabVar.b = str6;
                                                                akabVar.c = r8;
                                                                akabVar.d = conversationIdType;
                                                                akabVar.e = bugleConversationL;
                                                                akabVar.f = closeableH;
                                                                akabVar.m = 4;
                                                                objC = fdxs.c(eijuVarY, akabVar);
                                                                if (objC != fcylVar) {
                                                                    bugleConversation = bugleConversationL;
                                                                    conversationIdType2 = conversationIdType;
                                                                    r8 = r8;
                                                                    bool = (Boolean) objC;
                                                                    fczl.a(closeableH, null);
                                                                    if (bool.booleanValue()) {
                                                                        BugleConversationId bugleConversationIdL = bugleConversation.l();
                                                                        akabVar.a = r8;
                                                                        akabVar.b = conversationIdType2;
                                                                        th3 = null;
                                                                        akabVar.c = null;
                                                                        akabVar.d = null;
                                                                        akabVar.e = null;
                                                                        akabVar.f = null;
                                                                        akabVar.m = 6;
                                                                        if (d(bugleConversationIdL, str6, akabVar) != fcylVar) {
                                                                            conversationIdType3 = conversationIdType2;
                                                                            closeable3 = r8;
                                                                            fczl.a(closeable3, th3);
                                                                            return conversationIdType3;
                                                                        }
                                                                    } else {
                                                                        if (!eicg.b(akabVar.u())) {
                                                                            throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                                                                        }
                                                                        closeableH2 = eiiy.h("insertTombstoneForEmptyConversation");
                                                                        try {
                                                                            eiju eijuVarY2 = bugleConversation.m().Y(instant4);
                                                                            akabVar.a = r8;
                                                                            akabVar.b = conversationIdType2;
                                                                            akabVar.c = closeableH2;
                                                                            th4 = null;
                                                                            akabVar.d = null;
                                                                            akabVar.e = null;
                                                                            akabVar.f = null;
                                                                            akabVar.m = 5;
                                                                            objC = fdxs.c(eijuVarY2, akabVar);
                                                                            if (objC != fcylVar) {
                                                                                conversationIdType3 = conversationIdType2;
                                                                                r8 = r8;
                                                                                fczl.a(closeableH2, th4);
                                                                                closeable3 = r8;
                                                                                th3 = null;
                                                                                fczl.a(closeable3, th3);
                                                                                return conversationIdType3;
                                                                            }
                                                                        } catch (Throwable th7) {
                                                                            th5 = th7;
                                                                            Closeable closeable4 = closeableH2;
                                                                            th6 = th5;
                                                                            try {
                                                                                throw th6;
                                                                            } catch (Throwable th8) {
                                                                                fczl.a(closeable4, th6);
                                                                                throw th8;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Throwable th9) {
                                                                th2 = th9;
                                                                closeable2 = closeableH;
                                                                r8 = r8;
                                                                try {
                                                                    throw th2;
                                                                } finally {
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th10) {
                                                        th = th10;
                                                        r8 = r2;
                                                        try {
                                                            throw th;
                                                        } finally {
                                                        }
                                                    }
                                                } finally {
                                                }
                                            }
                                        } else {
                                            i5 = 0;
                                            aoerVar3 = aoerVar3;
                                            if (!eicg.b(akabVar.u())) {
                                            }
                                        }
                                    }
                                }
                                return fcylVar;
                            }
                            str3 = str2;
                            aoerVar2 = aoerVar;
                            aoerVar3 = H;
                            baqzVar = baqzVarZ;
                            instant2 = instant;
                            ekgbVar2 = ekgbVar;
                            i2 = i8;
                            str4 = str;
                            if (aoerVar2 != null) {
                            }
                            baqzVar.i(Optional.ofNullable(optionalE != null ? (aubq) fdct.b(optionalE) : null));
                            final bara baraVarY2 = baqzVar.y();
                            if (!z2) {
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            closeable = H;
                            try {
                                throw th;
                            } catch (Throwable th12) {
                                fczl.a(closeable, th);
                                throw th12;
                            }
                        }
                        break;
                    case 1:
                        int i10 = akabVar.j;
                        int i11 = akabVar.i;
                        boolean z3 = akabVar.h;
                        bake bakeVar = akabVar.n;
                        optionalE = (Optional) akabVar.g;
                        r14 = (Closeable) akabVar.f;
                        str3 = (String) akabVar.e;
                        ekgbVar2 = (ekgb) akabVar.d;
                        aoerVar2 = (aoer) akabVar.c;
                        str4 = (String) akabVar.b;
                        instant2 = (Instant) akabVar.a;
                        try {
                            fctl.b(objC);
                            i3 = i10;
                            z2 = z3;
                            baqzVar2 = bakeVar;
                            i = i11;
                            baqzVar2.j((awjl) objC);
                            baqzVar = baqzVar2;
                            i2 = i3;
                            aoerVar3 = r14;
                            if (aoerVar2 != null) {
                            }
                            baqzVar.i(Optional.ofNullable(optionalE != null ? (aubq) fdct.b(optionalE) : null));
                            final bara baraVarY22 = baqzVar.y();
                            if (!z2) {
                            }
                        } catch (Throwable th13) {
                            th = th13;
                            closeable = r14;
                            throw th;
                        }
                        break;
                    case 2:
                        i6 = akabVar.i;
                        awnfVar = (awnf) akabVar.g;
                        cicqVar2 = (cicq) akabVar.f;
                        cicqVar = (cicq) akabVar.e;
                        r82 = (Closeable) akabVar.d;
                        ekgbVar3 = (ekgb) akabVar.c;
                        str5 = (String) akabVar.b;
                        instant3 = (Instant) akabVar.a;
                        fctl.b(objC);
                        cicqVar2.m(awnfVar.a((awpx) objC));
                        i5 = i6;
                        cicqVarW = cicqVar;
                        aoerVar3 = r82;
                        ekgbVar2 = ekgbVar3;
                        str4 = str5;
                        instant2 = instant3;
                        if (!eicg.b(akabVar.u())) {
                        }
                        break;
                    case 3:
                        i4 = akabVar.i;
                        r22 = (Closeable) akabVar.f;
                        bugleConversationL = (BugleConversation) akabVar.e;
                        conversationIdType = (ConversationIdType) akabVar.d;
                        r8 = (Closeable) akabVar.c;
                        str6 = (String) akabVar.b;
                        instant4 = (Instant) akabVar.a;
                        try {
                            fctl.b(objC);
                            r22 = r22;
                            r8 = r8;
                            fczl.a(r22, null);
                            if (i4 == 0) {
                            }
                        } catch (Throwable th14) {
                            th = th14;
                            eieuVarH = r22;
                            r8 = r8;
                            throw th;
                        }
                        break;
                    case 4:
                        closeableH = (Closeable) akabVar.f;
                        bugleConversation = (BugleConversation) akabVar.e;
                        conversationIdType2 = (ConversationIdType) akabVar.d;
                        Closeable closeable5 = (Closeable) akabVar.c;
                        String str8 = (String) akabVar.b;
                        Instant instant5 = (Instant) akabVar.a;
                        try {
                            fctl.b(objC);
                            instant4 = instant5;
                            str6 = str8;
                            r8 = closeable5;
                            bool = (Boolean) objC;
                            fczl.a(closeableH, null);
                            if (bool.booleanValue()) {
                            }
                            return fcylVar;
                        } catch (Throwable th15) {
                            th2 = th15;
                            closeable2 = closeableH;
                            r8 = closeable5;
                            throw th2;
                        }
                    case 5:
                        closeableH2 = (Closeable) akabVar.c;
                        conversationIdType3 = (ConversationIdType) akabVar.b;
                        Closeable closeable6 = (Closeable) akabVar.a;
                        try {
                            fctl.b(objC);
                            r8 = closeable6;
                            th4 = null;
                            fczl.a(closeableH2, th4);
                            closeable3 = r8;
                            th3 = null;
                            fczl.a(closeable3, th3);
                            return conversationIdType3;
                        } catch (Throwable th16) {
                            th5 = th16;
                            r8 = closeable6;
                            Closeable closeable42 = closeableH2;
                            th6 = th5;
                            throw th6;
                        }
                    case 6:
                        conversationIdType3 = (ConversationIdType) akabVar.b;
                        closeable3 = (Closeable) akabVar.a;
                        fctl.b(objC);
                        th3 = null;
                        fczl.a(closeable3, th3);
                        return conversationIdType3;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th17) {
                th = th17;
                r8 = aoerVar3;
                th = th;
                closeable = r8;
                throw th;
            }
        } catch (Throwable th18) {
            th = th18;
            th = th;
            closeable = r8;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Instant instant, String str, boolean z, aoer aoerVar, ekgb ekgbVar, String str2, fcxy fcxyVar) {
        akac akacVar;
        Throwable th;
        dzub dzubVar;
        if (fcxyVar instanceof akac) {
            akacVar = (akac) fcxyVar;
            int i = akacVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                akacVar.c = i - Integer.MIN_VALUE;
            } else {
                akacVar = new akac(this, fcxyVar);
            }
        }
        akac akacVar2 = akacVar;
        Object objE = akacVar2.a;
        Object obj = fcyl.a;
        int i2 = akacVar2.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dzubVar = akacVar2.d;
            try {
                fctl.b(objE);
                this.n.f(dzubVar, new dzfh("GetOrCreateConversationAction#getOrCreateConversation"), null, dzua.UNKNOWN);
                return objE;
            } catch (Throwable th2) {
                th = th2;
                this.n.f(dzubVar, new dzfh("GetOrCreateConversationAction#getOrCreateConversation"), null, dzua.UNKNOWN);
                throw th;
            }
        }
        fctl.b(objE);
        dzub dzubVarD = this.n.d();
        try {
            akacVar2.d = dzubVarD;
            akacVar2.c = 1;
            objE = e(instant, str, z, aoerVar, ekgbVar, str2, akacVar2);
            if (objE == obj) {
                return obj;
            }
            dzubVar = dzubVarD;
            this.n.f(dzubVar, new dzfh("GetOrCreateConversationAction#getOrCreateConversation"), null, dzua.UNKNOWN);
            return objE;
        } catch (Throwable th3) {
            th = th3;
            dzubVar = dzubVarD;
            this.n.f(dzubVar, new dzfh("GetOrCreateConversationAction#getOrCreateConversation"), null, dzua.UNKNOWN);
            throw th;
        }
    }
}
