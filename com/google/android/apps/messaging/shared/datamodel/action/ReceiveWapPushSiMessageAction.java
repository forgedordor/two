package com.google.android.apps.messaging.shared.datamodel.action;

import android.content.ContentUris;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.Telephony;
import android.text.TextUtils;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.action.ReceiveWapPushSiMessageAction;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import defpackage.ajhd;
import defpackage.alrj;
import defpackage.avos;
import defpackage.avpc;
import defpackage.axcy;
import defpackage.axkf;
import defpackage.axtl;
import defpackage.aydm;
import defpackage.aymo;
import defpackage.ayou;
import defpackage.ayqb;
import defpackage.ayqd;
import defpackage.bahv;
import defpackage.baqy;
import defpackage.bara;
import defpackage.barn;
import defpackage.baxe;
import defpackage.bbbd;
import defpackage.bbdl;
import defpackage.bbfn;
import defpackage.brdr;
import defpackage.brvq;
import defpackage.bvdk;
import defpackage.bveg;
import defpackage.cauu;
import defpackage.cgpi;
import defpackage.cmot;
import defpackage.cmqf;
import defpackage.cmqj;
import defpackage.cmvz;
import defpackage.cmwa;
import defpackage.cmwd;
import defpackage.cnqt;
import defpackage.cogw;
import defpackage.cpjp;
import defpackage.cqaz;
import defpackage.cqbd;
import defpackage.cqca;
import defpackage.cqce;
import defpackage.craf;
import defpackage.dqsn;
import defpackage.eieu;
import defpackage.eiiy;
import defpackage.ejxr;
import defpackage.ekph;
import defpackage.ekrd;
import defpackage.ekrg;
import defpackage.ekrw;
import defpackage.eksq;
import defpackage.elgm;
import defpackage.elof;
import defpackage.elpg;
import defpackage.fcsu;
import defpackage.lg;
import defpackage.li;
import defpackage.ln;
import defpackage.lt;
import defpackage.lx;
import j$.time.Duration;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ReceiveWapPushSiMessageAction extends Action<MessageCoreData> implements Parcelable {
    private final ayqd A;
    private final dqsn B;
    private final fcsu C;
    private final fcsu D;
    private final fcsu E;
    private final cauu F;
    private final fcsu G;
    private final fcsu H;
    private final fcsu I;
    public final fcsu a;
    public final fcsu b;
    public final fcsu c;
    public final axkf d;
    public final bbfn e;
    public final bveg f;
    public final bahv g;
    public final fcsu h;
    private final Context k;
    private final cogw l;
    private final cmot m;
    private final ajhd n;
    private final cmqj o;
    private final fcsu p;
    private final fcsu q;
    private final bbdl r;
    private final ayou s;
    private static final cqce i = cqce.g("BugleDataModel", "ReceiveWapPushSiMessageAction");
    private static final ekrg j = ekrg.c("com/google/android/apps/messaging/shared/datamodel/action/ReceiveWapPushSiMessageAction");
    public static final Parcelable.Creator<Action<MessageCoreData>> CREATOR = new aydm();

    /* compiled from: PG */
    public interface a {
        ayqb bk();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ReceiveWapPushSiMessageAction(Context context, fcsu fcsuVar, cogw cogwVar, cmot cmotVar, ajhd ajhdVar, cmqj cmqjVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, bbdl bbdlVar, axkf axkfVar, ayou ayouVar, bbfn bbfnVar, ayqd ayqdVar, bveg bvegVar, bahv bahvVar, dqsn dqsnVar, fcsu fcsuVar6, cauu cauuVar, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, int i2, byte[] bArr, long j2) {
        super(elgm.RECEIVE_WAP_PUSH_SI_MESSAGE_ACTION);
        this.A = ayqdVar;
        this.B = dqsnVar;
        this.C = fcsuVar6;
        this.D = fcsuVar7;
        this.E = fcsuVar8;
        this.v.r("sub_id", i2);
        this.v.q("push_data", bArr);
        this.v.s("message_logging_id", j2);
        this.k = context;
        this.a = fcsuVar;
        this.l = cogwVar;
        this.m = cmotVar;
        this.n = ajhdVar;
        this.o = cmqjVar;
        this.b = fcsuVar2;
        this.p = fcsuVar3;
        this.c = fcsuVar4;
        this.q = fcsuVar5;
        this.r = bbdlVar;
        this.d = axkfVar;
        this.s = ayouVar;
        this.e = bbfnVar;
        this.f = bvegVar;
        this.g = bahvVar;
        this.F = cauuVar;
        this.h = fcsuVar9;
        this.G = fcsuVar10;
        this.H = fcsuVar11;
        this.I = fcsuVar12;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final MessageCoreData h(final String str) {
        MessageCoreData messageCoreDataA;
        eieu eieuVarK = eiiy.k("ReceiveWapPushSiMessageAction#readWapPushSiMessageData");
        try {
            cqaz.h();
            brdr brdrVarD = MessagesTable.d();
            brdrVarD.A("readWapPushSiMessageData");
            brdrVarD.h(new Function() { // from class: aydi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    brec brecVar = (brec) obj;
                    brecVar.ap(new dqpj("messages.mms_transaction_id", 1, String.valueOf(str)));
                    return brecVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            MessagesTable.BindData bindData = (MessagesTable.BindData) brdrVarD.b().l();
            if (bindData != null) {
                messageCoreDataA = this.f.a();
                messageCoreDataA.aN(bindData);
            } else {
                messageCoreDataA = null;
            }
            eieuVarK.close();
            return messageCoreDataA;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final eieu a() {
        return eiiy.k("ReceiveWapPushSiMessageAction");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0231, code lost:
    
        if (r2 != r6) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0235, code lost:
    
        r3.g = r2 + 1;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:75:0x0101. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:103:0x016f A[Catch: all -> 0x02f9, TryCatch #2 {all -> 0x02f9, blocks: (B:196:0x02ef, B:202:0x031c, B:205:0x0330, B:207:0x0345, B:209:0x034d, B:211:0x0362, B:213:0x036f, B:215:0x0393, B:217:0x0399, B:219:0x03b9, B:220:0x03d1, B:227:0x03f5, B:228:0x03f8, B:230:0x0400, B:240:0x0435, B:243:0x043e, B:248:0x044d, B:250:0x0461, B:254:0x0482, B:256:0x0488, B:258:0x0492, B:259:0x049b, B:231:0x0410, B:222:0x03d7, B:223:0x03dd, B:224:0x03e3, B:225:0x03e9, B:226:0x03ef, B:218:0x03b4, B:214:0x038c, B:210:0x035d, B:206:0x0340, B:23:0x0064, B:25:0x0071, B:28:0x0079, B:29:0x007b, B:30:0x0087, B:45:0x00b7, B:47:0x00bd, B:49:0x00c3, B:51:0x00c9, B:53:0x00cd, B:55:0x00d2, B:58:0x00d9, B:182:0x02cd, B:189:0x02e0, B:191:0x02e4, B:74:0x00fb, B:75:0x0101, B:77:0x0106, B:80:0x0111, B:127:0x0224, B:134:0x0235, B:136:0x023c, B:137:0x0241, B:171:0x02ab, B:144:0x0254, B:147:0x025b, B:161:0x0295, B:168:0x02a4, B:148:0x0260, B:149:0x0268, B:151:0x026c, B:153:0x0270, B:155:0x027b, B:157:0x0283, B:160:0x0288, B:82:0x0119, B:89:0x012a, B:92:0x0136, B:93:0x0140, B:100:0x0167, B:103:0x016f, B:95:0x0144, B:96:0x014a, B:97:0x014f, B:98:0x0156, B:99:0x015d, B:104:0x0178, B:124:0x0210, B:125:0x0215, B:107:0x0188, B:110:0x019b, B:114:0x01a9, B:116:0x01c5, B:117:0x01dc, B:126:0x021a, B:177:0x02bf, B:180:0x02c9), top: B:317:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x022b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02ab A[Catch: all -> 0x02f9, TryCatch #2 {all -> 0x02f9, blocks: (B:196:0x02ef, B:202:0x031c, B:205:0x0330, B:207:0x0345, B:209:0x034d, B:211:0x0362, B:213:0x036f, B:215:0x0393, B:217:0x0399, B:219:0x03b9, B:220:0x03d1, B:227:0x03f5, B:228:0x03f8, B:230:0x0400, B:240:0x0435, B:243:0x043e, B:248:0x044d, B:250:0x0461, B:254:0x0482, B:256:0x0488, B:258:0x0492, B:259:0x049b, B:231:0x0410, B:222:0x03d7, B:223:0x03dd, B:224:0x03e3, B:225:0x03e9, B:226:0x03ef, B:218:0x03b4, B:214:0x038c, B:210:0x035d, B:206:0x0340, B:23:0x0064, B:25:0x0071, B:28:0x0079, B:29:0x007b, B:30:0x0087, B:45:0x00b7, B:47:0x00bd, B:49:0x00c3, B:51:0x00c9, B:53:0x00cd, B:55:0x00d2, B:58:0x00d9, B:182:0x02cd, B:189:0x02e0, B:191:0x02e4, B:74:0x00fb, B:75:0x0101, B:77:0x0106, B:80:0x0111, B:127:0x0224, B:134:0x0235, B:136:0x023c, B:137:0x0241, B:171:0x02ab, B:144:0x0254, B:147:0x025b, B:161:0x0295, B:168:0x02a4, B:148:0x0260, B:149:0x0268, B:151:0x026c, B:153:0x0270, B:155:0x027b, B:157:0x0283, B:160:0x0288, B:82:0x0119, B:89:0x012a, B:92:0x0136, B:93:0x0140, B:100:0x0167, B:103:0x016f, B:95:0x0144, B:96:0x014a, B:97:0x014f, B:98:0x0156, B:99:0x015d, B:104:0x0178, B:124:0x0210, B:125:0x0215, B:107:0x0188, B:110:0x019b, B:114:0x01a9, B:116:0x01c5, B:117:0x01dc, B:126:0x021a, B:177:0x02bf, B:180:0x02c9), top: B:317:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02ec A[PHI: r20 r29
      0x02ec: PHI (r20v1 int) = 
      (r20v0 int)
      (r20v3 int)
      (r20v3 int)
      (r20v3 int)
      (r20v4 int)
      (r20v4 int)
      (r20v4 int)
      (r20v6 int)
      (r20v12 int)
      (r20v14 int)
      (r20v16 int)
     binds: [B:193:0x02ea, B:186:0x02db, B:188:0x02de, B:190:0x02e2, B:342:0x02ec, B:343:0x02ec, B:176:0x02be, B:170:0x02aa, B:121:0x020a, B:133:0x0233, B:68:0x00ef] A[DONT_GENERATE, DONT_INLINE]
      0x02ec: PHI (r29v2 cogw) = 
      (r29v1 cogw)
      (r29v4 cogw)
      (r29v4 cogw)
      (r29v4 cogw)
      (r29v5 cogw)
      (r29v5 cogw)
      (r29v5 cogw)
      (r29v6 cogw)
      (r29v6 cogw)
      (r29v6 cogw)
      (r29v6 cogw)
     binds: [B:193:0x02ea, B:186:0x02db, B:188:0x02de, B:190:0x02e2, B:342:0x02ec, B:343:0x02ec, B:176:0x02be, B:170:0x02aa, B:121:0x020a, B:133:0x0233, B:68:0x00ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:252:0x047c A[Catch: all -> 0x0724, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0724, blocks: (B:3:0x0009, B:200:0x02fc, B:234:0x0422, B:238:0x042d, B:245:0x0447, B:252:0x047c, B:260:0x04a0, B:262:0x050f, B:264:0x0515, B:266:0x0554, B:272:0x0593, B:274:0x0599, B:275:0x05a2, B:277:0x05a8, B:278:0x05b5, B:279:0x05ba, B:281:0x05d2, B:282:0x05db, B:284:0x0627, B:296:0x0686, B:298:0x068b, B:300:0x06f7, B:290:0x0647, B:292:0x0653, B:293:0x065b, B:295:0x0680, B:286:0x0630, B:299:0x06ef, B:265:0x0518, B:267:0x0567, B:269:0x056f, B:271:0x0586, B:270:0x0583, B:301:0x06fd, B:304:0x070c, B:305:0x0716, B:9:0x003c, B:12:0x0043), top: B:314:0x0009, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0071 A[Catch: all -> 0x02f9, TryCatch #2 {all -> 0x02f9, blocks: (B:196:0x02ef, B:202:0x031c, B:205:0x0330, B:207:0x0345, B:209:0x034d, B:211:0x0362, B:213:0x036f, B:215:0x0393, B:217:0x0399, B:219:0x03b9, B:220:0x03d1, B:227:0x03f5, B:228:0x03f8, B:230:0x0400, B:240:0x0435, B:243:0x043e, B:248:0x044d, B:250:0x0461, B:254:0x0482, B:256:0x0488, B:258:0x0492, B:259:0x049b, B:231:0x0410, B:222:0x03d7, B:223:0x03dd, B:224:0x03e3, B:225:0x03e9, B:226:0x03ef, B:218:0x03b4, B:214:0x038c, B:210:0x035d, B:206:0x0340, B:23:0x0064, B:25:0x0071, B:28:0x0079, B:29:0x007b, B:30:0x0087, B:45:0x00b7, B:47:0x00bd, B:49:0x00c3, B:51:0x00c9, B:53:0x00cd, B:55:0x00d2, B:58:0x00d9, B:182:0x02cd, B:189:0x02e0, B:191:0x02e4, B:74:0x00fb, B:75:0x0101, B:77:0x0106, B:80:0x0111, B:127:0x0224, B:134:0x0235, B:136:0x023c, B:137:0x0241, B:171:0x02ab, B:144:0x0254, B:147:0x025b, B:161:0x0295, B:168:0x02a4, B:148:0x0260, B:149:0x0268, B:151:0x026c, B:153:0x0270, B:155:0x027b, B:157:0x0283, B:160:0x0288, B:82:0x0119, B:89:0x012a, B:92:0x0136, B:93:0x0140, B:100:0x0167, B:103:0x016f, B:95:0x0144, B:96:0x014a, B:97:0x014f, B:98:0x0156, B:99:0x015d, B:104:0x0178, B:124:0x0210, B:125:0x0215, B:107:0x0188, B:110:0x019b, B:114:0x01a9, B:116:0x01c5, B:117:0x01dc, B:126:0x021a, B:177:0x02bf, B:180:0x02c9), top: B:317:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x068b A[Catch: all -> 0x0724, TryCatch #0 {all -> 0x0724, blocks: (B:3:0x0009, B:200:0x02fc, B:234:0x0422, B:238:0x042d, B:245:0x0447, B:252:0x047c, B:260:0x04a0, B:262:0x050f, B:264:0x0515, B:266:0x0554, B:272:0x0593, B:274:0x0599, B:275:0x05a2, B:277:0x05a8, B:278:0x05b5, B:279:0x05ba, B:281:0x05d2, B:282:0x05db, B:284:0x0627, B:296:0x0686, B:298:0x068b, B:300:0x06f7, B:290:0x0647, B:292:0x0653, B:293:0x065b, B:295:0x0680, B:286:0x0630, B:299:0x06ef, B:265:0x0518, B:267:0x0567, B:269:0x056f, B:271:0x0586, B:270:0x0583, B:301:0x06fd, B:304:0x070c, B:305:0x0716, B:9:0x003c, B:12:0x0043), top: B:314:0x0009, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:338:0x016d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:341:0x02aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0231 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0136 A[Catch: all -> 0x02f9, TryCatch #2 {all -> 0x02f9, blocks: (B:196:0x02ef, B:202:0x031c, B:205:0x0330, B:207:0x0345, B:209:0x034d, B:211:0x0362, B:213:0x036f, B:215:0x0393, B:217:0x0399, B:219:0x03b9, B:220:0x03d1, B:227:0x03f5, B:228:0x03f8, B:230:0x0400, B:240:0x0435, B:243:0x043e, B:248:0x044d, B:250:0x0461, B:254:0x0482, B:256:0x0488, B:258:0x0492, B:259:0x049b, B:231:0x0410, B:222:0x03d7, B:223:0x03dd, B:224:0x03e3, B:225:0x03e9, B:226:0x03ef, B:218:0x03b4, B:214:0x038c, B:210:0x035d, B:206:0x0340, B:23:0x0064, B:25:0x0071, B:28:0x0079, B:29:0x007b, B:30:0x0087, B:45:0x00b7, B:47:0x00bd, B:49:0x00c3, B:51:0x00c9, B:53:0x00cd, B:55:0x00d2, B:58:0x00d9, B:182:0x02cd, B:189:0x02e0, B:191:0x02e4, B:74:0x00fb, B:75:0x0101, B:77:0x0106, B:80:0x0111, B:127:0x0224, B:134:0x0235, B:136:0x023c, B:137:0x0241, B:171:0x02ab, B:144:0x0254, B:147:0x025b, B:161:0x0295, B:168:0x02a4, B:148:0x0260, B:149:0x0268, B:151:0x026c, B:153:0x0270, B:155:0x027b, B:157:0x0283, B:160:0x0288, B:82:0x0119, B:89:0x012a, B:92:0x0136, B:93:0x0140, B:100:0x0167, B:103:0x016f, B:95:0x0144, B:96:0x014a, B:97:0x014f, B:98:0x0156, B:99:0x015d, B:104:0x0178, B:124:0x0210, B:125:0x0215, B:107:0x0188, B:110:0x019b, B:114:0x01a9, B:116:0x01c5, B:117:0x01dc, B:126:0x021a, B:177:0x02bf, B:180:0x02c9), top: B:317:0x0064 }] */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object b() throws Throwable {
        boolean z;
        int i2;
        cogw cogwVar;
        int i3;
        final cmvz cmvzVar;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        byte b;
        int i9;
        int i10;
        String string;
        String strA;
        int i11;
        int i12;
        long timeInMillis;
        String str;
        String strA2;
        String strA3;
        int i13;
        long j2;
        MessageCoreData messageCoreData;
        MessageCoreData messageCoreData2;
        boolean z2;
        bvdk bvdkVarF;
        bvdk bvdkVarG;
        ConversationIdType conversationIdTypeD;
        int i14;
        int i15;
        Uri uriK;
        ConversationIdType conversationIdTypeC;
        MessageCoreData messageCoreDataH;
        cqca.b = true;
        try {
            aymo aymoVar = this.v;
            int iB = aymoVar.b("sub_id", -1);
            byte[] bArrA = aymoVar.A("push_data");
            final long jE = aymoVar.e("message_logging_id", 0L);
            cogw cogwVar2 = this.l;
            cmwa cmwaVar = new cmwa(bArrA, cogwVar2);
            int i16 = cmwaVar.e;
            z = false;
            int i17 = 2;
            if (i16 == 0) {
                i2 = -1;
                cogwVar = cogwVar2;
                cmvzVar = null;
                i3 = 6;
            } else {
                int i18 = cmwaVar.g;
                if (i18 + 4 >= i16) {
                    i2 = -1;
                    cogwVar = cogwVar2;
                    cmvzVar = null;
                    i3 = 6;
                } else {
                    byte[] bArr = cmwaVar.d;
                    i2 = -1;
                    byte b2 = bArr[i18];
                    byte b3 = bArr[i18 + 1];
                    byte b4 = bArr[i18 + 2];
                    if (b2 == 1 || b2 == 2) {
                        if (b3 == 5) {
                            int i19 = 4;
                            if (b4 == 106 || b4 == 3) {
                                try {
                                    cmwaVar.a = b4 & 255;
                                    int i20 = i18 + 3;
                                    int i21 = i18 + 4;
                                    cmwaVar.g = i21;
                                    i4 = bArr[i20] & 255;
                                    if (i4 > 0) {
                                        cmwaVar.b = i21;
                                        int i22 = i21 + i4;
                                        cmwaVar.g = i22;
                                        if (i22 >= i16) {
                                            cogwVar = cogwVar2;
                                            cmvzVar = null;
                                            i3 = 6;
                                        } else {
                                            cmwaVar.c = i22;
                                        }
                                    }
                                    cmwaVar.h = new cmvz(cmwaVar.f);
                                    i5 = 0;
                                    int i23 = 0;
                                    while (true) {
                                        int i24 = cmwaVar.g;
                                        i6 = i19;
                                        byte b5 = bArr[i24];
                                        int i25 = i17;
                                        i7 = b5 & 63;
                                        int i26 = b5 & 128;
                                        int i27 = b5 & 64;
                                        int i28 = i24 + 1;
                                        cmwaVar.g = i28;
                                        if (i7 != 1) {
                                            cogwVar = cogwVar2;
                                            i3 = 6;
                                            if (i5 > 0) {
                                                i5--;
                                            }
                                        } else if (i7 != 5) {
                                            cogwVar = cogwVar2;
                                            if (i7 != 6) {
                                                if (i7 != 7) {
                                                    if (i7 == 8) {
                                                        if ((i23 == 7 || i23 == 8) && i26 > 0) {
                                                            if (i27 > 0) {
                                                                if (bArr[i28] == 18) {
                                                                    int i29 = i24 + 2;
                                                                    cmwaVar.g = i29;
                                                                    if (i29 < i16 && cmwaVar.a() != null && (i13 = cmwaVar.g) < i16 && bArr[i13] == 1) {
                                                                        if (cmwaVar.a() != null) {
                                                                            i5++;
                                                                            i23 = 8;
                                                                            i3 = 6;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else if (i23 != 6) {
                                                    i3 = 6;
                                                } else if (i26 <= 0 && i27 > 0) {
                                                    if (i5 == 1) {
                                                        i23 = 7;
                                                        i5 = i25;
                                                        i3 = 6;
                                                    }
                                                }
                                            } else if (i23 == 5) {
                                                if (i27 > 0) {
                                                    if (i26 > 0) {
                                                        while (true) {
                                                            int i30 = cmwaVar.g;
                                                            byte b6 = bArr[i30];
                                                            int i31 = b6 & 255;
                                                            switch (i31) {
                                                                case 5:
                                                                case 6:
                                                                case 7:
                                                                case 8:
                                                                case 9:
                                                                    i3 = 6;
                                                                    cmwaVar.h.i = b6;
                                                                    cmwaVar.g = i30 + 1;
                                                                    int i32 = cmwaVar.g;
                                                                    i11 = (bArr[i32] == 1 && i32 < i16) ? 7 : 7;
                                                                    break;
                                                                case 10:
                                                                case 16:
                                                                    int i33 = i30 + 1;
                                                                    cmwaVar.g = i33;
                                                                    if (i30 + 3 >= i16) {
                                                                        timeInMillis = 0;
                                                                        i3 = 6;
                                                                        i12 = 10;
                                                                    } else {
                                                                        int i34 = i30 + 2;
                                                                        cmwaVar.g = i34;
                                                                        i12 = 10;
                                                                        if ((bArr[i33] & 255) != 195) {
                                                                            timeInMillis = 0;
                                                                            i3 = 6;
                                                                        } else {
                                                                            int i35 = i30 + 3;
                                                                            cmwaVar.g = i35;
                                                                            int i36 = bArr[i34] & 255;
                                                                            if (i35 + i36 >= i16) {
                                                                                i3 = 6;
                                                                                timeInMillis = 0;
                                                                            } else if (i36 > i11) {
                                                                                timeInMillis = 0;
                                                                                i3 = 6;
                                                                            } else {
                                                                                int[] iArr = new int[i11];
                                                                                iArr[0] = 0;
                                                                                iArr[1] = 0;
                                                                                iArr[i25] = 0;
                                                                                iArr[3] = 0;
                                                                                iArr[i6] = 0;
                                                                                iArr[5] = 0;
                                                                                iArr[6] = 0;
                                                                                for (int i37 = 0; i37 < i36; i37++) {
                                                                                    int i38 = cmwaVar.g;
                                                                                    cmwaVar.g = i38 + 1;
                                                                                    byte b7 = bArr[i38];
                                                                                    iArr[i37] = (((b7 & 240) >> 4) * 10) + (b7 & 15);
                                                                                }
                                                                                i3 = 6;
                                                                                timeInMillis = new GregorianCalendar((iArr[0] * 100) + iArr[1], iArr[i25] - 1, iArr[3], iArr[i6], iArr[5], iArr[6]).getTimeInMillis();
                                                                            }
                                                                        }
                                                                    }
                                                                    if (timeInMillis == 0) {
                                                                        break;
                                                                    } else {
                                                                        if (i31 == i12) {
                                                                            cmwaVar.h.d = timeInMillis;
                                                                        } else {
                                                                            cmwaVar.h.e = timeInMillis;
                                                                        }
                                                                        int i322 = cmwaVar.g;
                                                                        if (bArr[i322] == 1) {
                                                                        }
                                                                    }
                                                                    break;
                                                                case 11:
                                                                case 12:
                                                                case 13:
                                                                case 14:
                                                                case 15:
                                                                    switch (i31) {
                                                                        case 11:
                                                                            str = "";
                                                                            cmwaVar.g = i30 + 1;
                                                                            strA2 = cmwaVar.a();
                                                                            if (strA2 == null) {
                                                                                break;
                                                                            } else {
                                                                                String strConcat = str.concat(strA2);
                                                                                int i39 = cmwaVar.g;
                                                                                switch (bArr[i39] & 255) {
                                                                                    case 133:
                                                                                        strConcat = strConcat.concat(".com/");
                                                                                        cmwaVar.g = i39 + 1;
                                                                                        strA3 = cmwaVar.a();
                                                                                        if (strA3 == null) {
                                                                                            break;
                                                                                        } else {
                                                                                            cmwaVar.h.c = strConcat.concat(strA3);
                                                                                            i3 = 6;
                                                                                            int i3222 = cmwaVar.g;
                                                                                            if (bArr[i3222] == 1) {
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 134:
                                                                                        strConcat = strConcat.concat(".edu/");
                                                                                        cmwaVar.g = i39 + 1;
                                                                                        strA3 = cmwaVar.a();
                                                                                        if (strA3 == null) {
                                                                                        }
                                                                                        break;
                                                                                    case 135:
                                                                                        strConcat = strConcat.concat(".net/");
                                                                                        cmwaVar.g = i39 + 1;
                                                                                        strA3 = cmwaVar.a();
                                                                                        if (strA3 == null) {
                                                                                        }
                                                                                        break;
                                                                                    case 136:
                                                                                        strConcat = strConcat.concat(".org/");
                                                                                        cmwaVar.g = i39 + 1;
                                                                                        strA3 = cmwaVar.a();
                                                                                        if (strA3 == null) {
                                                                                        }
                                                                                        break;
                                                                                    default:
                                                                                        strA3 = cmwaVar.a();
                                                                                        if (strA3 == null) {
                                                                                        }
                                                                                        break;
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 12:
                                                                            str = "http://";
                                                                            cmwaVar.g = i30 + 1;
                                                                            strA2 = cmwaVar.a();
                                                                            if (strA2 == null) {
                                                                            }
                                                                            break;
                                                                        case 13:
                                                                            str = "http://www.";
                                                                            cmwaVar.g = i30 + 1;
                                                                            strA2 = cmwaVar.a();
                                                                            if (strA2 == null) {
                                                                            }
                                                                            break;
                                                                        case 14:
                                                                            str = "https://";
                                                                            cmwaVar.g = i30 + 1;
                                                                            strA2 = cmwaVar.a();
                                                                            if (strA2 == null) {
                                                                            }
                                                                            break;
                                                                        case 15:
                                                                            str = "https://www.";
                                                                            cmwaVar.g = i30 + 1;
                                                                            strA2 = cmwaVar.a();
                                                                            if (strA2 == null) {
                                                                            }
                                                                            break;
                                                                    }
                                                                case 17:
                                                                    cmwaVar.g = i30 + 1;
                                                                    String strA4 = cmwaVar.a();
                                                                    if (strA4 == null) {
                                                                        break;
                                                                    } else {
                                                                        cmwaVar.h.b = strA4;
                                                                        i3 = 6;
                                                                        int i32222 = cmwaVar.g;
                                                                        if (bArr[i32222] == 1) {
                                                                        }
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    } else {
                                                        i3 = 6;
                                                    }
                                                    StringBuilder sb = new StringBuilder();
                                                    while (true) {
                                                        int i40 = cmwaVar.g;
                                                        int i41 = bArr[i40] & 255;
                                                        if (i41 == i25) {
                                                            cmwaVar.g = i40 + 1;
                                                            int i42 = i6;
                                                            int i43 = 0;
                                                            while (true) {
                                                                i8 = i42 - 1;
                                                                if (i42 > 0 && (i9 = cmwaVar.g) < i16) {
                                                                    byte b8 = bArr[i9];
                                                                    i43 = (i43 << 7) + (b8 & 127);
                                                                    if ((b8 & 128) > 0) {
                                                                        cmwaVar.g = i9 + 1;
                                                                        i42 = i8;
                                                                    }
                                                                }
                                                            }
                                                            if (i8 >= 0 && cmwaVar.g != i16) {
                                                                sb.append(Integer.toHexString(i43));
                                                                b = 1;
                                                                cmwaVar.g++;
                                                                i10 = cmwaVar.g;
                                                                if (bArr[i10] != b) {
                                                                    i25 = 2;
                                                                }
                                                            }
                                                        } else if ((i41 == 3 || i41 == 131) && (strA = cmwaVar.a()) != null) {
                                                            sb.append(strA);
                                                            b = 1;
                                                            i10 = cmwaVar.g;
                                                            if (bArr[i10] != b && i10 < i16) {
                                                                i25 = 2;
                                                            }
                                                        }
                                                    }
                                                    if (i10 == i16) {
                                                        string = null;
                                                        if (string == null) {
                                                            cmwaVar.h.h = string;
                                                            i5++;
                                                            i23 = i3;
                                                        }
                                                    } else {
                                                        string = sb.toString();
                                                        if (string == null) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            cogwVar = cogwVar2;
                                            i3 = 6;
                                            if (i26 <= 0 && i27 > 0 && i5 <= 0) {
                                                i5++;
                                                i23 = 5;
                                            }
                                        }
                                        if (i5 > 0 && cmwaVar.g < i16) {
                                            i19 = i6;
                                            cogwVar2 = cogwVar;
                                            i17 = 2;
                                        }
                                    }
                                    cmvzVar = (i5 == 0 || i7 != 1 || cmwaVar.g > i16) ? null : cmwaVar.h;
                                } catch (Throwable th) {
                                    th = th;
                                    cqca.b = z;
                                    throw th;
                                }
                            } else {
                                if (b4 == 4) {
                                    b4 = 4;
                                    cmwaVar.a = b4 & 255;
                                    int i202 = i18 + 3;
                                    int i212 = i18 + 4;
                                    cmwaVar.g = i212;
                                    i4 = bArr[i202] & 255;
                                    if (i4 > 0) {
                                    }
                                    cmwaVar.h = new cmvz(cmwaVar.f);
                                    i5 = 0;
                                    int i232 = 0;
                                    while (true) {
                                        int i242 = cmwaVar.g;
                                        i6 = i19;
                                        byte b52 = bArr[i242];
                                        int i252 = i17;
                                        i7 = b52 & 63;
                                        int i262 = b52 & 128;
                                        int i272 = b52 & 64;
                                        int i282 = i242 + 1;
                                        cmwaVar.g = i282;
                                        if (i7 != 1) {
                                        }
                                        if (i5 > 0) {
                                            i19 = i6;
                                            cogwVar2 = cogwVar;
                                            i17 = 2;
                                        }
                                    }
                                    if (i5 == 0) {
                                    }
                                }
                                cogwVar = cogwVar2;
                                cmvzVar = null;
                                i3 = 6;
                            }
                        } else {
                            cogwVar = cogwVar2;
                        }
                        i3 = 6;
                    } else {
                        cogwVar = cogwVar2;
                        cmvzVar = null;
                        i3 = 6;
                    }
                }
            }
            if (cmvzVar != null) {
                cmvzVar.f = ((cogwVar.f().toEpochMilli() + 1) / 1000) * 1000;
                cmvzVar.g = cmwd.a();
                if (cqca.q("BugleDataModel", 3)) {
                    long epochMilli = cmvzVar.a.f().toEpochMilli();
                    if (TextUtils.isEmpty(cmvzVar.b)) {
                        cqca.c("Bugle", "SI ID:  N/A");
                    } else {
                        cqca.c("Bugle", "SI ID:   ".concat(String.valueOf(cmvzVar.b)));
                    }
                    if (TextUtils.isEmpty(cmvzVar.c)) {
                        cqca.c("Bugle", "Href:   N/A");
                    } else {
                        cqca.c("Bugle", "Href:    ".concat(String.valueOf(cmvzVar.c)));
                    }
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMM dd,yyyy HH:mm");
                    long j3 = cmvzVar.d;
                    if (j3 > 0) {
                        j2 = 1000;
                        cqca.c("Bugle", "Create:  ".concat(String.valueOf(simpleDateFormat.format(new Date(j3 + cmvzVar.g)))));
                    } else {
                        j2 = 1000;
                        cqca.c("Bugle", "Create:  N/A");
                    }
                    long j4 = cmvzVar.e;
                    if (j4 > 0) {
                        cqca.c("Bugle", "Expired: ".concat(String.valueOf(simpleDateFormat.format(new Date(j4 + cmvzVar.g)))));
                    } else {
                        cqca.c("Bugle", "Expired: N/A");
                    }
                    cqca.c("Bugle", "Now:     ".concat(String.valueOf(simpleDateFormat.format(new Date(epochMilli)))));
                    switch (cmvzVar.i) {
                        case 5:
                            cqca.c("Bugle", "Action:  signal-none");
                            break;
                        case 6:
                            cqca.c("Bugle", "Action:  signal-low");
                            break;
                        case 7:
                            cqca.c("Bugle", "Action:  signal-medium");
                            break;
                        case 8:
                            cqca.c("Bugle", "Action:  signal-high");
                            break;
                        case 9:
                            cqca.c("Bugle", "Action:  delete");
                            break;
                        default:
                            cqca.c("Bugle", "Action:  Error - Unknown action type!");
                            break;
                    }
                    if (TextUtils.isEmpty(cmvzVar.h)) {
                        cqca.c("Bugle", "Text:  N/A".concat(String.valueOf(cmvzVar.h)));
                    } else {
                        cqca.c("Bugle", "Text:  ".concat(String.valueOf(cmvzVar.h)));
                    }
                } else {
                    j2 = 1000;
                }
                String str2 = cmvzVar.b;
                int i44 = cmvzVar.i;
                if (i44 == 5) {
                    messageCoreData = null;
                    i.r("signal none");
                } else if (i44 == 9) {
                    messageCoreData = null;
                    i.p("delete");
                    if (!TextUtils.isEmpty(str2)) {
                        this.s.a(h(str2));
                    }
                } else {
                    if (!TextUtils.isEmpty(cmvzVar.h) || !TextUtils.isEmpty(cmvzVar.c)) {
                        if (cmvzVar.e > 0) {
                            if (cmvzVar.e + cmvzVar.g <= cmvzVar.a.f().toEpochMilli()) {
                                cqbd cqbdVarE = i.e();
                                cqbdVarE.I("message already expired.");
                                cqbdVarE.z("time", cmvzVar.e + cmvzVar.g);
                                cqbdVarE.r();
                            } else {
                                if (!TextUtils.isEmpty(str2) && (messageCoreDataH = h(str2)) != null) {
                                    if (cmvzVar.d <= messageCoreDataH.r()) {
                                        i.r("message out of order");
                                    } else {
                                        this.s.a(messageCoreDataH);
                                    }
                                }
                                Context context = this.k;
                                int i45 = bbbd.a;
                                Resources resources = context.getResources();
                                String[] strArr = ParticipantsTable.a;
                                brvq brvqVar = new brvq();
                                bbbd.s(brvqVar);
                                brvqVar.V("-2");
                                brvqVar.S(i2);
                                brvqVar.R("ʼWAP_PUSH_SI!ʼ");
                                brvqVar.I("ʼWAP_PUSH_SI!ʼ");
                                brvqVar.q(resources.getString(R.string.wap_push_from));
                                brvqVar.u(resources.getString(R.string.wap_push_from));
                                messageCoreData = null;
                                brvqVar.t(null);
                                brvqVar.N(null);
                                brvqVar.l(-1L);
                                brvqVar.D(null);
                                brvqVar.e(false);
                                brvqVar.U(0);
                                brvqVar.V(null);
                                final ParticipantsTable.BindData bindDataA = brvqVar.a();
                                String strT = bindDataA.T();
                                boolean zE = ((cpjp) this.D.b()).e(strT);
                                if (((Boolean) avos.a.e()).booleanValue()) {
                                    String strV = bindDataA.V();
                                    if (strV == null) {
                                        conversationIdTypeC = barn.a;
                                    } else {
                                        cnqt cnqtVar = (cnqt) this.H.b();
                                        ekph ekphVar = new ekph(strV);
                                        new ekph(((alrj) this.I.b()).c(strV, new ejxr() { // from class: aydj
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejxr
                                            public final Object get() {
                                                return Optional.empty();
                                            }
                                        }));
                                        final bara baraVarG = cnqtVar.g(ekphVar, iB);
                                        conversationIdTypeC = ((avpc) this.G.b()).b(strV, new fcsu() { // from class: aydk
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fcsu
                                            public final Object b() {
                                                return baraVarG;
                                            }
                                        }).C();
                                    }
                                    bvdkVarG = ((baxe) this.p.b()).G(conversationIdTypeC, strT, zE, false);
                                    ConversationIdType conversationIdType = conversationIdTypeC;
                                    z2 = zE;
                                    conversationIdTypeD = conversationIdType;
                                } else {
                                    long jC = this.m.c(bindDataA);
                                    if (strT != null) {
                                        bvdkVarF = ((baxe) this.p.b()).F(jC, strT, zE, false);
                                        z2 = zE;
                                    } else {
                                        z2 = zE;
                                        bvdkVarF = bvdk.UNARCHIVED;
                                    }
                                    bvdkVarG = bvdkVarF;
                                    conversationIdTypeD = ((baqy) this.q.b()).d(jC, bvdkVarG, bindDataA);
                                }
                                if (conversationIdTypeD.b()) {
                                    i.n("failed to create conversation");
                                } else {
                                    if (craf.i(context)) {
                                        i.m("not inserting message for secondary user");
                                        messageCoreData2 = null;
                                    } else {
                                        ((cmqf) this.C.b()).i(cmvzVar.f);
                                        try {
                                            lx lxVar = new lx();
                                            lxVar.b(new lg("ʼWAP_PUSH_SI!ʼ"));
                                            lxVar.g(new lg(""));
                                            if (!TextUtils.isEmpty(cmvzVar.b)) {
                                                lxVar.i(cmvzVar.b.getBytes());
                                            }
                                            ln lnVar = new ln();
                                            lt ltVar = new lt();
                                            ltVar.i(cmvzVar.a().getBytes());
                                            ltVar.h("text/plain".getBytes());
                                            ltVar.k("body".getBytes());
                                            lnVar.d(ltVar);
                                            lxVar.b = lnVar;
                                            long j5 = cmvzVar.f / j2;
                                            lxVar.f(j5);
                                            i15 = i3;
                                            uriK = this.o.k(this.k, lxVar, iB, "", -1L, j5, "");
                                            i14 = iB;
                                            if (uriK == null) {
                                                i.n("Cannot store into telephony: inbox Uri is null");
                                            }
                                        } catch (li e) {
                                            i14 = iB;
                                            i15 = i3;
                                            cqbd cqbdVarB = i.b();
                                            cqbdVarB.I("failed to create PDU");
                                            cqbdVarB.s(e);
                                            uriK = null;
                                        }
                                        if (uriK != null) {
                                            final Uri uriWithAppendedId = ContentUris.withAppendedId(Telephony.Mms.CONTENT_URI, ContentUris.parseId(uriK));
                                            if (uriWithAppendedId == null) {
                                                i.n("invalid telephony uri");
                                                messageCoreData2 = null;
                                                axtl.d(2, this);
                                                if (messageCoreData2 != null) {
                                                    elof elofVar = (elof) elpg.b.createBuilder();
                                                    elofVar.copyOnWrite();
                                                    elpg elpgVar = (elpg) elofVar.instance;
                                                    elpgVar.i = 2;
                                                    elpgVar.c = 2 | elpgVar.c;
                                                    elofVar.copyOnWrite();
                                                    elpg elpgVar2 = (elpg) elofVar.instance;
                                                    elpgVar2.at = i15;
                                                    elpgVar2.e |= 2048;
                                                    this.n.H(messageCoreData2, i14, elofVar);
                                                    ekrw ekrwVarH = j.h();
                                                    ekrwVarH.X(eksq.a, "BugleNotifications");
                                                    ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/action/ReceiveWapPushSiMessageAction", "executeAction", 416, "ReceiveWapPushSiMessageAction.java")).q("Creating notification from ReceiveWapPushSiMessageAction");
                                                    ((cgpi) this.E.b()).b(messageCoreData2.A(), Duration.ofMillis(messageCoreData2.o()), false);
                                                }
                                            } else {
                                                final axcy axcyVarF = this.r.f(i14);
                                                final ConversationIdType conversationIdType2 = conversationIdTypeD;
                                                final boolean z3 = z2;
                                                final bvdk bvdkVar = bvdkVarG;
                                                messageCoreData2 = (MessageCoreData) this.B.c("ReceiveWapPushSiMessageAction#insertMessage", new ejxr() { // from class: aydl
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.ejxr
                                                    public final Object get() {
                                                        ReceiveWapPushSiMessageAction receiveWapPushSiMessageAction = this.a;
                                                        bbca bbcaVar = (bbca) receiveWapPushSiMessageAction.b.b();
                                                        ParticipantsTable.BindData bindData = bindDataA;
                                                        String strI = bbcaVar.i(bindData);
                                                        fcsu fcsuVar = receiveWapPushSiMessageAction.a;
                                                        bwwe bwweVar = (bwwe) fcsuVar.b();
                                                        ConversationIdType conversationIdType3 = conversationIdType2;
                                                        boolean zF = bwweVar.f(conversationIdType3);
                                                        boolean zG = ((bwwe) fcsuVar.b()).g(conversationIdType3);
                                                        boolean zA = axkf.b(bindData.R()).a();
                                                        if (zA) {
                                                            receiveWapPushSiMessageAction.d.a(bindData.R());
                                                        }
                                                        cmvz cmvzVar2 = cmvzVar;
                                                        axcy axcyVar = axcyVarF;
                                                        Uri uri = uriWithAppendedId;
                                                        bveg bvegVar = receiveWapPushSiMessageAction.f;
                                                        String string2 = uri.toString();
                                                        SelfIdentityId selfIdentityIdF = axcyVar.f();
                                                        String str3 = cmvzVar2.b;
                                                        boolean z4 = true;
                                                        if (!zG && !z3) {
                                                            z4 = false;
                                                        }
                                                        boolean z5 = z4;
                                                        long j6 = cmvzVar2.e;
                                                        long j7 = cmvzVar2.d;
                                                        long j8 = cmvzVar2.f;
                                                        bvdz bvdzVar = zA ? bvdz.VERIFICATION_UNVERIFIED : bvdz.VERIFICATION_NA;
                                                        bvdk bvdkVar2 = bvdkVar;
                                                        MessageCoreData messageCoreDataH2 = bvegVar.h(string2, strI, selfIdentityIdF, conversationIdType3, false, 100, "", str3, 129, "", z5, zF, 0L, 0, j6, j7, j8, null, bvdzVar, jE);
                                                        messageCoreDataH2.aM(receiveWapPushSiMessageAction.g.i(cmvzVar2.a()));
                                                        ((bauh) receiveWapPushSiMessageAction.h.b()).a(messageCoreDataH2);
                                                        ((baqi) receiveWapPushSiMessageAction.c.b()).g(conversationIdType3, messageCoreDataH2.C(), Long.valueOf(messageCoreDataH2.o()), bvdkVar2, null, true);
                                                        receiveWapPushSiMessageAction.e.b(conversationIdType3, bindData, messageCoreDataH2);
                                                        return messageCoreDataH2;
                                                    }
                                                });
                                                if (craf.j(this.k)) {
                                                    this.F.a();
                                                }
                                                axtl.d(2, this);
                                                if (messageCoreData2 != null) {
                                                }
                                            }
                                        } else {
                                            messageCoreData2 = null;
                                            axtl.d(2, this);
                                            if (messageCoreData2 != null) {
                                            }
                                        }
                                    }
                                    this.A.f();
                                    z = false;
                                }
                            }
                        }
                        cqca.b = z;
                        return messageCoreData2;
                    }
                    i.r("no message body to display");
                }
                messageCoreData2 = messageCoreData;
                z = false;
                cqca.b = z;
                return messageCoreData2;
            }
            i.n("failed to parse incoming message");
            messageCoreData2 = null;
            cqca.b = z;
            return messageCoreData2;
        } catch (Throwable th2) {
            th = th2;
            z = false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final String c() {
        return "Bugle.DataModel.Action.ReceiveWapPushSiMessage.ExecuteAction.Latency";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final boolean fT() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        C(parcel, i2);
    }

    public ReceiveWapPushSiMessageAction(Context context, fcsu fcsuVar, cogw cogwVar, cmot cmotVar, ajhd ajhdVar, cmqj cmqjVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, bbdl bbdlVar, axkf axkfVar, ayou ayouVar, bbfn bbfnVar, ayqd ayqdVar, bveg bvegVar, bahv bahvVar, dqsn dqsnVar, fcsu fcsuVar6, cauu cauuVar, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, Parcel parcel) {
        super(parcel, elgm.RECEIVE_WAP_PUSH_SI_MESSAGE_ACTION);
        this.k = context;
        this.a = fcsuVar;
        this.l = cogwVar;
        this.m = cmotVar;
        this.n = ajhdVar;
        this.o = cmqjVar;
        this.b = fcsuVar2;
        this.p = fcsuVar3;
        this.c = fcsuVar4;
        this.q = fcsuVar5;
        this.r = bbdlVar;
        this.d = axkfVar;
        this.s = ayouVar;
        this.e = bbfnVar;
        this.A = ayqdVar;
        this.f = bvegVar;
        this.g = bahvVar;
        this.B = dqsnVar;
        this.C = fcsuVar6;
        this.F = cauuVar;
        this.D = fcsuVar7;
        this.E = fcsuVar8;
        this.h = fcsuVar9;
        this.G = fcsuVar10;
        this.H = fcsuVar11;
        this.I = fcsuVar12;
    }
}
