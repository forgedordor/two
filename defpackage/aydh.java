package defpackage;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.Telephony;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.axtl;
import j$.time.Duration;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.logging.Level;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aydh {
    public final fcsu A;
    public final fcsu B;
    public final fcsu C;
    public final fcsu D;
    public final awlc E;
    public final fcsu F;
    public final arrc G;
    private final fcsu I;
    private final fcsu J;
    private final fcsu K;
    private final fcsu L;
    private final fcsu M;
    private final fcsu N;
    private final fcsu O;
    private final fcsu P;
    private final fcsu Q;
    private final fcsu R;
    private final fcsu S;
    private final fcsu T;
    private final fcsu U;
    private final fcsu V;
    private final fcsu W;
    private final Optional X;
    private final fcsu Y;
    private final fcsu Z;
    private final fcsu aa;
    private final Optional ab;
    private final fcsu ac;
    private final fcsu ad;
    private final fcsu ae;
    private final fcsu af;
    private final apsl ag;
    private final fcsu ah;
    private final aptb ai;
    private final aqoe aj;
    private final fcsu ak;
    public final Context c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public final fcsu j;
    public final fcsu k;
    public final fcsu l;
    public final fcsu m;
    public final fcsu n;
    public final fcsu o;
    public final fcsu p;
    public final fcsu q;
    public final fcsu r;
    public final eosc s;
    public final fcsu t;
    public final eygg u;
    public final fcsu v;
    public final fcsu w;
    public final dzuc x;
    public final fcsu y;
    public final fcsu z;
    public static final cqce a = cqce.g("BugleDataModel", "ReceiveSmsMessageHelper");
    public static final eksp b = eksp.c("Bugle");
    private static final eksp H = eksp.c("BugleNotifications");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aydh(Context context, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, fcsu fcsuVar16, fcsu fcsuVar17, fcsu fcsuVar18, fcsu fcsuVar19, fcsu fcsuVar20, fcsu fcsuVar21, fcsu fcsuVar22, fcsu fcsuVar23, fcsu fcsuVar24, fcsu fcsuVar25, fcsu fcsuVar26, fcsu fcsuVar27, fcsu fcsuVar28, fcsu fcsuVar29, Optional optional, fcsu fcsuVar30, fcsu fcsuVar31, eosc eoscVar, fcsu fcsuVar32, eygg eyggVar, fcsu fcsuVar33, fcsu fcsuVar34, dzuc dzucVar, fcsu fcsuVar35, fcsu fcsuVar36, fcsu fcsuVar37, fcsu fcsuVar38, Optional optional2, fcsu fcsuVar39, fcsu fcsuVar40, fcsu fcsuVar41, fcsu fcsuVar42, fcsu fcsuVar43, fcsu fcsuVar44, fcsu fcsuVar45, awlc awlcVar, fcsu fcsuVar46, fcsu fcsuVar47, apsl apslVar, fcsu fcsuVar48, aptb aptbVar, arrc arrcVar, aqoe aqoeVar, fcsu fcsuVar49) {
        this.c = context;
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.I = fcsuVar3;
        this.f = fcsuVar4;
        this.g = fcsuVar5;
        this.S = fcsuVar11;
        this.T = fcsuVar13;
        this.U = fcsuVar20;
        this.J = fcsuVar6;
        this.h = fcsuVar7;
        this.K = fcsuVar8;
        this.i = fcsuVar9;
        this.j = fcsuVar10;
        this.L = fcsuVar12;
        this.M = fcsuVar14;
        this.N = fcsuVar15;
        this.O = fcsuVar16;
        this.P = fcsuVar17;
        this.Q = fcsuVar18;
        this.R = fcsuVar19;
        this.V = fcsuVar21;
        this.k = fcsuVar22;
        this.l = fcsuVar23;
        this.m = fcsuVar24;
        this.W = fcsuVar25;
        this.n = fcsuVar26;
        this.o = fcsuVar27;
        this.p = fcsuVar28;
        this.q = fcsuVar29;
        this.X = optional;
        this.r = fcsuVar31;
        this.s = eoscVar;
        this.Y = fcsuVar30;
        this.t = fcsuVar32;
        this.u = eyggVar;
        this.v = fcsuVar33;
        this.w = fcsuVar34;
        this.x = dzucVar;
        this.y = fcsuVar36;
        this.z = fcsuVar37;
        this.aa = fcsuVar38;
        this.ab = optional2;
        this.A = fcsuVar39;
        this.ac = fcsuVar40;
        this.Z = fcsuVar35;
        this.B = fcsuVar41;
        this.D = fcsuVar42;
        this.ad = fcsuVar43;
        this.C = fcsuVar44;
        this.ae = fcsuVar45;
        this.E = awlcVar;
        this.F = fcsuVar46;
        this.af = fcsuVar47;
        this.ag = apslVar;
        this.ah = fcsuVar48;
        this.ai = aptbVar;
        this.G = arrcVar;
        this.aj = aqoeVar;
        this.ak = fcsuVar49;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Uri a(final ContentValues contentValues, boolean z, boolean z2, final UUID uuid) {
        Optional optionalA;
        eieu eieuVarK = eiiy.k("ReceiveSmsMessageHelper.saveToTelephony");
        try {
            contentValues.put("read", z ? 1 : 0);
            contentValues.put("seen", (Integer) 1);
            try {
                Integer asInteger = contentValues.getAsInteger("m_cls");
                num = asInteger != null ? asInteger : 0;
                contentValues.remove("m_cls");
                optionalA = ((cmro) this.ad.b()).a(new fdae() { // from class: aycm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        return this.a.c.getContentResolver().insert(Telephony.Sms.Inbox.CONTENT_URI, contentValues);
                    }
                });
            } catch (NullPointerException e) {
                a.s("Failed to insert SMS into telephony: got NPE from platform", e);
                contentValues.put("m_cls", num);
            }
            if (!optionalA.isPresent()) {
                ((eksl) ((eksl) b.j()).h("com/google/android/apps/messaging/shared/datamodel/action/ReceiveSmsMessageHelper", "saveToTelephony", 1735, "ReceiveSmsMessageHelper.java")).q("Failed to save to telephony. Returning null URI");
                eieuVarK.close();
                return null;
            }
            Uri uri = (Uri) optionalA.get();
            contentValues.put("m_cls", num);
            final Uri uriWithAppendedId = ContentUris.withAppendedId(Telephony.Sms.CONTENT_URI, ContentUris.parseId(uri));
            cqbd cqbdVarA = a.a();
            cqbdVarA.I("Inserted SMS message into telephony.");
            cqbdVarA.A("inbox uri", uri);
            cqbdVarA.A("messageUri", uriWithAppendedId);
            cqbdVarA.B("read", z);
            cqbdVarA.B("notified", z2);
            cqbdVarA.A("threadId", contentValues.getAsString("thread_id"));
            cqbdVarA.r();
            if (this.ag.a()) {
                ((awlc) this.ah.b()).d(new Consumer() { // from class: aycn
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj) {
                        cqce cqceVar = aydh.a;
                        ((cmvv) obj).j(uriWithAppendedId);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            } else {
                this.X.ifPresent(new Consumer() { // from class: ayco
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj) {
                        cqce cqceVar = aydh.a;
                        ((cmvv) ((fcsu) obj).b()).j(uriWithAppendedId);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            }
            if (this.ai.a()) {
                ((awlc) this.ah.b()).d(new Consumer() { // from class: aycp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj) {
                        cqce cqceVar = aydh.a;
                        ((cmvv) obj).a(uriWithAppendedId, uuid);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            }
            ((Optional) ((eyig) this.Y).a).ifPresent(new Consumer() { // from class: aycq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    cqce cqceVar = aydh.a;
                    ((cdzq) obj).a();
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            eieuVarK.close();
            return uriWithAppendedId;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d4 A[Catch: all -> 0x0427, TryCatch #4 {all -> 0x0427, blocks: (B:3:0x000e, B:5:0x001f, B:6:0x0037, B:8:0x0082, B:10:0x0089, B:12:0x00b1, B:14:0x00b9, B:19:0x00c8, B:21:0x00d4, B:26:0x00e5, B:42:0x014f, B:44:0x018c, B:46:0x0193, B:48:0x01a7, B:50:0x01ae, B:52:0x01bc, B:68:0x01f5, B:70:0x01ff, B:71:0x022c, B:73:0x023e, B:75:0x0246, B:77:0x02c3, B:78:0x02ec, B:80:0x031c, B:81:0x0333, B:83:0x0347, B:84:0x034b, B:86:0x0351, B:88:0x0357, B:106:0x03c8, B:90:0x0365, B:92:0x0382, B:93:0x039d, B:95:0x03a3, B:97:0x03a9, B:103:0x03c3, B:104:0x03c6, B:49:0x01aa, B:45:0x018f, B:114:0x0423, B:115:0x0426, B:112:0x0421, B:101:0x03c1, B:53:0x01c8, B:54:0x01d4, B:56:0x01da, B:59:0x01e8, B:65:0x01f0, B:66:0x01f3, B:27:0x0114, B:28:0x0120, B:30:0x0126, B:33:0x013a, B:39:0x0146, B:40:0x0149), top: B:131:0x000e, inners: #0, #1, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0126 A[Catch: all -> 0x041f, TRY_LEAVE, TryCatch #9 {all -> 0x041f, blocks: (B:27:0x0114, B:28:0x0120, B:30:0x0126, B:33:0x013a, B:39:0x0146, B:40:0x0149, B:31:0x0136, B:37:0x0144), top: B:140:0x0114, outer: #4, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x018c A[Catch: all -> 0x0427, TryCatch #4 {all -> 0x0427, blocks: (B:3:0x000e, B:5:0x001f, B:6:0x0037, B:8:0x0082, B:10:0x0089, B:12:0x00b1, B:14:0x00b9, B:19:0x00c8, B:21:0x00d4, B:26:0x00e5, B:42:0x014f, B:44:0x018c, B:46:0x0193, B:48:0x01a7, B:50:0x01ae, B:52:0x01bc, B:68:0x01f5, B:70:0x01ff, B:71:0x022c, B:73:0x023e, B:75:0x0246, B:77:0x02c3, B:78:0x02ec, B:80:0x031c, B:81:0x0333, B:83:0x0347, B:84:0x034b, B:86:0x0351, B:88:0x0357, B:106:0x03c8, B:90:0x0365, B:92:0x0382, B:93:0x039d, B:95:0x03a3, B:97:0x03a9, B:103:0x03c3, B:104:0x03c6, B:49:0x01aa, B:45:0x018f, B:114:0x0423, B:115:0x0426, B:112:0x0421, B:101:0x03c1, B:53:0x01c8, B:54:0x01d4, B:56:0x01da, B:59:0x01e8, B:65:0x01f0, B:66:0x01f3, B:27:0x0114, B:28:0x0120, B:30:0x0126, B:33:0x013a, B:39:0x0146, B:40:0x0149), top: B:131:0x000e, inners: #0, #1, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x018f A[Catch: all -> 0x0427, TryCatch #4 {all -> 0x0427, blocks: (B:3:0x000e, B:5:0x001f, B:6:0x0037, B:8:0x0082, B:10:0x0089, B:12:0x00b1, B:14:0x00b9, B:19:0x00c8, B:21:0x00d4, B:26:0x00e5, B:42:0x014f, B:44:0x018c, B:46:0x0193, B:48:0x01a7, B:50:0x01ae, B:52:0x01bc, B:68:0x01f5, B:70:0x01ff, B:71:0x022c, B:73:0x023e, B:75:0x0246, B:77:0x02c3, B:78:0x02ec, B:80:0x031c, B:81:0x0333, B:83:0x0347, B:84:0x034b, B:86:0x0351, B:88:0x0357, B:106:0x03c8, B:90:0x0365, B:92:0x0382, B:93:0x039d, B:95:0x03a3, B:97:0x03a9, B:103:0x03c3, B:104:0x03c6, B:49:0x01aa, B:45:0x018f, B:114:0x0423, B:115:0x0426, B:112:0x0421, B:101:0x03c1, B:53:0x01c8, B:54:0x01d4, B:56:0x01da, B:59:0x01e8, B:65:0x01f0, B:66:0x01f3, B:27:0x0114, B:28:0x0120, B:30:0x0126, B:33:0x013a, B:39:0x0146, B:40:0x0149), top: B:131:0x000e, inners: #0, #1, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01a7 A[Catch: all -> 0x0427, TryCatch #4 {all -> 0x0427, blocks: (B:3:0x000e, B:5:0x001f, B:6:0x0037, B:8:0x0082, B:10:0x0089, B:12:0x00b1, B:14:0x00b9, B:19:0x00c8, B:21:0x00d4, B:26:0x00e5, B:42:0x014f, B:44:0x018c, B:46:0x0193, B:48:0x01a7, B:50:0x01ae, B:52:0x01bc, B:68:0x01f5, B:70:0x01ff, B:71:0x022c, B:73:0x023e, B:75:0x0246, B:77:0x02c3, B:78:0x02ec, B:80:0x031c, B:81:0x0333, B:83:0x0347, B:84:0x034b, B:86:0x0351, B:88:0x0357, B:106:0x03c8, B:90:0x0365, B:92:0x0382, B:93:0x039d, B:95:0x03a3, B:97:0x03a9, B:103:0x03c3, B:104:0x03c6, B:49:0x01aa, B:45:0x018f, B:114:0x0423, B:115:0x0426, B:112:0x0421, B:101:0x03c1, B:53:0x01c8, B:54:0x01d4, B:56:0x01da, B:59:0x01e8, B:65:0x01f0, B:66:0x01f3, B:27:0x0114, B:28:0x0120, B:30:0x0126, B:33:0x013a, B:39:0x0146, B:40:0x0149), top: B:131:0x000e, inners: #0, #1, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01aa A[Catch: all -> 0x0427, TryCatch #4 {all -> 0x0427, blocks: (B:3:0x000e, B:5:0x001f, B:6:0x0037, B:8:0x0082, B:10:0x0089, B:12:0x00b1, B:14:0x00b9, B:19:0x00c8, B:21:0x00d4, B:26:0x00e5, B:42:0x014f, B:44:0x018c, B:46:0x0193, B:48:0x01a7, B:50:0x01ae, B:52:0x01bc, B:68:0x01f5, B:70:0x01ff, B:71:0x022c, B:73:0x023e, B:75:0x0246, B:77:0x02c3, B:78:0x02ec, B:80:0x031c, B:81:0x0333, B:83:0x0347, B:84:0x034b, B:86:0x0351, B:88:0x0357, B:106:0x03c8, B:90:0x0365, B:92:0x0382, B:93:0x039d, B:95:0x03a3, B:97:0x03a9, B:103:0x03c3, B:104:0x03c6, B:49:0x01aa, B:45:0x018f, B:114:0x0423, B:115:0x0426, B:112:0x0421, B:101:0x03c1, B:53:0x01c8, B:54:0x01d4, B:56:0x01da, B:59:0x01e8, B:65:0x01f0, B:66:0x01f3, B:27:0x0114, B:28:0x0120, B:30:0x0126, B:33:0x013a, B:39:0x0146, B:40:0x0149), top: B:131:0x000e, inners: #0, #1, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01bc A[Catch: all -> 0x0427, TRY_LEAVE, TryCatch #4 {all -> 0x0427, blocks: (B:3:0x000e, B:5:0x001f, B:6:0x0037, B:8:0x0082, B:10:0x0089, B:12:0x00b1, B:14:0x00b9, B:19:0x00c8, B:21:0x00d4, B:26:0x00e5, B:42:0x014f, B:44:0x018c, B:46:0x0193, B:48:0x01a7, B:50:0x01ae, B:52:0x01bc, B:68:0x01f5, B:70:0x01ff, B:71:0x022c, B:73:0x023e, B:75:0x0246, B:77:0x02c3, B:78:0x02ec, B:80:0x031c, B:81:0x0333, B:83:0x0347, B:84:0x034b, B:86:0x0351, B:88:0x0357, B:106:0x03c8, B:90:0x0365, B:92:0x0382, B:93:0x039d, B:95:0x03a3, B:97:0x03a9, B:103:0x03c3, B:104:0x03c6, B:49:0x01aa, B:45:0x018f, B:114:0x0423, B:115:0x0426, B:112:0x0421, B:101:0x03c1, B:53:0x01c8, B:54:0x01d4, B:56:0x01da, B:59:0x01e8, B:65:0x01f0, B:66:0x01f3, B:27:0x0114, B:28:0x0120, B:30:0x0126, B:33:0x013a, B:39:0x0146, B:40:0x0149), top: B:131:0x000e, inners: #0, #1, #8, #9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final aydd b(final aydc aydcVar) {
        String str;
        String str2;
        final MessageCoreData messageCoreData;
        feeg feegVar;
        axlw axlwVar;
        final ParticipantsTable.BindData bindDataB;
        eieu eieuVarK = eiiy.k("ReceiveSmsMessageHelper.insertMessageInBugleDb");
        try {
            cqce cqceVar = a;
            cqceVar.m("insertMessageInBugleDb");
            dzuc dzucVar = this.x;
            dzub dzubVarD = dzucVar.d();
            if (aydcVar.r()) {
                cqbd cqbdVarC = cqceVar.c();
                cqbdVarC.I("skip writing to local database.");
                cqbdVarC.A("messageUri", aydcVar.f());
                cqbdVarC.r();
                axlwVar = null;
            } else {
                cqaz.f(craf.i(this.c));
                ContentValues contentValuesE = aydcVar.e();
                final ParticipantsTable.BindData bindDataI = aydcVar.i();
                ConversationIdType conversationIdTypeH = aydcVar.h();
                final Uri uriF = aydcVar.f();
                final bvdk bvdkVarJ = aydcVar.j();
                final long jC = aydcVar.c();
                final boolean zP = aydcVar.p();
                final boolean zQ = aydcVar.q();
                bvdz bvdzVarK = aydcVar.k();
                final long jB = aydcVar.b();
                final String asString = contentValuesE.getAsString("body");
                final String asString2 = contentValuesE.getAsString("subject");
                Long asLong = contentValuesE.getAsLong("date_sent");
                long jLongValue = asLong != null ? asLong.longValue() : 0L;
                final int iA = aydcVar.a();
                final axcy axcyVarF = ((bbdl) this.J.b()).f(iA);
                Integer asInteger = contentValuesE.getAsInteger("reply_path_present");
                String asString3 = contentValuesE.getAsString("service_center");
                try {
                    if (asInteger != null) {
                        str = "insertMessageInBugleDb";
                        if (asInteger.intValue() == 1 && !TextUtils.isEmpty(asString3)) {
                            str2 = "ReceiveSmsMessageHelper#insertMessageInBugleDb";
                        }
                        final String strV = bindDataI.V();
                        Integer asInteger2 = contentValuesE.getAsInteger("m_cls");
                        int iA2 = asInteger2 == null ? elpc.a(asInteger2.intValue()) : 1;
                        int i = iA2 != 0 ? 1 : iA2;
                        MessageCoreData messageCoreDataO = ((baxe) this.I.b()).o(conversationIdTypeH);
                        String str3 = str2;
                        auvh.h(((crbi) this.T.b()).c(messageCoreDataO, elny.INCOMING));
                        eygg eyggVar = this.u;
                        bayc baycVar = (bayc) eyggVar.b();
                        eieu eieuVarH = eiiy.h("OnSmsMessageReceivedCompositeListener.beforeMessageInserted");
                        for (baye bayeVar : (Set) baycVar.a.b()) {
                            MessageCoreData messageCoreData2 = messageCoreDataO;
                            ConversationIdType conversationIdType = conversationIdTypeH;
                            eieu eieuVarC = bayeVar.c();
                            try {
                                bayeVar.e(asString);
                                fczl.a(eieuVarC, null);
                                conversationIdTypeH = conversationIdType;
                                messageCoreDataO = messageCoreData2;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    fczl.a(eieuVarC, th);
                                    throw th2;
                                }
                            }
                        }
                        MessageCoreData messageCoreData3 = messageCoreDataO;
                        final ConversationIdType conversationIdType2 = conversationIdTypeH;
                        fczl.a(eieuVarH, null);
                        final long j = jLongValue;
                        final String str4 = asString3;
                        String str5 = str;
                        messageCoreData = (MessageCoreData) ((dqsn) this.U.b()).c(str3, new ejxr() { // from class: aycv
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                            @Override // defpackage.ejxr
                            public final Object get() throws IOException {
                                fhaz fhazVarM;
                                final aydh aydhVar = this.a;
                                bbca bbcaVar = (bbca) aydhVar.d.b();
                                final ParticipantsTable.BindData bindData = bindDataI;
                                bbcaVar.i(bindData);
                                final bvdk bvdkVar = bvdkVarJ;
                                ConversationIdType conversationIdTypeC = conversationIdType2;
                                if (botm.b(conversationIdTypeC) == null) {
                                    final int i2 = iA;
                                    eksp ekspVar = aydh.b;
                                    ((eksl) ekspVar.a(Level.WARNING).h("com/google/android/apps/messaging/shared/datamodel/action/ReceiveSmsMessageHelper", "insertMessageInBugleDb", 1054, "ReceiveSmsMessageHelper.java")).t("Conversation disappeared, %s", conversationIdTypeC);
                                    ((eksl) ekspVar.a(Level.INFO).h("com/google/android/apps/messaging/shared/datamodel/action/ReceiveSmsMessageHelper", "getOrCreateConversationWithBcm", 1346, "ReceiveSmsMessageHelper.java")).q("Attempting to recreate conversation with BCM");
                                    avpc avpcVar = (avpc) aydhVar.t.b();
                                    String strV2 = bindData.V();
                                    strV2.getClass();
                                    conversationIdTypeC = avpcVar.b(strV2, new fcsu() { // from class: aycj
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fcsu
                                        public final Object b() {
                                            aydh aydhVar2 = aydhVar;
                                            baqz baqzVarD = ((cnqt) aydhVar2.z.b()).f(((alrj) aydhVar2.v.b()).q(bindData), i2).d();
                                            baqzVarD.f(bvdkVar);
                                            return baqzVarD.y();
                                        }
                                    }).C();
                                    ((eksl) ekspVar.a(Level.WARNING).h("com/google/android/apps/messaging/shared/datamodel/action/ReceiveSmsMessageHelper", "insertMessageInBugleDb", 1060, "ReceiveSmsMessageHelper.java")).t("Created conversation with BCM, created conversationId: %s", conversationIdTypeC);
                                }
                                ConversationIdType conversationIdType3 = conversationIdTypeC;
                                aydc aydcVar2 = aydcVar;
                                if (aydcVar2.o()) {
                                    if (aydcVar2.n()) {
                                    } else {
                                        cdmg.b(conversationIdType3);
                                    }
                                }
                                long j2 = jB;
                                boolean z = zQ;
                                boolean z2 = zP;
                                long j3 = jC;
                                long j4 = j;
                                String str6 = asString2;
                                MessageCoreData messageCoreDataI = ((bveg) aydhVar.o.b()).i(uriF, conversationIdType3, bindData.R(), axcyVarF.f(), asString, str6, j4, j3, z2, z, j2);
                                if (aydcVar2.l() != null) {
                                    messageCoreDataI.bA(Optional.ofNullable(aydcVar2.l()));
                                }
                                if (aydhVar.G.a() && (fhazVarM = aydcVar2.m()) != null) {
                                    messageCoreDataI.bV(fhazVarM);
                                }
                                bayc baycVar2 = (bayc) aydhVar.u.b();
                                eieu eieuVarH2 = eiiy.h("OnSmsMessageReceivedCompositeListener.onBeforeInsertedInTransaction");
                                try {
                                    for (baye bayeVar2 : (Set) baycVar2.a.b()) {
                                        eieu eieuVarC2 = bayeVar2.c();
                                        try {
                                            bayeVar2.g(messageCoreDataI);
                                            fczl.a(eieuVarC2, null);
                                        } catch (Throwable th3) {
                                            try {
                                                throw th3;
                                            } catch (Throwable th4) {
                                                fczl.a(eieuVarC2, th3);
                                                throw th4;
                                            }
                                        }
                                    }
                                    fczl.a(eieuVarH2, null);
                                    ((bydb) aydhVar.p.b()).g(messageCoreDataI);
                                    MessageIdType messageIdTypeA = ((bauh) aydhVar.A.b()).a(messageCoreDataI);
                                    cqbd cqbdVarC2 = aydh.a.c();
                                    cqbdVarC2.d(messageIdTypeA);
                                    cqbdVarC2.I("Inserted message");
                                    cqbdVarC2.r();
                                    if (!messageCoreDataI.cF()) {
                                        eieu eieuVarK2 = eiiy.k("ReceiveSmsMessageHelper.extractAndPersistOtp");
                                        try {
                                            ((cpez) aydhVar.j.b()).f(messageCoreDataI);
                                            String str7 = str4;
                                            eieuVarK2.close();
                                            ((baqi) aydhVar.f.b()).g(conversationIdType3, messageCoreDataI.C(), Long.valueOf(messageCoreDataI.o()), bvdkVar, str7, true);
                                            ((cjoj) aydhVar.w.b()).a(conversationIdType3);
                                            ((bxlc) aydhVar.l.b()).e(conversationIdType3, true);
                                        } finally {
                                        }
                                    }
                                    String str8 = strV;
                                    String strR = bindData.R();
                                    int i3 = bbbd.a;
                                    ParticipantsTable.BindData bindDataB2 = ParticipantsTable.b(strR);
                                    ParticipantsTable.BindData bindDataD = bbbd.d(aydhVar.c, bindDataB2, str8);
                                    if (bindDataD != null) {
                                        if (bindDataD.u() == -3) {
                                            ((ayqe) aydhVar.k.b()).a(bindDataD).x(115, TimeUnit.SECONDS.toMillis(10L));
                                        }
                                        ((bxkp) aydhVar.n.b()).b(bindDataD);
                                        ((bakt) aydhVar.e.b()).R(bindData.R());
                                        bindDataB2 = bindDataD;
                                    }
                                    ((bbfn) aydhVar.m.b()).b(conversationIdType3, bindDataB2, messageCoreDataI);
                                    return messageCoreDataI;
                                } catch (Throwable th5) {
                                    try {
                                        throw th5;
                                    } catch (Throwable th6) {
                                        fczl.a(eieuVarH2, th5);
                                        throw th6;
                                    }
                                }
                            }
                        });
                        MessageIdType messageIdTypeC = messageCoreData != null ? bary.a : messageCoreData.C();
                        cqbd cqbdVarC2 = cqceVar.c();
                        cqbdVarC2.I("Received SMS message.");
                        cqbdVarC2.d(messageIdTypeC);
                        cqbdVarC2.u(',');
                        cqbdVarC2.c(messageCoreData != null ? barn.a : messageCoreData.A());
                        cqbdVarC2.A(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI, uriF);
                        cqbdVarC2.r();
                        if (messageCoreData == null) {
                            bayc baycVar2 = (bayc) eyggVar.b();
                            eieuVarH = eiiy.h("OnSmsMessageReceivedCompositeListener.afterMessageInsertedInCriticalPath");
                            try {
                                for (baye bayeVar2 : (Set) baycVar2.a.b()) {
                                    eieu eieuVarC2 = bayeVar2.c();
                                    try {
                                        bayeVar2.gb(messageCoreData);
                                        fczl.a(eieuVarC2, null);
                                    } catch (Throwable th3) {
                                        try {
                                            throw th3;
                                        } catch (Throwable th4) {
                                            fczl.a(eieuVarC2, th3);
                                            throw th4;
                                        }
                                    }
                                }
                                feegVar = null;
                                fczl.a(eieuVarH, null);
                                Optional optional = this.ab;
                                optional.isPresent();
                                if (messageCoreData3 != null) {
                                    Object obj = optional.get();
                                    final MessageIdType messageIdTypeC2 = messageCoreData3.C();
                                    final ConversationIdType conversationIdTypeA = messageCoreData.A();
                                    final cvrh cvrhVar = (cvrh) obj;
                                    auvh.h(eijx.g(new Callable() { // from class: cvre
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.concurrent.Callable
                                        public final Object call() {
                                            String[] strArr = bqcn.a;
                                            bqcc bqccVar = new bqcc();
                                            final MessageIdType messageIdType = messageIdTypeC2;
                                            bqccVar.c(new Function() { // from class: cvrg
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj2) {
                                                    bqcm bqcmVar = (bqcm) obj2;
                                                    bqcmVar.b(ezah.NUDGE_CLASSIFICATION);
                                                    bqcmVar.d(messageIdType);
                                                    return bqcmVar;
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            });
                                            return bqccVar.b().a();
                                        }
                                    }, ((cvrh) obj).b).i(new eooz() { // from class: cvrf
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        /* JADX DEBUG: Multi-variable search result rejected for r6v2, resolved type: E */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // defpackage.eooz
                                        public final ListenableFuture a(Object obj2) {
                                            ekgb ekgbVar = (ekgb) obj2;
                                            int size = ekgbVar.size();
                                            if (size != 1) {
                                                return eijx.e(Integer.valueOf(size));
                                            }
                                            ConversationIdType conversationIdType3 = conversationIdTypeA;
                                            MessageIdType messageIdType = messageIdTypeC2;
                                            cvrh cvrhVar2 = cvrhVar;
                                            return cvrhVar2.c.a(messageIdType, conversationIdType3, ((bqbg) ekgbVar.get(0)).k(), elpn.DISMISS).h(new ejvr() { // from class: cvrd
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.ejvr
                                                public final Object apply(Object obj3) {
                                                    return 1;
                                                }
                                            }, cvrhVar2.a);
                                        }
                                    }, ((cvrh) obj).a));
                                }
                                fcsu fcsuVar = this.v;
                                final alqm alqmVarT = ((alrj) fcsuVar.b()).t(bindDataI);
                                String strAB = messageCoreData.aB();
                                if (strAB != null) {
                                    int i2 = bbbd.a;
                                    bindDataB = ParticipantsTable.b(strAB);
                                } else {
                                    bindDataB = null;
                                }
                                ((cscx) this.K.b()).b(messageCoreData);
                                awxu awxuVar = (awxu) this.af.b();
                                auvh.h(auvw.c(awxuVar.b, fcyi.a, fdjz.a, new awxs(awxuVar, iA, null)).h(new ejvr() { // from class: aycw
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        final awxn awxnVar = (awxn) obj2;
                                        final MessageCoreData messageCoreData4 = messageCoreData;
                                        final aydh aydhVar = this.a;
                                        final alqm alqmVar = alqmVarT;
                                        aydhVar.E.d(new Consumer() { // from class: ayck
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Consumer
                                            /* renamed from: accept */
                                            public final void z(Object obj3) {
                                                awxnVar.b();
                                                ((bayf) obj3).c(messageCoreData4.A(), ((anty) aydhVar.F.b()).h(alqmVar));
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                return Consumer$CC.$default$andThen(this, consumer);
                                            }
                                        });
                                        return awxnVar;
                                    }
                                }, this.s).e(IllegalArgumentException.class, new ejvr() { // from class: aycx
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        eksl ekslVar = (eksl) ((eksl) aydh.b.j()).g((IllegalArgumentException) obj2);
                                        ekslVar.X(cqnc.w, Integer.valueOf(iA));
                                        ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/datamodel/action/ReceiveSmsMessageHelper", "insertMessageInBugleDb", 1227, "ReceiveSmsMessageHelper.java")).q("Did not notify onIncomingSmsAfterInserted");
                                        return null;
                                    }
                                }, eoqg.a));
                                elof elofVar = (elof) elpg.b.createBuilder();
                                elofVar.copyOnWrite();
                                elpg elpgVar = (elpg) elofVar.instance;
                                elpgVar.i = 2;
                                elpgVar.c = 2 | elpgVar.c;
                                boolean zCM = messageCoreData.cM();
                                elofVar.copyOnWrite();
                                elpg elpgVar2 = (elpg) elofVar.instance;
                                elpgVar2.d |= 1073741824;
                                elpgVar2.ag = zCM;
                                elofVar.copyOnWrite();
                                elpg elpgVar3 = (elpg) elofVar.instance;
                                elpgVar3.at = i - 1;
                                elpgVar3.e |= 2048;
                                if (this.aj.a()) {
                                    elofVar.a(((aixq) this.ak.b()).a(ekgb.r(((alrj) fcsuVar.b()).u(((axls) aydcVar.g()).a, aydcVar.a()))));
                                }
                                fcsu fcsuVar2 = this.L;
                                ((ajhd) fcsuVar2.b()).H(messageCoreData, aydcVar.a(), elofVar);
                                ((eksl) ((eksl) H.h()).h("com/google/android/apps/messaging/shared/datamodel/action/ReceiveSmsMessageHelper", str5, 1234, "ReceiveSmsMessageHelper.java")).q("Creating notification from ReceiveSmsMessageHelper");
                                if (!messageCoreData.cF()) {
                                    ((cgpi) this.Z.b()).b(messageCoreData.A(), Duration.ofMillis(messageCoreData.o()), false);
                                }
                                ((Optional) this.N.b()).ifPresent(new Consumer() { // from class: aycy
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Consumer
                                    /* renamed from: accept */
                                    public final void z(Object obj2) {
                                        cqce cqceVar2 = aydh.a;
                                        ((aikq) obj2).a(messageCoreData, bindDataB);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                        return Consumer$CC.$default$andThen(this, consumer);
                                    }
                                });
                                bvdz bvdzVarD = bvdz.VERIFICATION_NA;
                                if (bindDataB != null) {
                                    bvdzVarD = bindDataB.D();
                                }
                                if (bvdzVarK.a() || bvdzVarD.a() || ((cmvy) this.P.b()).i(strV)) {
                                    ((ajhd) fcsuVar2.b()).m(ejwk.b(strV), aydcVar.a(), messageIdTypeC.b(), ejwk.b(asString), bvdzVarK);
                                    if (zQ) {
                                        ((ajhd) fcsuVar2.b()).l(ejwk.b(strV), aydcVar.a(), messageIdTypeC.b(), ejwk.b(asString), bvdzVarK);
                                    }
                                    if (!bvdzVarK.a() && bvdzVarD.a()) {
                                        ((ajhd) fcsuVar2.b()).R(ejwk.b(strV), aydcVar.a(), messageIdTypeC.b());
                                    }
                                }
                            } finally {
                            }
                        } else {
                            feegVar = null;
                        }
                        ConversationIdType conversationIdTypeA2 = messageCoreData.A();
                        ((bxlc) this.l.b()).l(conversationIdTypeA2, messageIdTypeC, new String[0]);
                        cqca.b = false;
                        ((ajfo) this.O.b()).b(new dzfh("SMS received"));
                        dzucVar.f(dzubVarD, new dzfh(str3), feegVar, dzua.SUCCESS);
                        axlwVar = new axlw(messageCoreData, bindDataI, messageIdTypeC, conversationIdTypeA2, new cnqj(aydcVar.d()), aydcVar.o(), aydcVar.c(), aydcVar.a(), aydcVar.g());
                    } else {
                        str = "insertMessageInBugleDb";
                    }
                    while (r7.hasNext()) {
                    }
                    MessageCoreData messageCoreData32 = messageCoreDataO;
                    final ConversationIdType conversationIdType22 = conversationIdTypeH;
                    fczl.a(eieuVarH, null);
                    final long j2 = jLongValue;
                    final String str42 = asString3;
                    String str52 = str;
                    messageCoreData = (MessageCoreData) ((dqsn) this.U.b()).c(str3, new ejxr() { // from class: aycv
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                        @Override // defpackage.ejxr
                        public final Object get() throws IOException {
                            fhaz fhazVarM;
                            final aydh aydhVar = this.a;
                            bbca bbcaVar = (bbca) aydhVar.d.b();
                            final ParticipantsTable.BindData bindData = bindDataI;
                            bbcaVar.i(bindData);
                            final bvdk bvdkVar = bvdkVarJ;
                            ConversationIdType conversationIdTypeC = conversationIdType22;
                            if (botm.b(conversationIdTypeC) == null) {
                                final int i22 = iA;
                                eksp ekspVar = aydh.b;
                                ((eksl) ekspVar.a(Level.WARNING).h("com/google/android/apps/messaging/shared/datamodel/action/ReceiveSmsMessageHelper", "insertMessageInBugleDb", 1054, "ReceiveSmsMessageHelper.java")).t("Conversation disappeared, %s", conversationIdTypeC);
                                ((eksl) ekspVar.a(Level.INFO).h("com/google/android/apps/messaging/shared/datamodel/action/ReceiveSmsMessageHelper", "getOrCreateConversationWithBcm", 1346, "ReceiveSmsMessageHelper.java")).q("Attempting to recreate conversation with BCM");
                                avpc avpcVar = (avpc) aydhVar.t.b();
                                String strV2 = bindData.V();
                                strV2.getClass();
                                conversationIdTypeC = avpcVar.b(strV2, new fcsu() { // from class: aycj
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fcsu
                                    public final Object b() {
                                        aydh aydhVar2 = aydhVar;
                                        baqz baqzVarD = ((cnqt) aydhVar2.z.b()).f(((alrj) aydhVar2.v.b()).q(bindData), i22).d();
                                        baqzVarD.f(bvdkVar);
                                        return baqzVarD.y();
                                    }
                                }).C();
                                ((eksl) ekspVar.a(Level.WARNING).h("com/google/android/apps/messaging/shared/datamodel/action/ReceiveSmsMessageHelper", "insertMessageInBugleDb", 1060, "ReceiveSmsMessageHelper.java")).t("Created conversation with BCM, created conversationId: %s", conversationIdTypeC);
                            }
                            ConversationIdType conversationIdType3 = conversationIdTypeC;
                            aydc aydcVar2 = aydcVar;
                            if (aydcVar2.o()) {
                                if (aydcVar2.n()) {
                                } else {
                                    cdmg.b(conversationIdType3);
                                }
                            }
                            long j22 = jB;
                            boolean z = zQ;
                            boolean z2 = zP;
                            long j3 = jC;
                            long j4 = j2;
                            String str6 = asString2;
                            MessageCoreData messageCoreDataI = ((bveg) aydhVar.o.b()).i(uriF, conversationIdType3, bindData.R(), axcyVarF.f(), asString, str6, j4, j3, z2, z, j22);
                            if (aydcVar2.l() != null) {
                                messageCoreDataI.bA(Optional.ofNullable(aydcVar2.l()));
                            }
                            if (aydhVar.G.a() && (fhazVarM = aydcVar2.m()) != null) {
                                messageCoreDataI.bV(fhazVarM);
                            }
                            bayc baycVar22 = (bayc) aydhVar.u.b();
                            eieu eieuVarH2 = eiiy.h("OnSmsMessageReceivedCompositeListener.onBeforeInsertedInTransaction");
                            try {
                                for (baye bayeVar22 : (Set) baycVar22.a.b()) {
                                    eieu eieuVarC22 = bayeVar22.c();
                                    try {
                                        bayeVar22.g(messageCoreDataI);
                                        fczl.a(eieuVarC22, null);
                                    } catch (Throwable th32) {
                                        try {
                                            throw th32;
                                        } catch (Throwable th42) {
                                            fczl.a(eieuVarC22, th32);
                                            throw th42;
                                        }
                                    }
                                }
                                fczl.a(eieuVarH2, null);
                                ((bydb) aydhVar.p.b()).g(messageCoreDataI);
                                MessageIdType messageIdTypeA = ((bauh) aydhVar.A.b()).a(messageCoreDataI);
                                cqbd cqbdVarC22 = aydh.a.c();
                                cqbdVarC22.d(messageIdTypeA);
                                cqbdVarC22.I("Inserted message");
                                cqbdVarC22.r();
                                if (!messageCoreDataI.cF()) {
                                    eieu eieuVarK2 = eiiy.k("ReceiveSmsMessageHelper.extractAndPersistOtp");
                                    try {
                                        ((cpez) aydhVar.j.b()).f(messageCoreDataI);
                                        String str7 = str42;
                                        eieuVarK2.close();
                                        ((baqi) aydhVar.f.b()).g(conversationIdType3, messageCoreDataI.C(), Long.valueOf(messageCoreDataI.o()), bvdkVar, str7, true);
                                        ((cjoj) aydhVar.w.b()).a(conversationIdType3);
                                        ((bxlc) aydhVar.l.b()).e(conversationIdType3, true);
                                    } finally {
                                    }
                                }
                                String str8 = strV;
                                String strR = bindData.R();
                                int i3 = bbbd.a;
                                ParticipantsTable.BindData bindDataB2 = ParticipantsTable.b(strR);
                                ParticipantsTable.BindData bindDataD = bbbd.d(aydhVar.c, bindDataB2, str8);
                                if (bindDataD != null) {
                                    if (bindDataD.u() == -3) {
                                        ((ayqe) aydhVar.k.b()).a(bindDataD).x(115, TimeUnit.SECONDS.toMillis(10L));
                                    }
                                    ((bxkp) aydhVar.n.b()).b(bindDataD);
                                    ((bakt) aydhVar.e.b()).R(bindData.R());
                                    bindDataB2 = bindDataD;
                                }
                                ((bbfn) aydhVar.m.b()).b(conversationIdType3, bindDataB2, messageCoreDataI);
                                return messageCoreDataI;
                            } catch (Throwable th5) {
                                try {
                                    throw th5;
                                } catch (Throwable th6) {
                                    fczl.a(eieuVarH2, th5);
                                    throw th6;
                                }
                            }
                        }
                    });
                    MessageIdType messageIdTypeC3 = messageCoreData != null ? bary.a : messageCoreData.C();
                    cqbd cqbdVarC22 = cqceVar.c();
                    cqbdVarC22.I("Received SMS message.");
                    cqbdVarC22.d(messageIdTypeC3);
                    cqbdVarC22.u(',');
                    cqbdVarC22.c(messageCoreData != null ? barn.a : messageCoreData.A());
                    cqbdVarC22.A(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI, uriF);
                    cqbdVarC22.r();
                    if (messageCoreData == null) {
                    }
                    ConversationIdType conversationIdTypeA22 = messageCoreData.A();
                    ((bxlc) this.l.b()).l(conversationIdTypeA22, messageIdTypeC3, new String[0]);
                    cqca.b = false;
                    ((ajfo) this.O.b()).b(new dzfh("SMS received"));
                    dzucVar.f(dzubVarD, new dzfh(str3), feegVar, dzua.SUCCESS);
                    axlwVar = new axlw(messageCoreData, bindDataI, messageIdTypeC3, conversationIdTypeA22, new cnqj(aydcVar.d()), aydcVar.o(), aydcVar.c(), aydcVar.a(), aydcVar.g());
                } finally {
                }
                str2 = "ReceiveSmsMessageHelper#insertMessageInBugleDb";
                asString3 = null;
                final String strV2 = bindDataI.V();
                Integer asInteger22 = contentValuesE.getAsInteger("m_cls");
                if (asInteger22 == null) {
                }
                if (iA2 != 0) {
                }
                MessageCoreData messageCoreDataO2 = ((baxe) this.I.b()).o(conversationIdTypeH);
                String str32 = str2;
                auvh.h(((crbi) this.T.b()).c(messageCoreDataO2, elny.INCOMING));
                eygg eyggVar2 = this.u;
                bayc baycVar3 = (bayc) eyggVar2.b();
                eieu eieuVarH2 = eiiy.h("OnSmsMessageReceivedCompositeListener.beforeMessageInserted");
            }
            eieuVarK.close();
            return axlwVar;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ayde c(aydd ayddVar, cldb cldbVar) throws Throwable {
        ConversationIdType conversationIdTypeE = ayddVar.e();
        ParticipantsTable.BindData bindDataG = ayddVar.g();
        if (!craf.i(this.c) && cldbVar != null) {
            ejwl.b(true, "ProcessPendingMessagesAction: empty processing receiver");
            axtl.a aVar = (axtl.a) cqtf.a(axtl.a.class);
            if (aVar.cO().G()) {
                long epochMilli = aVar.y().f().toEpochMilli();
                if (aVar.aM().d(2, epochMilli)) {
                    ekrw ekrwVarH = axtl.a.h();
                    ekrwVarH.X(eksq.a, "BugleDataModel");
                    ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "processPendingMessagesFromReceiver", 344, "PendingMessagesProcessor.java")).q("PendingMessagesProcessor: skipped - too frequent");
                } else {
                    axtn axtnVarAL = aVar.aL();
                    fcsu fcsuVar = axtnVarAL.a;
                    ayqj ayqjVar = (ayqj) axtnVarAL.b.b();
                    ayqjVar.getClass();
                    cogw cogwVar = (cogw) axtnVarAL.c.b();
                    cogwVar.getClass();
                    fcsu fcsuVar2 = axtnVarAL.d;
                    cqbm cqbmVar = (cqbm) axtnVarAL.e.b();
                    cqbmVar.getClass();
                    fcsu fcsuVar3 = axtnVarAL.f;
                    ajhd ajhdVar = (ajhd) axtnVarAL.g.b();
                    ajhdVar.getClass();
                    axxy axxyVar = (axxy) axtnVarAL.h.b();
                    axxyVar.getClass();
                    ayqd ayqdVar = (ayqd) axtnVarAL.i.b();
                    ayqdVar.getClass();
                    ayqx ayqxVar = (ayqx) axtnVarAL.j.b();
                    ayqxVar.getClass();
                    axsj axsjVar = (axsj) axtnVarAL.k.b();
                    axsjVar.getClass();
                    bveg bvegVar = (bveg) axtnVarAL.l.b();
                    bvegVar.getClass();
                    aypv aypvVar = (aypv) axtnVarAL.m.b();
                    aypvVar.getClass();
                    ayrm ayrmVar = (ayrm) axtnVarAL.n.b();
                    ayrmVar.getClass();
                    Optional optional = (Optional) axtnVarAL.o.b();
                    optional.getClass();
                    cjpo cjpoVar = (cjpo) axtnVarAL.p.b();
                    cjpoVar.getClass();
                    bydb bydbVar = (bydb) axtnVarAL.q.b();
                    bydbVar.getClass();
                    ((cokd) axtnVarAL.r.b()).getClass();
                    fcsu fcsuVar4 = axtnVarAL.s;
                    fcsu fcsuVar5 = axtnVarAL.t;
                    axtk axtkVar = (axtk) axtnVarAL.u.b();
                    axtkVar.getClass();
                    fcsu fcsuVar6 = axtnVarAL.v;
                    cmxr cmxrVar = (cmxr) axtnVarAL.w.b();
                    cmxrVar.getClass();
                    eosc eoscVar = (eosc) axtnVarAL.x.b();
                    eoscVar.getClass();
                    ckfo ckfoVar = (ckfo) axtnVarAL.y.b();
                    ckfoVar.getClass();
                    Map map = (Map) axtnVarAL.z.b();
                    map.getClass();
                    aujz aujzVar = (aujz) axtnVarAL.A.b();
                    aujzVar.getClass();
                    axth axthVar = (axth) axtnVarAL.B.b();
                    axthVar.getClass();
                    fcsu fcsuVar7 = axtnVarAL.C;
                    fcsu fcsuVar8 = axtnVarAL.D;
                    fcsu fcsuVar9 = axtnVarAL.E;
                    fcsu fcsuVar10 = axtnVarAL.F;
                    fcsu fcsuVar11 = axtnVarAL.G;
                    fcsu fcsuVar12 = axtnVarAL.H;
                    fcsu fcsuVar13 = axtnVarAL.I;
                    fcsu fcsuVar14 = axtnVarAL.J;
                    new axtl(axtnVarAL.K, fcsuVar, ayqjVar, cogwVar, fcsuVar2, cqbmVar, fcsuVar3, ajhdVar, axxyVar, ayqdVar, ayqxVar, axsjVar, bvegVar, aypvVar, ayrmVar, optional, cjpoVar, bydbVar, fcsuVar4, fcsuVar5, axtkVar, fcsuVar6, cmxrVar, eoscVar, 2, Duration.ZERO, null, cldbVar, null, cldbVar.getClass().getSimpleName(), ckfoVar, map, aujzVar, axthVar, fcsuVar7, fcsuVar8, fcsuVar9, fcsuVar12, fcsuVar13, fcsuVar10, fcsuVar11, fcsuVar14, axtnVarAL.L).c();
                    axxy.d = epochMilli;
                }
            } else {
                ekrw ekrwVarJ = axtl.a.j();
                ekrwVarJ.X(eksq.a, "BugleDataModel");
                ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "processPendingMessagesFromReceiver", 336, "PendingMessagesProcessor.java")).q("PendingMessagesProcessor: skipped - not default SMS app");
            }
        }
        ((cggg) this.ae.b()).b();
        return new axlx(ayddVar.f(), conversationIdTypeE, bindDataG, ayddVar.h(), ayddVar.i(), ayddVar.b(), ayddVar.a(), ayddVar.c());
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final aydf d(String str, int i) {
        String string;
        alqm alqmVarX;
        fcsu fcsuVar = this.v;
        final alqm alqmVarX2 = ((alrj) fcsuVar.b()).x(((alrj) fcsuVar.b()).u(ejwk.b(str), i));
        if (!alqmVarX2.E()) {
            a.r("Received an SMS with an invalid address, attempting to fetch matching contact.");
            Cursor cursorM = null;
            try {
                cursorM = ((cqiz) this.Q.b()).m(alqmVarX2);
            } catch (IllegalArgumentException e) {
                cqbd cqbdVarB = a.b();
                cqbdVarB.I("IllegalArgumentException when performing query");
                cqbdVarB.s(e);
            } catch (SecurityException e2) {
                cqbd cqbdVarB2 = a.b();
                cqbdVarB2.I("SecurityException when performing query");
                cqbdVarB2.s(e2);
            }
            if (cursorM != null) {
                try {
                    if (!cursorM.moveToNext() || (string = cursorM.getString(3)) == null) {
                        if (cursorM != null) {
                            cursorM.close();
                        }
                        alqmVarX = alqmVarX2;
                    } else {
                        fcsu fcsuVar2 = this.v;
                        alqmVarX = ((alrj) fcsuVar2.b()).x(((alrj) fcsuVar2.b()).c(string, new ejxr() { // from class: aycr
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejxr
                            public final Object get() {
                                return alqmVarX2.g();
                            }
                        }));
                        cursorM.close();
                    }
                    boolean zEquals = alqmVarX.equals(alqmVarX2);
                    if (alqmVarX.w() || zEquals) {
                        a.r("Failed to find a better address from matching contact.");
                    }
                    alqmVarX2 = alqmVarX;
                } catch (Throwable th) {
                    try {
                        cursorM.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        }
        if (alqmVarX2.w()) {
            a.r("Received an SMS without an address; using unknown sender.");
            alqmVarX2 = ((alrj) this.v.b()).f();
        }
        cczv cczvVar = alvx.a;
        ParticipantsTable.BindData bindDataA = ((Boolean) new alvc().get()).booleanValue() ? bbbd.g(i, alqmVarX2).a() : bbbd.i(i, ejwk.b(alqmVarX2.j())).a();
        alqm alqmVarT = ((alrj) this.v.b()).t(bindDataA);
        if (!alqmVarX2.equals(alqmVarT)) {
            a.p("Address changed after building participants entry.");
            alqmVarX2 = alqmVarT;
        }
        return new axly(alqmVarX2, bindDataA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bvdk e(alqm alqmVar, boolean z) {
        String strO = alqmVar.o();
        cmum cmumVar = (cmum) this.V.b();
        css cssVar = new css();
        Iterator it = cmumVar.b().iterator();
        while (it.hasNext()) {
            String strI = ((cmuh) it.next()).i();
            if (!TextUtils.isEmpty(strI)) {
                cssVar.add(strI);
            }
        }
        return ekhx.o(cssVar).contains(strO) ? bvdk.SPAM_FOLDER : ((baxe) this.I.b()).G(barn.a, strO, z, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju f(int i, ContentValues contentValues, long j, axza axzaVar) {
        return g(i, contentValues, bvdz.VERIFICATION_NA, j, axzaVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final eiju g(final int i, final ContentValues contentValues, final bvdz bvdzVar, final long j, final axza axzaVar) {
        eieu eieuVarK = eiiy.k("ReceiveSmsMessageHelper#insertMessageInTelephonyFuture");
        try {
            final dzub dzubVarD = this.x.d();
            final String asString = contentValues.getAsString("address");
            aydf aydfVarD = d(asString, i);
            final alqm alqmVarG = ((alrj) this.v.b()).g(((axly) aydfVarD).a, new aych(((axly) aydfVarD).b));
            final eiju eijuVarA = ((cldr) this.R.b()).a(contentValues.getAsString("body"), i);
            eooz eoozVar = new eooz() { // from class: aycs
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    return this.a.h(asString, i, alqmVarG, ((Boolean) obj).booleanValue());
                }
            };
            eosc eoscVar = this.s;
            final eiju eijuVarI = eijuVarA.i(eoozVar, eoscVar);
            eiju eijuVarH = eijx.k(eijuVarA, eijuVarI).b(new eooy() { // from class: ayct
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                @Override // defpackage.eooy
                public final ListenableFuture a() {
                    final boolean zBooleanValue = ((Boolean) eork.q(eijuVarA)).booleanValue();
                    final Optional optional = (Optional) eork.q(eijuVarI);
                    final aydh aydhVar = this.a;
                    final ContentValues contentValues2 = contentValues;
                    eieu eieuVarK2 = eiiy.k("ReceiveSmsMessageHelper.insertMessageInTelephony");
                    final bvdz bvdzVar2 = bvdzVar;
                    final long j2 = j;
                    final axza axzaVar2 = axzaVar;
                    final int i2 = i;
                    try {
                        aydh.a.m("insertMessageInTelephony");
                        eiju eijuVarG = eijx.g(new Callable() { // from class: aycz
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                long jA;
                                boolean z;
                                boolean z2;
                                cqca.b = true;
                                int i3 = i2;
                                aydh aydhVar2 = aydhVar;
                                ContentValues contentValues3 = contentValues2;
                                axly axlyVar = (axly) aydhVar2.d(contentValues3.getAsString("address"), i3);
                                alqm alqmVar = axlyVar.a;
                                ParticipantsTable.BindData bindData = axlyVar.b;
                                String strN = alqmVar.n();
                                Long asLong = contentValues3.getAsLong("date");
                                if (asLong == null) {
                                    aydh.a.r("Received an SMS without a received date/time.");
                                }
                                long jLongValue = asLong != null ? asLong.longValue() : 0L;
                                axza axzaVar3 = axzaVar2;
                                long j3 = j2;
                                bvdz bvdzVar3 = bvdzVar2;
                                boolean z3 = zBooleanValue;
                                ((cmqf) aydhVar2.q.b()).i(jLongValue);
                                if (z3) {
                                    long jF = ((cmot) aydhVar2.h.b()).f(cmmo.a, strN);
                                    if (jF == -1) {
                                        aydh.a.n("Resolved thread to an INVALID_THREAD_ID!");
                                        jF = -1;
                                    }
                                    contentValues3.put("thread_id", Long.valueOf(jF));
                                    return new axlv(i3, contentValues3, bindData, jF, barn.a, false, jLongValue, aydhVar2.a(contentValues3, true, true, null), true, true, bvdk.UNARCHIVED, true, bvdzVar3, j3, axzaVar3, true, null, null);
                                }
                                alqm alqmVarG2 = ((alrj) aydhVar2.v.b()).g(alqmVar, new aych(bindData));
                                boolean z4 = !alqmVarG2.w() && ((cpjp) aydhVar2.r.b()).d(alqmVarG2);
                                Optional optional2 = optional;
                                ejyb.a(optional2.isPresent());
                                bakc bakcVar = new bakc();
                                bakcVar.b(((aydb) optional2.get()).a().C());
                                bakcVar.c(((aydb) optional2.get()).b());
                                baqv baqvVarA = bakcVar.a();
                                bvdk bvdkVarE = aydhVar2.e(alqmVarG2, z4);
                                ConversationIdType conversationIdTypeC = ((aydb) optional2.get()).a().C();
                                cnqj cnqjVarA = ((avmr) aydhVar2.y.b()).a(conversationIdTypeC);
                                if (cnqjVarA.c()) {
                                    jA = cnqjVarA.a();
                                } else {
                                    aydh.a.r(a.I(conversationIdTypeC, "Unable to find threadId for conversation [", "]"));
                                    jA = -1;
                                }
                                bakd bakdVar = (bakd) baqvVarA;
                                ConversationIdType conversationIdType = bakdVar.a;
                                cqaz.l(conversationIdType);
                                fcsu fcsuVar = aydhVar2.g;
                                boolean zF = ((bwwe) fcsuVar.b()).f(conversationIdType);
                                boolean zG = ((bwwe) fcsuVar.b()).g(conversationIdType);
                                if (craf.i(aydhVar2.c)) {
                                    aydh.a.m("Not inserting received SMS message for secondary user.");
                                    return new axlv(i3, contentValues3, bindData, jA, conversationIdType, bakdVar.b, jLongValue, null, false, false, bvdkVarE, false, bvdzVar3, j3, axzaVar3, true, null, null);
                                }
                                long j4 = jA;
                                boolean z5 = zG || z4 || ((crtq) aydhVar2.i.b()).a(conversationIdType);
                                if (zF) {
                                    aydh.a.p("New SMS is in focus");
                                } else if (zG) {
                                    aydh.a.p("New SMS is notified because messageInObservable");
                                } else if (z4) {
                                    aydh.a.p("New SMS is notified because blocked");
                                }
                                akbs akbsVar = (akbs) aydhVar2.C.b();
                                ekgb ekgbVarR = ekgb.r(alqmVarG2);
                                boolean z6 = bakdVar.b;
                                boolean zG2 = akbsVar.g(conversationIdType, ekgbVarR, z6);
                                if (z5 || !zG2) {
                                    z = false;
                                    z2 = true;
                                } else {
                                    z = false;
                                    z2 = false;
                                }
                                return new axlv(i3, contentValues3, bindData, j4, conversationIdType, z6, jLongValue, aydhVar2.a(contentValues3, z, z2, null), z2, false, bvdkVarE, false, bvdzVar3, j3, axzaVar3, zG2, null, null);
                            }
                        }, aydhVar.s);
                        eieuVarK2.close();
                        return eijuVarG;
                    } finally {
                    }
                }
            }, eoscVar).h(new ejvr() { // from class: aycu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    aydc aydcVar = (aydc) obj;
                    this.a.x.f(dzubVarD, new dzfh("ReceiveSmsMessageHelper#InsertMessageInTelephonyByBlockingExecutor"), null, dzua.SUCCESS);
                    return aydcVar;
                }
            }, eoscVar);
            eieuVarK.b(eijuVarH);
            eieuVarK.close();
            return eijuVarH;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju h(final String str, final int i, final alqm alqmVar, boolean z) {
        if (z) {
            a.p("Skipping BCM conversation lookup for OTP message");
            return eijx.e(Optional.empty());
        }
        final aydf aydfVarD = d(str, i);
        Callable callable = new Callable() { // from class: ayda
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                alqm alqmVar2 = alqmVar;
                boolean z2 = false;
                if (!alqmVar2.w() && ((cpjp) this.a.r.b()).d(alqmVar2)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            }
        };
        eosc eoscVar = this.s;
        return eijx.g(callable, eoscVar).h(new ejvr() { // from class: ayci
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                final Boolean bool = (Boolean) obj;
                final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                final aydf aydfVar = aydfVarD;
                final int i2 = i;
                final String str2 = str;
                final aydh aydhVar = this.a;
                return Optional.of(new axlu(((avpc) aydhVar.t.b()).a(((axly) aydfVar).a, new fcsu() { // from class: aycl
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fcsu
                    public final Object b() {
                        atomicBoolean.set(true);
                        aydh aydhVar2 = aydhVar;
                        cnqt cnqtVar = (cnqt) aydhVar2.z.b();
                        alqm alqmVar2 = ((axly) aydfVar).a;
                        int i3 = i2;
                        baqz baqzVarD = cnqtVar.f(alqmVar2, i3).d();
                        boolean zBooleanValue = bool.booleanValue();
                        axly axlyVar = (axly) aydhVar2.d(str2, i3);
                        baqzVarD.f(aydhVar2.e(((alrj) aydhVar2.v.b()).g(axlyVar.a, new aych(axlyVar.b)), zBooleanValue));
                        return baqzVarD.y();
                    }
                }), atomicBoolean.get()));
            }
        }, eoscVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r3v16, types: [alqm, java.lang.Object] */
    public final void i(ayde aydeVar) {
        axlx axlxVar = (axlx) aydeVar;
        MessageIdType messageIdType = axlxVar.a;
        if (messageIdType.c()) {
            cqbd cqbdVarE = a.e();
            cqbdVarE.I("Null messageId. Bailing out of launchNonCriticalActionsForReceivedMessage");
            cqbdVarE.r();
            return;
        }
        if (((crlk) this.S.b()).b()) {
            ((ayeo) this.W.b()).a(axlxVar.b, messageIdType, ((Integer) crbf.c.e()).intValue()).w(0L);
        }
        ((bbhh) this.M.b()).a(messageIdType);
        axls axlsVar = (axls) axlxVar.g;
        boolean z = axlsVar.c;
        UUID uuidRandomUUID = UUID.randomUUID();
        bvea bveaVar = z ? bvea.SMS_EMAIL : bvea.SMS_TELEPHONY;
        bbdl bbdlVar = (bbdl) this.J.b();
        int i = axlxVar.f;
        Optional optionalB = bbdlVar.f(i).b();
        String strN = optionalB.isPresent() ? optionalB.get().n() : "UNKNOWN_MI";
        int i2 = ekgb.d;
        ekfw ekfwVar = new ekfw();
        String str = axlsVar.a;
        ekfwVar.h(new batw(bvds.FROM_SMS_ORIGINATING, str));
        ekfwVar.h(new batw(bvds.SELF, ejwk.b(strN)));
        String str2 = axlsVar.b;
        if (!ejuf.e(str2, str)) {
            ekfwVar.h(new batw(bvds.FROM_SMS_DISPLAY_ORIGINATING, str2));
        }
        ((baxl) this.ac.b()).c(uuidRandomUUID, messageIdType, axlxVar.e, ekfwVar.g(), bveaVar, i);
        if (axlxVar.d.d()) {
            eksp ekspVar = b;
            eksl ekslVar = (eksl) ((eksl) ekspVar.h()).h("com/google/android/apps/messaging/shared/datamodel/action/ReceiveSmsMessageHelper", "launchNonCriticalActionsForReceivedMessage", 1509, "ReceiveSmsMessageHelper.java");
            ConversationIdType conversationIdType = axlxVar.b;
            ekslVar.t("second chance lookup for thread id for conversation [%s]", conversationIdType);
            cnqj cnqjVarA = ((avmr) this.y.b()).a(conversationIdType);
            if (cnqjVarA.c()) {
                ((eksl) ((eksl) ekspVar.h()).h("com/google/android/apps/messaging/shared/datamodel/action/ReceiveSmsMessageHelper", "launchNonCriticalActionsForReceivedMessage", 1516, "ReceiveSmsMessageHelper.java")).D("Found thread id [%s] for conversation [%s]", cnqjVarA, conversationIdType);
            } else {
                ((eksl) ((eksl) ekspVar.j()).h("com/google/android/apps/messaging/shared/datamodel/action/ReceiveSmsMessageHelper", "launchNonCriticalActionsForReceivedMessage", 1519, "ReceiveSmsMessageHelper.java")).t("Still unable to find thread id for conversation [%s]", conversationIdType);
            }
        }
        ((bbcw) this.aa.b()).b(axlxVar.c, axlxVar.b);
    }
}
