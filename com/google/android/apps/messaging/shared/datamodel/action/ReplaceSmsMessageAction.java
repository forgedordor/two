package com.google.android.apps.messaging.shared.datamodel.action;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.Telephony;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.action.ReplaceSmsMessageAction;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import defpackage.ainv;
import defpackage.aipo;
import defpackage.ajhd;
import defpackage.alqm;
import defpackage.alrj;
import defpackage.avos;
import defpackage.avpc;
import defpackage.axcy;
import defpackage.axie;
import defpackage.axtl;
import defpackage.aycg;
import defpackage.ayej;
import defpackage.aymo;
import defpackage.ayqg;
import defpackage.baqy;
import defpackage.baxe;
import defpackage.bbbd;
import defpackage.bbdl;
import defpackage.bbfn;
import defpackage.bpzm;
import defpackage.bpzx;
import defpackage.bvdk;
import defpackage.bveg;
import defpackage.bwwe;
import defpackage.cczi;
import defpackage.cdzz;
import defpackage.cggg;
import defpackage.cgpi;
import defpackage.cmot;
import defpackage.cmqf;
import defpackage.cpez;
import defpackage.cpfc;
import defpackage.cpjp;
import defpackage.cqbd;
import defpackage.cqca;
import defpackage.cqce;
import defpackage.cqyx;
import defpackage.craf;
import defpackage.crtq;
import defpackage.cscx;
import defpackage.dqsn;
import defpackage.ecem;
import defpackage.eieu;
import defpackage.eiiy;
import defpackage.ejxr;
import defpackage.ekgb;
import defpackage.ekrd;
import defpackage.ekrg;
import defpackage.ekrw;
import defpackage.eksq;
import defpackage.elgm;
import defpackage.elof;
import defpackage.elpg;
import defpackage.ezds;
import defpackage.fcsu;
import j$.time.Duration;
import j$.util.Collection;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.function.Function;
import java.util.function.IntFunction;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ReplaceSmsMessageAction extends Action<MessageCoreData> implements Parcelable {
    private final ajhd A;
    private final fcsu B;
    private final fcsu C;
    private final fcsu D;
    private final fcsu E;
    private final fcsu F;
    private final fcsu G;
    private final aycg H;
    public final fcsu a;
    public final fcsu b;
    public final fcsu c;
    public final bbfn d;
    public final bveg e;
    public final dqsn f;
    public final fcsu g;
    public final fcsu h;
    private final Context k;
    private final fcsu l;
    private final fcsu m;
    private final fcsu n;
    private final fcsu o;
    private final crtq p;
    private final aipo q;
    private final cmot r;
    private final bbdl s;
    private static final ekrg i = ekrg.c("com/google/android/apps/messaging/shared/datamodel/action/ReplaceSmsMessageAction");
    private static final cqce j = cqce.g("BugleDataModel", "ReplaceSmsMessageAction");
    public static final Parcelable.Creator<Action<MessageCoreData>> CREATOR = new ayej();

    /* compiled from: PG */
    public interface a {
        ayqg bo();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ReplaceSmsMessageAction(Context context, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, crtq crtqVar, aipo aipoVar, cmot cmotVar, bbdl bbdlVar, ajhd ajhdVar, bbfn bbfnVar, aycg aycgVar, bveg bvegVar, dqsn dqsnVar, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, Parcel parcel) {
        super(parcel, elgm.REPLACE_SMS_MESSAGE_ACTION);
        this.k = context;
        this.a = fcsuVar;
        this.b = fcsuVar2;
        this.c = fcsuVar3;
        this.l = fcsuVar4;
        this.m = fcsuVar5;
        this.n = fcsuVar6;
        this.o = fcsuVar7;
        this.p = crtqVar;
        this.q = aipoVar;
        this.r = cmotVar;
        this.s = bbdlVar;
        this.A = ajhdVar;
        this.d = bbfnVar;
        this.H = aycgVar;
        this.e = bvegVar;
        this.f = dqsnVar;
        this.B = fcsuVar8;
        this.C = fcsuVar9;
        this.g = fcsuVar10;
        this.D = fcsuVar11;
        this.h = fcsuVar12;
        this.E = fcsuVar13;
        this.F = fcsuVar14;
        this.G = fcsuVar15;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final eieu a() {
        return eiiy.k("ReplaceSmsMessageAction");
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v10, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r12v11, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r12v9, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r13v11, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r13v12, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r13v13, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r7v13, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r7v33, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r7v34, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0368 A[Catch: all -> 0x03dc, TRY_ENTER, TryCatch #3 {all -> 0x03dc, blocks: (B:3:0x000f, B:7:0x0036, B:9:0x0043, B:10:0x0048, B:12:0x005f, B:13:0x006d, B:15:0x008d, B:16:0x0090, B:24:0x00dc, B:30:0x00e8, B:31:0x00f5, B:33:0x00fb, B:34:0x0100, B:38:0x0129, B:40:0x0152, B:42:0x01b2, B:44:0x01b8, B:46:0x01c4, B:47:0x01cc, B:49:0x01d6, B:51:0x01f4, B:53:0x01fa, B:62:0x020c, B:68:0x021a, B:70:0x0223, B:72:0x022a, B:74:0x0233, B:78:0x0251, B:80:0x026b, B:82:0x0272, B:88:0x0297, B:91:0x02fc, B:98:0x033f, B:101:0x0368, B:112:0x03cb, B:102:0x039b, B:110:0x03c2, B:109:0x03bf, B:77:0x024d, B:73:0x022f, B:69:0x021f, B:111:0x03c3, B:41:0x017d, B:37:0x0125, B:26:0x00e1, B:27:0x00e4, B:6:0x0032, B:19:0x00be, B:21:0x00c4, B:89:0x02f6, B:93:0x0300, B:95:0x030f, B:96:0x0327, B:106:0x03ba), top: B:127:0x000f, inners: #0, #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x039b A[Catch: all -> 0x03dc, TRY_LEAVE, TryCatch #3 {all -> 0x03dc, blocks: (B:3:0x000f, B:7:0x0036, B:9:0x0043, B:10:0x0048, B:12:0x005f, B:13:0x006d, B:15:0x008d, B:16:0x0090, B:24:0x00dc, B:30:0x00e8, B:31:0x00f5, B:33:0x00fb, B:34:0x0100, B:38:0x0129, B:40:0x0152, B:42:0x01b2, B:44:0x01b8, B:46:0x01c4, B:47:0x01cc, B:49:0x01d6, B:51:0x01f4, B:53:0x01fa, B:62:0x020c, B:68:0x021a, B:70:0x0223, B:72:0x022a, B:74:0x0233, B:78:0x0251, B:80:0x026b, B:82:0x0272, B:88:0x0297, B:91:0x02fc, B:98:0x033f, B:101:0x0368, B:112:0x03cb, B:102:0x039b, B:110:0x03c2, B:109:0x03bf, B:77:0x024d, B:73:0x022f, B:69:0x021f, B:111:0x03c3, B:41:0x017d, B:37:0x0125, B:26:0x00e1, B:27:0x00e4, B:6:0x0032, B:19:0x00be, B:21:0x00c4, B:89:0x02f6, B:93:0x0300, B:95:0x030f, B:96:0x0327, B:106:0x03ba), top: B:127:0x000f, inners: #0, #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0300 A[Catch: all -> 0x03b8, TRY_ENTER, TryCatch #2 {all -> 0x03b8, blocks: (B:89:0x02f6, B:93:0x0300, B:95:0x030f, B:96:0x0327), top: B:126:0x02f6, outer: #3 }] */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object b() {
        Uri uriWithAppendedId;
        boolean z;
        bvdk bvdkVarF;
        int i2;
        Uri uri;
        ConversationIdType conversationIdTypeD;
        boolean z2;
        final String str;
        final axcy axcyVar;
        final ConversationIdType conversationIdType;
        final long j2;
        final String str2;
        final bvdk bvdkVar;
        final MessageCoreData messageCoreData;
        cpez cpezVar;
        boolean z3;
        eieu eieuVarK = eiiy.k("ReplaceSmsMessageAction.executeAction");
        try {
            cqca.b = true;
            aymo aymoVar = this.v;
            ContentValues contentValues = (ContentValues) aymoVar.h("message_values");
            String strL = aymoVar.l("originating_address");
            final long jE = aymoVar.e("message_logging_id", 0L);
            Integer asInteger = contentValues.getAsInteger("protocol");
            int iIntValue = asInteger == null ? 0 : asInteger.intValue();
            StringBuilder sb = new StringBuilder("address = ? AND protocol = ?");
            if (contentValues.containsKey("sub_id")) {
                sb.append(" AND sub_id = ?");
            }
            String string = sb.toString();
            ArrayList arrayList = new ArrayList(ekgb.s(strL, Integer.toString(iIntValue)));
            if (contentValues.containsKey("sub_id")) {
                Integer asInteger2 = contentValues.getAsInteger("sub_id");
                asInteger2.getClass();
                arrayList.add(asInteger2.toString());
            }
            String[] strArr = (String[]) Collection.EL.toArray(arrayList, new IntFunction() { // from class: ayel
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.IntFunction
                public final Object apply(int i3) {
                    return new String[i3];
                }
            });
            ArrayList arrayList2 = new ArrayList(ekgb.t("_id", "address", "protocol"));
            if (contentValues.containsKey("sub_id")) {
                arrayList2.add("sub_id");
            }
            String[] strArr2 = (String[]) Collection.EL.toArray(arrayList2, new IntFunction() { // from class: ayek
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.IntFunction
                public final Object apply(int i3) {
                    return new String[i3];
                }
            });
            ContentResolver contentResolver = this.k.getContentResolver();
            aipo aipoVar = this.q;
            ainv ainvVarB = aipoVar.b("Bugle.Telephony.Query.Sms.Latency");
            Cursor cursorC = cdzz.c(contentResolver, Telephony.Sms.Inbox.CONTENT_URI, strArr2, string, strArr, null);
            axie.l(cursorC);
            ainvVarB.c();
            MessageCoreData messageCoreData2 = null;
            if (cursorC != null) {
                try {
                    if (cursorC.moveToFirst()) {
                        uriWithAppendedId = ContentUris.withAppendedId(Telephony.Sms.CONTENT_URI, cursorC.getLong(0));
                        ainv ainvVarB2 = aipoVar.b("Bugle.Telephony.Update.Field.Latency");
                        cdzz.b(contentResolver, uriWithAppendedId, contentValues, null, null);
                        ainvVarB2.c();
                    } else {
                        uriWithAppendedId = null;
                    }
                    cursorC.close();
                } catch (Throwable th) {
                    cursorC.close();
                    throw th;
                }
            } else {
                uriWithAppendedId = null;
            }
            if (uriWithAppendedId == null) {
                this.H.a(contentValues).z();
                cqca.b = false;
            } else {
                int asInteger3 = contentValues.getAsInteger("sub_id");
                if (asInteger3 == null) {
                    asInteger3 = -1;
                }
                Integer num = asInteger3;
                final alqm alqmVarU = ((alrj) this.E.b()).u(strL, num.intValue());
                final ParticipantsTable.BindData bindDataC = bbbd.c(alqmVarU, num.intValue());
                Long asLong = contentValues.getAsLong("date");
                final long jLongValue = asLong == null ? 0L : asLong.longValue();
                ((cmqf) this.B.b()).i(jLongValue);
                boolean zE = ((cpjp) this.C.b()).e(bindDataC.T());
                cczi ccziVar = avos.a;
                if (((Boolean) ccziVar.e()).booleanValue()) {
                    ConversationIdType conversationIdTypeC = ((avpc) this.m.b()).a(alqmVarU, new fcsu() { // from class: ayef
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fcsu
                        public final Object b() {
                            return ((cnqt) this.a.h.b()).f(alqmVarU, bindDataC.r()).d().y();
                        }
                    }).C();
                    bvdkVarF = ((baxe) this.b.b()).G(conversationIdTypeC, bindDataC.T(), zE, false);
                    z = zE;
                    i2 = 0;
                    conversationIdTypeD = conversationIdTypeC;
                    uri = uriWithAppendedId;
                } else {
                    long jC = this.r.c(bindDataC);
                    contentValues.put("thread_id", Long.valueOf(jC));
                    z = zE;
                    bvdkVarF = ((baxe) this.b.b()).F(jC, bindDataC.T(), z, false);
                    i2 = 0;
                    uri = uriWithAppendedId;
                    conversationIdTypeD = ((baqy) this.l.b()).d(jC, bvdkVarF, bindDataC);
                }
                if (conversationIdTypeD.b()) {
                    if (((Boolean) ccziVar.e()).booleanValue()) {
                        j.r("getOrCreateConversation returned a null conversationId with BCM");
                    } else {
                        j.r("getOrCreateConversation returned a null conversationId");
                    }
                    messageCoreData2 = null;
                } else {
                    fcsu fcsuVar = this.n;
                    boolean zF = ((bwwe) fcsuVar.b()).f(conversationIdTypeD);
                    boolean zG = ((bwwe) fcsuVar.b()).g(conversationIdTypeD);
                    if (craf.i(this.k)) {
                        j.m("Not inserting received SMS message for secondary user.");
                        messageCoreData2 = null;
                        z2 = i2;
                    } else {
                        Boolean asBoolean = contentValues.getAsBoolean("read");
                        final boolean z4 = ((asBoolean == null || !asBoolean.booleanValue()) && !zF) ? i2 : true;
                        final boolean z5 = (z4 || zG || z || this.p.a(conversationIdTypeD)) ? true : i2;
                        contentValues.put("read", z4 ? 1 : Integer.valueOf(i2));
                        contentValues.put("seen", z5 ? 1 : Integer.valueOf(i2));
                        final String asString = contentValues.getAsString("body");
                        String asString2 = contentValues.getAsString("subject");
                        Long asLong2 = contentValues.getAsLong("date_sent");
                        long jLongValue2 = asLong2 == null ? 0L : asLong2.longValue();
                        axcy axcyVarF = this.s.f(num.intValue());
                        Integer asInteger4 = contentValues.getAsInteger("reply_path_present");
                        String asString3 = contentValues.getAsString("service_center");
                        if (asInteger4 == null || asInteger4.intValue() != 1 || TextUtils.isEmpty(asString3)) {
                            str = asString2;
                            bvdk bvdkVar2 = bvdkVarF;
                            axcyVar = axcyVarF;
                            conversationIdType = conversationIdTypeD;
                            j2 = jLongValue2;
                            str2 = null;
                            bvdkVar = bvdkVar2;
                            final Uri uri2 = uri;
                            messageCoreData = (MessageCoreData) this.f.c("ReplaceSmsMessageAction#insertMessage", new ejxr() { // from class: ayeg
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejxr
                                public final Object get() {
                                    final ReplaceSmsMessageAction replaceSmsMessageAction = this.a;
                                    String strI = ((bbca) replaceSmsMessageAction.a.b()).i(bindDataC);
                                    SelfIdentityId selfIdentityIdF = axcyVar.f();
                                    String str3 = asString;
                                    String str4 = str;
                                    long j3 = j2;
                                    long j4 = jLongValue;
                                    boolean z6 = z5;
                                    bveg bvegVar = replaceSmsMessageAction.e;
                                    Uri uri3 = uri2;
                                    boolean z7 = z4;
                                    ConversationIdType conversationIdType2 = conversationIdType;
                                    final MessageCoreData messageCoreDataI = bvegVar.i(uri3, conversationIdType2, strI, selfIdentityIdF, str3, str4, j3, j4, z6, z7, jE);
                                    cqaz.h();
                                    if (!((Boolean) replaceSmsMessageAction.f.c("ReplaceSmsMessageAction#replaceMessage", new ejxr() { // from class: ayei
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejxr
                                        public final Object get() {
                                            ReplaceSmsMessageAction replaceSmsMessageAction2 = replaceSmsMessageAction;
                                            MessageCoreData messageCoreData3 = messageCoreDataI;
                                            final Uri uriU = messageCoreData3.u();
                                            boolean z8 = false;
                                            if (uriU == null) {
                                                return false;
                                            }
                                            brdr brdrVarD = MessagesTable.d();
                                            brdrVarD.A("replaceMessage");
                                            brdrVarD.h(new Function() { // from class: ayeh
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
                                                    brecVar.aa(uriU);
                                                    return brecVar;
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            });
                                            brdrVarD.y(1);
                                            brap brapVar = (brap) brdrVarD.b().p();
                                            try {
                                                if (brapVar.moveToFirst()) {
                                                    messageCoreData3.cc(brapVar.q());
                                                    ((baxe) replaceSmsMessageAction2.b.b()).P(messageCoreData3);
                                                    z8 = true;
                                                }
                                                brapVar.close();
                                                return z8;
                                            } catch (Throwable th2) {
                                                try {
                                                    brapVar.close();
                                                } catch (Throwable th3) {
                                                    th2.addSuppressed(th3);
                                                }
                                                throw th2;
                                            }
                                        }
                                    })).booleanValue()) {
                                        ((bauh) replaceSmsMessageAction.g.b()).a(messageCoreDataI);
                                    }
                                    String str5 = str2;
                                    ((baqi) replaceSmsMessageAction.c.b()).g(conversationIdType2, messageCoreDataI.C(), Long.valueOf(messageCoreDataI.o()), bvdkVar, str5, true);
                                    int i3 = bbbd.a;
                                    replaceSmsMessageAction.d.b(conversationIdType2, ParticipantsTable.b(strI), messageCoreDataI);
                                    return messageCoreDataI;
                                }
                            });
                            cqbd cqbdVarC = j.c();
                            cqbdVarC.I("Received SMS:");
                            cqbdVarC.o(messageCoreData.C(), messageCoreData.A());
                            cqbdVarC.A("messageUri", uri2);
                            cqbdVarC.r();
                            axtl.d(2, this);
                            ((cscx) this.o.b()).b(messageCoreData);
                            cpezVar = (cpez) this.D.b();
                            ecem.b();
                            eieu eieuVarK2 = eiiy.k("MessageAnnotationUtils.extractAndPersistOtp");
                            try {
                                if (cpezVar.h()) {
                                    ezds ezdsVarB = ((cpfc) cpezVar.c.b()).b(messageCoreData, true);
                                    if (ezdsVarB != null) {
                                        ((cqyx) cpezVar.e.b()).c(messageCoreData.A(), messageCoreData.C(), ekgb.r(ezdsVarB));
                                    } else {
                                        String[] strArr3 = bpzx.a;
                                        bpzm bpzmVar = new bpzm();
                                        bpzmVar.f("extractAndUpdateOtp");
                                        bpzmVar.a(new Function() { // from class: cpex
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj) {
                                                bpzw bpzwVar = (bpzw) obj;
                                                cqce cqceVar = cpez.a;
                                                bpzwVar.d(messageCoreData.C());
                                                bpzwVar.b(1);
                                                return bpzwVar;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        });
                                        bpzmVar.d();
                                    }
                                }
                                eieuVarK2.close();
                                ajhd ajhdVar = this.A;
                                int iIntValue2 = num.intValue();
                                elof elofVar = (elof) elpg.b.createBuilder();
                                elofVar.copyOnWrite();
                                elpg elpgVar = (elpg) elofVar.instance;
                                elpgVar.i = 2;
                                elpgVar.c = 2 | elpgVar.c;
                                ajhdVar.H(messageCoreData, iIntValue2, elofVar);
                                if (z5) {
                                    ekrw ekrwVarH = i.h();
                                    ekrwVarH.X(eksq.a, "BugleNotifications");
                                    ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/action/ReplaceSmsMessageAction", "executeAction", 542, "ReplaceSmsMessageAction.java")).q("Creating notification from ReplaceSmsMessageAction");
                                    z3 = false;
                                    ((cgpi) this.F.b()).b(messageCoreData.A(), Duration.ofMillis(messageCoreData.o()), false);
                                } else {
                                    z3 = false;
                                    ekrw ekrwVarH2 = i.h();
                                    ekrwVarH2.X(eksq.a, "BugleNotifications");
                                    ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/datamodel/action/ReplaceSmsMessageAction", "executeAction", 550, "ReplaceSmsMessageAction.java")).q("Not creating notification from ReplaceSmsMessageAction, already notified");
                                }
                                messageCoreData2 = messageCoreData;
                                z2 = z3;
                            } finally {
                            }
                        } else {
                            str = asString2;
                            long j3 = jLongValue2;
                            str2 = asString3;
                            bvdkVar = bvdkVarF;
                            axcyVar = axcyVarF;
                            conversationIdType = conversationIdTypeD;
                            j2 = j3;
                            final Uri uri22 = uri;
                            messageCoreData = (MessageCoreData) this.f.c("ReplaceSmsMessageAction#insertMessage", new ejxr() { // from class: ayeg
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejxr
                                public final Object get() {
                                    final ReplaceSmsMessageAction replaceSmsMessageAction = this.a;
                                    String strI = ((bbca) replaceSmsMessageAction.a.b()).i(bindDataC);
                                    SelfIdentityId selfIdentityIdF = axcyVar.f();
                                    String str3 = asString;
                                    String str4 = str;
                                    long j32 = j2;
                                    long j4 = jLongValue;
                                    boolean z6 = z5;
                                    bveg bvegVar = replaceSmsMessageAction.e;
                                    Uri uri3 = uri22;
                                    boolean z7 = z4;
                                    ConversationIdType conversationIdType2 = conversationIdType;
                                    final MessageCoreData messageCoreDataI = bvegVar.i(uri3, conversationIdType2, strI, selfIdentityIdF, str3, str4, j32, j4, z6, z7, jE);
                                    cqaz.h();
                                    if (!((Boolean) replaceSmsMessageAction.f.c("ReplaceSmsMessageAction#replaceMessage", new ejxr() { // from class: ayei
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejxr
                                        public final Object get() {
                                            ReplaceSmsMessageAction replaceSmsMessageAction2 = replaceSmsMessageAction;
                                            MessageCoreData messageCoreData3 = messageCoreDataI;
                                            final Uri uriU = messageCoreData3.u();
                                            boolean z8 = false;
                                            if (uriU == null) {
                                                return false;
                                            }
                                            brdr brdrVarD = MessagesTable.d();
                                            brdrVarD.A("replaceMessage");
                                            brdrVarD.h(new Function() { // from class: ayeh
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
                                                    brecVar.aa(uriU);
                                                    return brecVar;
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            });
                                            brdrVarD.y(1);
                                            brap brapVar = (brap) brdrVarD.b().p();
                                            try {
                                                if (brapVar.moveToFirst()) {
                                                    messageCoreData3.cc(brapVar.q());
                                                    ((baxe) replaceSmsMessageAction2.b.b()).P(messageCoreData3);
                                                    z8 = true;
                                                }
                                                brapVar.close();
                                                return z8;
                                            } catch (Throwable th2) {
                                                try {
                                                    brapVar.close();
                                                } catch (Throwable th3) {
                                                    th2.addSuppressed(th3);
                                                }
                                                throw th2;
                                            }
                                        }
                                    })).booleanValue()) {
                                        ((bauh) replaceSmsMessageAction.g.b()).a(messageCoreDataI);
                                    }
                                    String str5 = str2;
                                    ((baqi) replaceSmsMessageAction.c.b()).g(conversationIdType2, messageCoreDataI.C(), Long.valueOf(messageCoreDataI.o()), bvdkVar, str5, true);
                                    int i3 = bbbd.a;
                                    replaceSmsMessageAction.d.b(conversationIdType2, ParticipantsTable.b(strI), messageCoreDataI);
                                    return messageCoreDataI;
                                }
                            });
                            cqbd cqbdVarC2 = j.c();
                            cqbdVarC2.I("Received SMS:");
                            cqbdVarC2.o(messageCoreData.C(), messageCoreData.A());
                            cqbdVarC2.A("messageUri", uri22);
                            cqbdVarC2.r();
                            axtl.d(2, this);
                            ((cscx) this.o.b()).b(messageCoreData);
                            cpezVar = (cpez) this.D.b();
                            ecem.b();
                            eieu eieuVarK22 = eiiy.k("MessageAnnotationUtils.extractAndPersistOtp");
                            if (cpezVar.h()) {
                            }
                            eieuVarK22.close();
                            ajhd ajhdVar2 = this.A;
                            int iIntValue22 = num.intValue();
                            elof elofVar2 = (elof) elpg.b.createBuilder();
                            elofVar2.copyOnWrite();
                            elpg elpgVar2 = (elpg) elofVar2.instance;
                            elpgVar2.i = 2;
                            elpgVar2.c = 2 | elpgVar2.c;
                            ajhdVar2.H(messageCoreData, iIntValue22, elofVar2);
                            if (z5) {
                            }
                            messageCoreData2 = messageCoreData;
                            z2 = z3;
                        }
                    }
                    ((cggg) this.G.b()).b();
                    cqca.b = z2;
                }
            }
            eieuVarK.close();
            return messageCoreData2;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final String c() {
        return "Bugle.DataModel.Action.ReplaceSmsMessage.ExecuteAction.Latency";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        C(parcel, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ReplaceSmsMessageAction(Context context, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, crtq crtqVar, aipo aipoVar, cmot cmotVar, bbdl bbdlVar, ajhd ajhdVar, bbfn bbfnVar, aycg aycgVar, bveg bvegVar, dqsn dqsnVar, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, String str, ContentValues contentValues, long j2) {
        super(elgm.REPLACE_SMS_MESSAGE_ACTION);
        this.k = context;
        this.a = fcsuVar;
        this.b = fcsuVar2;
        this.c = fcsuVar3;
        this.l = fcsuVar4;
        this.m = fcsuVar5;
        this.n = fcsuVar6;
        this.o = fcsuVar7;
        this.p = crtqVar;
        this.q = aipoVar;
        this.r = cmotVar;
        this.s = bbdlVar;
        this.A = ajhdVar;
        this.d = bbfnVar;
        this.H = aycgVar;
        this.e = bvegVar;
        this.f = dqsnVar;
        this.B = fcsuVar8;
        this.C = fcsuVar9;
        this.g = fcsuVar10;
        this.D = fcsuVar11;
        this.h = fcsuVar12;
        this.E = fcsuVar13;
        this.F = fcsuVar14;
        this.G = fcsuVar15;
        this.v.t("message_values", contentValues);
        this.v.v("originating_address", str);
        this.v.s("message_logging_id", j2);
    }
}
