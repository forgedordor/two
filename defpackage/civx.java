package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityIdImpl;
import com.google.android.apps.messaging.shared.datamodel.action.InsertRcsMessageInTelephonyAction;
import com.google.android.apps.messaging.shared.datamodel.data.PendingAttachmentData;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoData;
import com.google.android.ims.rcsservice.chatsession.message.ChatMessage;
import com.google.android.ims.rcsservice.chatsession.message.RichCardParser;
import com.google.android.ims.rcsservice.locationsharing.LocationInformation;
import com.google.android.ims.util.Content;
import com.google.android.rcs.client.messaging.data.ContentType;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class civx {
    private final bbhh A;
    private final Optional B;
    private final ayph C;
    private final fcsu D;
    private final bbgy E;
    private final cggg F;
    private final bveg G;
    private final civf H;
    private final fcsu I;
    private final cmpq J;
    private final asra K;
    private final fcsu L;
    private final fcsu M;
    private final fcsu N;
    private final fcsu O;
    private final ains P;
    private final fcsu Q;
    private final fcsu R;
    private final fcsu S;
    private final fcsu T;
    private final fcsu U;
    private final fcsu V;
    private final fcsu W;
    private final fcsu X;
    private final fcsu Y;
    private final Optional Z;
    private final fcsu aa;
    private final efnn ab;
    private final fcsu ac;
    private final fcsu ad;
    private final fcsu ae;
    private final fcsu af;
    private final fcsu ag;
    private final fcsu ah;
    private final fdjx ai;
    private final fcsu aj;
    private final aqoc ak;
    private final fcsu al;
    private final fcsu am;
    private final fcsu an;
    private final fcsu ao;
    private final fcsu ap;
    private final arph aq;
    private final fcsu ar;
    private final cbtt as;
    private final ayeo at;
    public final fcsu b;
    public final fcsu c;
    public final cteb d;
    public final bxlc e;
    public final bbfn f;
    public final cjnr g;
    public final ayfx h;
    public final dqsn i;
    public final bydb j;
    public final fcsu k;
    public final eygg l;
    public final fcsu m;
    public final fcsu n;
    public final fcsu o;
    public final fcsu p;
    public final apto q;
    private final fcsu t;
    private final fcsu u;
    private final fcsu v;
    private final fcsu w;
    private final crtq x;
    private final fcsu y;
    private final fcsu z;
    private static final eksp r = eksp.c("BugleNotifications");
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/rcs/incoming/IncomingRcsMessageProcessor");
    private static final List s = fcva.g(ChatMessage.Type.TEXT, ChatMessage.Type.RBM_SPECIFIC_MESSAGE, ChatMessage.Type.TEST, ChatMessage.Type.TEST_FAILURE, ChatMessage.Type.ENCRYPTED_MESSAGE, ChatMessage.Type.ENCRYPTION_FTD, ChatMessage.Type.PROTO_MESSAGE);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public civx(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, cteb ctebVar, fcsu fcsuVar6, crtq crtqVar, fcsu fcsuVar7, fcsu fcsuVar8, bbhh bbhhVar, Optional optional, ayph ayphVar, fcsu fcsuVar9, cbtt cbttVar, bbgy bbgyVar, cggg cgggVar, bxlc bxlcVar, bbfn bbfnVar, cjnr cjnrVar, ayfx ayfxVar, ayeo ayeoVar, bveg bvegVar, dqsn dqsnVar, civf civfVar, bydb bydbVar, fcsu fcsuVar10, cmpq cmpqVar, asrh asrhVar, asra asraVar, fcsu fcsuVar11, fcsu fcsuVar12, eygg eyggVar, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, ains ainsVar, fcsu fcsuVar16, fcsu fcsuVar17, fcsu fcsuVar18, fcsu fcsuVar19, fcsu fcsuVar20, fcsu fcsuVar21, fcsu fcsuVar22, fcsu fcsuVar23, fcsu fcsuVar24, fcsu fcsuVar25, fcsu fcsuVar26, fcsu fcsuVar27, fcsu fcsuVar28, Optional optional2, fcsu fcsuVar29, efnn efnnVar, fcsu fcsuVar30, fcsu fcsuVar31, fcsu fcsuVar32, fcsu fcsuVar33, fcsu fcsuVar34, fcsu fcsuVar35, apto aptoVar, fcsu fcsuVar36, fdjx fdjxVar, fdjx fdjxVar2, fcsu fcsuVar37, aqoc aqocVar, fcsu fcsuVar38, fcsu fcsuVar39, fcsu fcsuVar40, fcsu fcsuVar41, fcsu fcsuVar42, arph arphVar, fcsu fcsuVar43) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        ctebVar.getClass();
        fcsuVar6.getClass();
        crtqVar.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        bbhhVar.getClass();
        optional.getClass();
        fcsuVar9.getClass();
        bbgyVar.getClass();
        cgggVar.getClass();
        bxlcVar.getClass();
        bbfnVar.getClass();
        cjnrVar.getClass();
        ayfxVar.getClass();
        ayeoVar.getClass();
        bvegVar.getClass();
        dqsnVar.getClass();
        bydbVar.getClass();
        fcsuVar10.getClass();
        cmpqVar.getClass();
        asrhVar.getClass();
        asraVar.getClass();
        fcsuVar11.getClass();
        fcsuVar12.getClass();
        eyggVar.getClass();
        fcsuVar13.getClass();
        fcsuVar14.getClass();
        fcsuVar15.getClass();
        ainsVar.getClass();
        fcsuVar16.getClass();
        fcsuVar17.getClass();
        fcsuVar18.getClass();
        fcsuVar19.getClass();
        fcsuVar20.getClass();
        fcsuVar21.getClass();
        fcsuVar22.getClass();
        fcsuVar23.getClass();
        fcsuVar24.getClass();
        fcsuVar25.getClass();
        fcsuVar26.getClass();
        fcsuVar27.getClass();
        fcsuVar28.getClass();
        fcsuVar29.getClass();
        fcsuVar30.getClass();
        fcsuVar31.getClass();
        fcsuVar32.getClass();
        fcsuVar33.getClass();
        fcsuVar34.getClass();
        fcsuVar35.getClass();
        fcsuVar36.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        fcsuVar37.getClass();
        aqocVar.getClass();
        fcsuVar38.getClass();
        fcsuVar39.getClass();
        fcsuVar40.getClass();
        fcsuVar41.getClass();
        fcsuVar42.getClass();
        arphVar.getClass();
        fcsuVar43.getClass();
        this.t = fcsuVar;
        this.b = fcsuVar2;
        this.u = fcsuVar3;
        this.c = fcsuVar4;
        this.v = fcsuVar5;
        this.d = ctebVar;
        this.w = fcsuVar6;
        this.x = crtqVar;
        this.y = fcsuVar7;
        this.z = fcsuVar8;
        this.A = bbhhVar;
        this.B = optional;
        this.C = ayphVar;
        this.D = fcsuVar9;
        this.as = cbttVar;
        this.E = bbgyVar;
        this.F = cgggVar;
        this.e = bxlcVar;
        this.f = bbfnVar;
        this.g = cjnrVar;
        this.h = ayfxVar;
        this.at = ayeoVar;
        this.G = bvegVar;
        this.i = dqsnVar;
        this.H = civfVar;
        this.j = bydbVar;
        this.I = fcsuVar10;
        this.J = cmpqVar;
        this.K = asraVar;
        this.k = fcsuVar11;
        this.L = fcsuVar12;
        this.l = eyggVar;
        this.M = fcsuVar13;
        this.N = fcsuVar14;
        this.O = fcsuVar15;
        this.P = ainsVar;
        this.m = fcsuVar16;
        this.Q = fcsuVar17;
        this.R = fcsuVar18;
        this.S = fcsuVar19;
        this.n = fcsuVar20;
        this.T = fcsuVar21;
        this.U = fcsuVar22;
        this.V = fcsuVar23;
        this.W = fcsuVar24;
        this.X = fcsuVar25;
        this.Y = fcsuVar26;
        this.o = fcsuVar27;
        this.p = fcsuVar28;
        this.Z = optional2;
        this.aa = fcsuVar29;
        this.ab = efnnVar;
        this.ac = fcsuVar30;
        this.ad = fcsuVar31;
        this.ae = fcsuVar32;
        this.af = fcsuVar33;
        this.ag = fcsuVar34;
        this.ah = fcsuVar35;
        this.q = aptoVar;
        this.ai = fdjxVar;
        this.aj = fcsuVar37;
        this.ak = aqocVar;
        this.al = fcsuVar38;
        this.am = fcsuVar39;
        this.an = fcsuVar40;
        this.ao = fcsuVar41;
        this.ap = fcsuVar42;
        this.aq = arphVar;
        this.ar = fcsuVar43;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final axcy i(chxo chxoVar) {
        return ((chtu) this.ae.b()).b(chxoVar.h());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    private final MessageCoreData j(chxo chxoVar, ParticipantsTable.BindData bindData, axcy axcyVar, ConversationIdType conversationIdType, cive civeVar, String str, boolean z, boolean z2, LocationInformation locationInformation, eyga eygaVar) throws IOException {
        MessageCoreData messageCoreData;
        byte[] bArr;
        ((bbca) this.b.b()).i(bindData);
        boolean z3 = civn.a(str, locationInformation, civeVar) || chxoVar.a() == 116;
        long jE = (((Boolean) ccze.j.e()).booleanValue() && civeVar.e() && chxoVar.e() > 0) ? chxoVar.e() : chxoVar.d();
        int iA = chxoVar.a() != 0 ? chxoVar.a() : 100;
        bveg bvegVar = this.G;
        basd basdVarM = chxoVar.m();
        String strR = bindData.R();
        SelfIdentityId selfIdentityIdF = axcyVar.f();
        chxoVar.C();
        Uri uri = null;
        MessageCoreData messageCoreDataS = bvegVar.s(basdVarM, strR, selfIdentityIdF, conversationIdType, iA, 1, true == civeVar.d() ? null : str, z, z2, chxoVar.e(), jE);
        messageCoreDataS.bx(z3);
        if (locationInformation == null) {
            messageCoreData = messageCoreDataS;
        } else {
            bbgy bbgyVar = this.E;
            Content content = locationInformation.g;
            if (content != null && (bArr = content.a) != null) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    Uri uriG = bxlf.g(byteArrayInputStream, bbgyVar.c);
                    try {
                        byteArrayInputStream.close();
                    } catch (IOException e) {
                        bbgy.a.s("Could not save location preview, http url will be used instead.", e);
                    }
                    uri = uriG;
                } finally {
                }
            }
            if (uri == null) {
                uri = Uri.EMPTY;
            }
            Uri uri2 = uri;
            StringBuilder sb = new StringBuilder();
            String strLineSeparator = System.lineSeparator();
            cssr.d(sb, !TextUtils.isEmpty(locationInformation.a) ? locationInformation.a : bbgyVar.c.getString(R.string.shared_location), strLineSeparator);
            List listI = ejxk.d(System.lineSeparator()).i(locationInformation.a);
            int i = 0;
            while (true) {
                if (i >= listI.size()) {
                    cssr.d(sb, String.format(Locale.US, "https://www.google.com/maps/place/%1$.5f,%2$.5f/", Double.valueOf(locationInformation.d), Double.valueOf(locationInformation.c)), strLineSeparator);
                    break;
                }
                if (csss.b((String) listI.get(i))) {
                    break;
                }
                i++;
            }
            String string = sb.toString();
            baii baiiVar = bbgyVar.d;
            fcsu fcsuVar = baiiVar.a;
            elha elhaVar = elha.LOCATION_CUSTOM;
            cqxl cqxlVar = (cqxl) fcsuVar.b();
            cqxlVar.getClass();
            Context context = (Context) baiiVar.b.b();
            context.getClass();
            cqmp cqmpVar = (cqmp) baiiVar.c.b();
            cqmpVar.getClass();
            cmum cmumVar = (cmum) baiiVar.d.b();
            cmumVar.getClass();
            cqmz cqmzVar = (cqmz) baiiVar.e.b();
            cqmzVar.getClass();
            bahv bahvVar = (bahv) baiiVar.f.b();
            bahvVar.getClass();
            bxfu bxfuVar = (bxfu) baiiVar.g.b();
            bxfuVar.getClass();
            cmtv cmtvVar = (cmtv) baiiVar.i.b();
            cmtvVar.getClass();
            baii baiiVar2 = (baii) baiiVar.v.b();
            baiiVar2.getClass();
            cqsu cqsuVar = (cqsu) baiiVar.j.b();
            cqsuVar.getClass();
            cogw cogwVar = (cogw) baiiVar.k.b();
            cogwVar.getClass();
            crqx crqxVar = (crqx) baiiVar.l.b();
            crqxVar.getClass();
            cqok cqokVar = (cqok) baiiVar.m.b();
            cqokVar.getClass();
            Optional optional = (Optional) ((eyig) baiiVar.n).a;
            cqxp cqxpVar = (cqxp) baiiVar.o.b();
            cqxpVar.getClass();
            eosc eoscVar = (eosc) baiiVar.p.b();
            eoscVar.getClass();
            apsl apslVar = (apsl) baiiVar.q.b();
            apslVar.getClass();
            elhaVar.getClass();
            aqbx aqbxVar = (aqbx) baiiVar.s.b();
            fcsu fcsuVar2 = baiiVar.r;
            fcsu fcsuVar3 = baiiVar.h;
            aqbxVar.getClass();
            messageCoreData = messageCoreDataS;
            messageCoreData.aM(new PendingAttachmentData(cqxlVar, context, cqmpVar, cmumVar, cqmzVar, bahvVar, bxfuVar, fcsuVar3, cmtvVar, baiiVar2, cqsuVar, cogwVar, crqxVar, cqokVar, optional, cqxpVar, eoscVar, apslVar, fcsuVar2, string, uri2, elhaVar, locationInformation, aqbxVar));
        }
        messageCoreData.bs(eygaVar);
        if (((arns) this.ar.b()).a() && basd.l(chxoVar.l())) {
            messageCoreData.bG(chxoVar.l());
        }
        fcsu fcsuVar4 = this.M;
        messageCoreData.bP(((alrj) fcsuVar4.b()).b(chxoVar.g()));
        messageCoreData.bM(((alrj) fcsuVar4.b()).b(chxoVar.h()));
        this.as.b(messageCoreData, chxoVar.f());
        messageCoreData.bH((chxoVar.u() || chxoVar.y()) ? bvdx.NOT_SENT : bvdx.NOT_REQUESTED);
        if (!chxoVar.u()) {
            this.P.c("Bugle.Rcs.Chat.Message.DeliveryReportNotRequested.Counts");
        }
        messageCoreData.bI(chxoVar.v() ? bvdx.NOT_SENT : bvdx.NOT_REQUESTED);
        return messageCoreData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean k(ConversationIdType conversationIdType, aubq aubqVar) {
        return ((baqm) this.ac.b()).g(conversationIdType, aubqVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bvdk a(ConversationIdType conversationIdType, String str, boolean z) {
        bvdk bvdkVarG = ((baxe) this.u.b()).G(conversationIdType, str, false, z);
        bvdkVarG.getClass();
        return bvdkVarG;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju b(chxo chxoVar) {
        chxoVar.getClass();
        return auvw.c(this.ai, fcyi.a, fdjz.a, new civq(this, chxoVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v9, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(chxo chxoVar, fcxy fcxyVar) throws Throwable {
        civo civoVar;
        ajsm ajsmVar;
        awjl awjlVar;
        atzy atzyVar;
        if (fcxyVar instanceof civo) {
            civoVar = (civo) fcxyVar;
            int i = civoVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                civoVar.d = i - Integer.MIN_VALUE;
            } else {
                civoVar = new civo(this, fcxyVar);
            }
        }
        Object obj = civoVar.b;
        Object obj2 = fcyl.a;
        int i2 = civoVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            awpx awpxVarJ = chxoVar.j();
            if (awpxVarJ != null) {
                atzy atzyVar2 = (atzy) this.af.b();
                awjl awjlVarA = ((awnf) this.ag.b()).a(awpxVarJ);
                civoVar.d = 1;
                Object objA = atzyVar2.a(awjlVarA, civoVar);
                if (objA != obj2) {
                    return objA;
                }
            } else if (civn.b(chxoVar.p())) {
                atzy atzyVar3 = (atzy) this.af.b();
                awjl awjlVarI = chxoVar.i();
                civoVar.d = 2;
                Object objA2 = atzyVar3.a(awjlVarI, civoVar);
                if (objA2 != obj2) {
                    return objA2;
                }
            } else {
                ajsm ajsmVar2 = this.as.c(chxoVar.f()) ? ajsm.b : ajsm.a;
                atzy atzyVar4 = (atzy) this.af.b();
                awjl awjlVarI2 = chxoVar.i();
                civoVar.e = ajsmVar2;
                civoVar.a = atzyVar4;
                civoVar.f = awjlVarI2;
                civoVar.d = 3;
                Object objD = d(chxoVar, civoVar);
                if (objD != obj2) {
                    ajsmVar = ajsmVar2;
                    obj = objD;
                    awjlVar = awjlVarI2;
                    atzyVar = atzyVar4;
                }
            }
        }
        if (i2 == 1) {
            fctl.b(obj);
            return obj;
        }
        if (i2 == 2) {
            fctl.b(obj);
            return obj;
        }
        if (i2 != 3) {
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return obj;
        }
        awjlVar = civoVar.f;
        Object obj3 = civoVar.a;
        ajsmVar = civoVar.e;
        fctl.b(obj);
        atzyVar = obj3;
        obj.getClass();
        civoVar.e = null;
        civoVar.a = null;
        civoVar.f = null;
        civoVar.d = 4;
        Object objB = atzyVar.b(awjlVar, (axcm) obj, ajsmVar, civoVar);
        return objB == obj2 ? obj2 : objB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(chxo chxoVar, fcxy fcxyVar) throws Throwable {
        civp civpVar;
        if (fcxyVar instanceof civp) {
            civpVar = (civp) fcxyVar;
            int i = civpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                civpVar.c = i - Integer.MIN_VALUE;
            } else {
                civpVar = new civp(this, fcxyVar);
            }
        }
        Object objE = civpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = civpVar.c;
        if (i2 == 0) {
            fctl.b(objE);
            if (this.aq.a()) {
                axcm axcmVarK = chxoVar.k();
                if (axcmVarK != null) {
                    return axcmVarK;
                }
                throw new IllegalStateException("Required value was null.");
            }
            awxo awxoVar = (awxo) this.ah.b();
            aubq aubqVarH = chxoVar.h();
            civpVar.c = 1;
            objE = awxoVar.e(aubqVarH, civpVar);
            if (objE == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objE);
        }
        return ((awxn) objE).b();
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Type inference failed for r10v12. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r11v13. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r11v15. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r13v6. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r14v5. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r15v14. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r15v17. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r8v10. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x05fe  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0663  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0bcd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02db  */
    /* JADX WARN: Type inference failed for: r10v66, types: [fcxy, fcyh] */
    /* JADX WARN: Type inference failed for: r36v0, types: [civx] */
    /* JADX WARN: Type inference failed for: r4v143, types: [cdzb, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(chxo chxoVar, fcxy fcxyVar) throws Throwable {
        civr civrVar;
        String strQ;
        String str;
        alqm alqmVar;
        boolean z;
        boolean zE;
        Object objB;
        Object objA;
        cive civeVar;
        chxo chxoVar2;
        ChatMessage.Type type;
        Object obj;
        Object obj2;
        Object obj3;
        axcy axcyVarI;
        axcy axcyVar;
        axcy axcyVar2;
        LocationInformation locationInformation;
        boolean z2;
        boolean z3;
        boolean z4;
        ConversationIdType conversationIdType;
        cive civeVar2;
        boolean z5;
        final String str2;
        eyga eygaVarO;
        Iterable iterable;
        MessageCoreData messageCoreDataY;
        final ConversationIdType conversationIdType2;
        bvea bveaVar;
        int i;
        axcy axcyVar3;
        aubq aubqVarB;
        aubq aubqVar;
        Object next;
        if (fcxyVar instanceof civr) {
            civrVar = (civr) fcxyVar;
            int i2 = civrVar.g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                civrVar.g = i2 - Integer.MIN_VALUE;
            } else {
                civrVar = new civr(this, fcxyVar);
            }
        }
        civr civrVar2 = civrVar;
        Object obj4 = civrVar2.e;
        fcyl fcylVar = fcyl.a;
        int i3 = civrVar2.g;
        if (i3 == 0) {
            fctl.b(obj4);
            if (dfqb.b(chxoVar.p())) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            strQ = chxoVar.q();
            LocationInformation locationInformationN = chxoVar.n();
            ChatMessage.Type typeFromContentType = ChatMessage.Type.fromContentType(chxoVar.p());
            alqm alqmVarB = ((alrj) this.M.b()).b(chxoVar.g());
            if (((cpjp) this.L.b()).d(alqmVarB)) {
                aubq aubqVarG = chxoVar.g();
                civrVar2.g = 1;
                if (f(chxoVar, aubqVarG, civrVar2) != fcylVar) {
                    return null;
                }
            } else {
                civf civfVar = this.H;
                cmpg cmpgVar = (cmpg) civfVar.c.b();
                cmpgVar.getClass();
                ((aslv) civfVar.d.b()).getClass();
                alrj alrjVar = (alrj) civfVar.e.b();
                alrjVar.getClass();
                str = null;
                aqoc aqocVar = (aqoc) civfVar.f.b();
                aqocVar.getClass();
                ((aspz) civfVar.g.b()).getClass();
                ((arvk) civfVar.h.b()).getClass();
                ((apsu) civfVar.i.b()).getClass();
                chxoVar.getClass();
                alqmVar = alqmVarB;
                cive civeVar3 = new cive(civfVar.a, civfVar.b, cmpgVar, alrjVar, aqocVar, chxoVar);
                civeVar3.g = true;
                if (civeVar3.f()) {
                    civeVar3.j = new RichCardParser(strQ, false).parse();
                    if (civeVar3.j != null) {
                        fcsu fcsuVar = civeVar3.b;
                        bbca bbcaVar = (bbca) fcsuVar.b();
                        chxo chxoVar3 = civeVar3.d;
                        civeVar3.h = bbcaVar.c(chxoVar3.g().d);
                        if (chxoVar3.x()) {
                            z = true;
                            civeVar3.i = z;
                            if (z) {
                            }
                            zE = civeVar3.e();
                            if (zE) {
                            }
                            objB.getClass();
                            civrVar2.a = chxoVar;
                            civrVar2.h = strQ;
                            civrVar2.b = locationInformationN;
                            civrVar2.i = typeFromContentType;
                            civrVar2.k = (alqk) alqmVar;
                            civrVar2.j = civeVar3;
                            civrVar2.c = objB;
                            civrVar2.d = zE;
                            civrVar2.g = 2;
                            if (this.ak.a()) {
                            }
                            if (objA != fcylVar) {
                            }
                        } else {
                            basd basdVarM = chxoVar3.m();
                            if (civeVar3.h != null) {
                                cqbd cqbdVarB = cive.a.b();
                                cqbdVarB.I("Server sent RCS message from bot but isBot flag is missing for rcsMessage: %s, senderId: %s.");
                                cqbdVarB.h(basdVarM);
                                String strH = ((alqm) civeVar3.e.get()).h();
                                if (cqbdVarB.d) {
                                    StringBuilder sb = cqbdVarB.b;
                                    sb.append(" senderId{");
                                    sb.append(cqcv.e(strH));
                                    sb.append('}');
                                }
                                cqbdVarB.r();
                                z = true;
                                civeVar3.i = z;
                                if (z) {
                                    Optional optionalD = aslv.d(chxoVar3.g().d);
                                    if (optionalD.isPresent()) {
                                        civeVar3.k = (BusinessInfoData) optionalD.get();
                                    } else {
                                        civeVar3.k = civeVar3.c.a(chxoVar3.g().d);
                                    }
                                    if (civeVar3.f.a() && civeVar3.h == null) {
                                        ParticipantsTable.BindData bindDataA = civeVar3.a();
                                        ((bbca) fcsuVar.b()).i(bindDataA);
                                        civeVar3.h = bindDataA;
                                    }
                                } else if (civeVar3.f()) {
                                    cqbd cqbdVarE = cive.a.e();
                                    cqbdVarE.I("Message id {%s} with RBM content type is not marked as from a bot, and there is not existing bot participant.");
                                    cqbdVarE.h(chxoVar3.m());
                                    cqbdVarE.r();
                                }
                                zE = civeVar3.e();
                                objB = zE ? civeVar3.b() : ((anuh) this.Q.b()).a(alqmVar);
                                objB.getClass();
                                civrVar2.a = chxoVar;
                                civrVar2.h = strQ;
                                civrVar2.b = locationInformationN;
                                civrVar2.i = typeFromContentType;
                                civrVar2.k = (alqk) alqmVar;
                                civrVar2.j = civeVar3;
                                civrVar2.c = objB;
                                civrVar2.d = zE;
                                civrVar2.g = 2;
                                if (this.ak.a()) {
                                    objA = c(chxoVar, civrVar2);
                                } else {
                                    cicq cicqVarW = cicr.w();
                                    cicqVarW.j(true);
                                    cicqVarW.p(zE);
                                    cicqVarW.q(chxoVar.w());
                                    cicqVarW.w(emaf.INCOMING_MESSAGE);
                                    cicqVarW.r(fcva.b(objB));
                                    cicqVarW.k(chxoVar.o());
                                    if (civn.b(chxoVar.p())) {
                                        cicqVarW.j(false);
                                    }
                                    chxoVar.A();
                                    if (chxoVar.w()) {
                                        String strS = chxoVar.s();
                                        String strR = chxoVar.r();
                                        if (strS != null) {
                                            cicqVarW.u(strS);
                                        }
                                        if (!TextUtils.isEmpty(strR)) {
                                            cicqVarW.s(strR);
                                        }
                                        cicqVarW.j(false);
                                    } else if (this.as.c(chxoVar.f())) {
                                        cicqVarW.B(true);
                                        cicqVarW.i(ajsm.b);
                                    }
                                    cpeb cpebVarC = ((cicm) this.aj.b()).c(cicqVarW.D());
                                    objA = cpebVarC != null ? cpebVarC.a() : barn.a;
                                }
                                if (objA != fcylVar) {
                                    civeVar = civeVar3;
                                    chxoVar2 = chxoVar;
                                    type = typeFromContentType;
                                    obj = locationInformationN;
                                    boolean z6 = zE;
                                    String str3 = strQ;
                                    ConversationIdType conversationIdType3 = (ConversationIdType) objA;
                                    if (!civn.b(chxoVar2.p())) {
                                    }
                                }
                            } else {
                                z = false;
                                civeVar3.i = z;
                                if (z) {
                                }
                                zE = civeVar3.e();
                                if (zE) {
                                }
                                objB.getClass();
                                civrVar2.a = chxoVar;
                                civrVar2.h = strQ;
                                civrVar2.b = locationInformationN;
                                civrVar2.i = typeFromContentType;
                                civrVar2.k = (alqk) alqmVar;
                                civrVar2.j = civeVar3;
                                civrVar2.c = objB;
                                civrVar2.d = zE;
                                civrVar2.g = 2;
                                if (this.ak.a()) {
                                }
                                if (objA != fcylVar) {
                                }
                            }
                        }
                    } else {
                        cqbd cqbdVarE2 = cive.a.e();
                        cqbdVarE2.I("Discarding incoming bot message not containing a Rich Card or Rich Card carousel for message id: {%s}");
                        cqbdVarE2.h(civeVar3.d.m());
                        cqbdVarE2.r();
                    }
                    return null;
                }
            }
        } else {
            if (i3 == 1) {
                fctl.b(obj4);
                return null;
            }
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                MessageCoreData messageCoreData = (MessageCoreData) civrVar2.a;
                fctl.b(obj4);
                return messageCoreData;
            }
            zE = civrVar2.d;
            objB = civrVar2.c;
            cive civeVar4 = civrVar2.j;
            alqk alqkVar = civrVar2.k;
            type = civrVar2.i;
            obj = civrVar2.b;
            strQ = civrVar2.h;
            chxo chxoVar4 = (chxo) civrVar2.a;
            fctl.b(obj4);
            str = null;
            alqmVar = alqkVar;
            civeVar = civeVar4;
            objA = obj4;
            chxoVar2 = chxoVar4;
            boolean z62 = zE;
            String str32 = strQ;
            ConversationIdType conversationIdType32 = (ConversationIdType) objA;
            if (!civn.b(chxoVar2.p())) {
                if (str32 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                alqmVar.getClass();
                evqs evqsVarA = evqs.A(str32);
                efmx efmxVar = new efmx();
                efmxVar.b(evqsVarA);
                efmxVar.c(ContentType.e(chxoVar2.p()));
                efnd efndVarA = efmxVar.a();
                efoi efoiVar = new efoi(conversationIdType32.b() ? str : conversationIdType32.a(), chxoVar2.e(), alqmVar);
                efnn efnnVar = this.ab;
                efmy efmyVar = (efmy) efndVarA;
                ContentType contentType = efmyVar.b;
                Iterator it = efnnVar.b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = str;
                        break;
                    }
                    next = it.next();
                    if (fdbq.f(((efol) next).b, contentType)) {
                        break;
                    }
                }
                efol efolVar = (efol) next;
                if (efolVar == null) {
                    ((ekrd) efnn.a.j().h("com/google/android/rcs/client/messaging/serializers/ProtoMessageSerializer", "findProtoConfigByContentType", 58, "ProtoMessageSerializer.kt")).t("Unknown content type: %s, please register it.", contentType);
                }
                if (efolVar != null) {
                    Object objH = ((evuo) efolVar.c.invoke()).h(Base64.decode(efmyVar.a.I(), efnnVar.a()));
                    objH.getClass();
                    efoj efojVar = (efoj) efolVar.d.invoke();
                    Object objCast = efolVar.a.cast(objH);
                    objCast.getClass();
                    efojVar.a((evuh) objCast, efoiVar);
                }
                return str;
            }
            if (chxoVar2.w() && conversationIdType32.b()) {
                throw new atyb();
            }
            if (conversationIdType32.b()) {
                throw new IllegalStateException("Cannot find or create conversationId for RCS Chat.");
            }
            if (chxoVar2.w()) {
                SelfIdentityId selfIdentityIdI = ((bakt) this.p.b()).i(conversationIdType32);
                axcyVarI = i(chxoVar2);
                if (selfIdentityIdI == null) {
                    obj2 = objB;
                } else {
                    axcy axcyVarE = ((bbdl) this.V.b()).e(selfIdentityIdI);
                    if (axcyVarE == null) {
                        ekrw ekrwVarJ = a.j();
                        ekrwVarJ.X(eksq.a, "BugleDataModel");
                        obj2 = objB;
                        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/rcs/incoming/IncomingRcsMessageProcessor", "getCurrentGroupSubscription", 676, "IncomingRcsMessageProcessor.kt")).t("Missing subscription for conversation selfId: %s.", ((SelfIdentityIdImpl) selfIdentityIdI).a);
                    } else {
                        obj2 = objB;
                        if (((aqta) this.t.b()).a()) {
                            obj3 = obj;
                            aubq aubqVarA = ((chtk) this.ad.b()).a(axcyVarE.e());
                            if (aubqVarA == null) {
                                ekrw ekrwVarH = a.h();
                                aubqVar = aubqVarA;
                                ekrwVarH.X(eksq.a, "BugleDataModel");
                                ekrd ekrdVar = (ekrd) ekrwVarH;
                                ekrdVar.X(cqnc.s, conversationIdType32);
                                axcyVar3 = axcyVarE;
                                ekrdVar.X(cqnc.w, Integer.valueOf(axcyVarE.e()));
                                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/rcs/incoming/IncomingRcsMessageProcessor", "getGroupSubscriptionInternal", 698, "IncomingRcsMessageProcessor.kt")).q("Selected subscription in a group conversation is no longer RCS enabled. Using receiver subscription instead.");
                            } else {
                                aubqVar = aubqVarA;
                                axcyVar3 = axcyVarE;
                            }
                            if (aubqVar == null) {
                                axcyVarI = i(chxoVar2);
                            } else {
                                aubqVarB = aubqVar;
                            }
                        } else {
                            obj3 = obj;
                            axcyVar3 = axcyVarE;
                            aubqVarB = ((chtk) this.ad.b()).b(axcyVar3.e());
                        }
                        if (k(conversationIdType32, aubqVarB)) {
                            axcyVar = axcyVar3;
                            if (chxoVar2.w()) {
                                axcyVar2 = axcyVar;
                            } else {
                                ?? r10 = str;
                                axcyVar2 = axcyVar;
                                auvw.m(this.ai, r10, new civs(this, conversationIdType32, chxoVar2, r10), 3);
                            }
                            if (z62) {
                                civeVar.c();
                            }
                            civeVar.getClass();
                            locationInformation = (LocationInformation) obj3;
                            if (!civn.a(str32, locationInformation, civeVar)) {
                                ((baqi) this.c.b()).l(conversationIdType32, a(conversationIdType32, ((ParticipantsTable.BindData) obj2).T(), chxoVar2.w()), chxoVar2.c());
                            } else if (obj3 == null && !s.contains(type)) {
                                throw new IllegalStateException("Unsupported content type in IncomingRcsMessageProcessor, contentType = ".concat(String.valueOf(chxoVar2.p())));
                            }
                            fcsu fcsuVar2 = this.v;
                            boolean zF = z62 & ((bwwe) fcsuVar2.b()).f(conversationIdType32);
                            boolean zG = ((bwwe) fcsuVar2.b()).g(conversationIdType32);
                            boolean z7 = !zF || zG || this.x.a(conversationIdType32);
                            if (chxoVar2.x()) {
                                z2 = zG;
                            } else {
                                z2 = zG;
                                if (((ewto) this.al.b()).b.contains(chxoVar2.g().d)) {
                                    ekrw ekrwVarH2 = a.h();
                                    ekrwVarH2.X(eksq.a, "BugleDataModel");
                                    ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                                    z3 = zF;
                                    ekrdVar2.X(cqnc.q, chxoVar2.g().d);
                                    ekrdVar2.X(cqnc.f, chxoVar2.m());
                                    ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/rcs/incoming/IncomingRcsMessageProcessor", "shouldDeliverSilently", 505, "IncomingRcsMessageProcessor.kt")).q("Skipped notification for Silent RBM bot message.");
                                    z4 = true;
                                }
                                boolean z8 = z4 | z7;
                                if (z2) {
                                    ekrw ekrwVarH3 = a.h();
                                    ekrwVarH3.X(eksq.a, "BugleDataModel");
                                    ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/rcs/incoming/IncomingRcsMessageProcessor", "processInternal", 372, "IncomingRcsMessageProcessor.kt")).q("messageInObservableConversation is true");
                                } else if (z3) {
                                    ekrw ekrwVarH4 = a.h();
                                    ekrwVarH4.X(eksq.a, "BugleDataModel");
                                    ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/shared/rcs/incoming/IncomingRcsMessageProcessor", "processInternal", 374, "IncomingRcsMessageProcessor.kt")).q("New RCS is read because messageInFocused");
                                }
                                if ((((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue() || ((Boolean) ((cczi) crbf.aE.get()).e()).booleanValue()) && alqmVar.z() && ((Boolean) ((cczi) crbf.aB.get()).e()).booleanValue()) {
                                    Optional optional = this.Z;
                                    optional.isPresent();
                                    if (str32 != null) {
                                        awgm awgmVar = ((cdzd) optional.get()).c;
                                        UUID uuidRandomUUID = UUID.randomUUID();
                                        uuidRandomUUID.getClass();
                                        dzuc dzucVar = awgmVar.c;
                                        conversationIdType = conversationIdType32;
                                        dzfh dzfhVar = awgm.a;
                                        civeVar2 = civeVar;
                                        dzub dzubVarE = dzucVar.e(dzfhVar);
                                        Map map = awgmVar.d;
                                        map.put(uuidRandomUUID, dzubVarE);
                                        boolean zD = cdzd.b.d(str32);
                                        dzucVar.f((dzub) map.remove(uuidRandomUUID), dzfhVar, null, dzua.SUCCESS);
                                        z5 = zD;
                                        Iterable arrayList = new ArrayList();
                                        if (z5) {
                                            str2 = str32;
                                        } else {
                                            cdze cdzeVarA = this.Z.get().a(str32);
                                            String str4 = cdzeVarA.a;
                                            arrayList = cdzeVarA.b;
                                            str2 = str4;
                                        }
                                        eygaVarO = chxoVar2.o();
                                        if (eygaVarO == null) {
                                            eyfy eyfyVar = (eyfy) eyga.a.createBuilder();
                                            eyfyVar.getClass();
                                            eygaVarO = eygb.b(eyfyVar);
                                        }
                                        if (basd.l(chxoVar2.m())) {
                                            iterable = arrayList;
                                            messageCoreDataY = null;
                                        } else {
                                            iterable = arrayList;
                                            messageCoreDataY = ((baxe) this.u.b()).y(chxoVar2.m());
                                        }
                                        if (messageCoreDataY != null) {
                                            axcy axcyVar4 = axcyVar2;
                                            final cive civeVar5 = civeVar2;
                                            eyga eygaVar = eygaVarO;
                                            final ConversationIdType conversationIdType4 = conversationIdType;
                                            obj2.getClass();
                                            final ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) obj2;
                                            boolean z9 = z5;
                                            Iterable<diip> iterable2 = iterable;
                                            final MessageCoreData messageCoreDataJ = j(chxoVar2, bindData, axcyVar4, conversationIdType4, civeVar5, str2, z8, z3, locationInformation, eygaVar);
                                            eygg eyggVar = this.l;
                                            Iterator it2 = ((Set) eyggVar.b()).iterator();
                                            while (it2.hasNext()) {
                                                ((bayb) it2.next()).e(messageCoreDataJ);
                                            }
                                            final chxo chxoVar5 = chxoVar2;
                                            this.i.b(new ejxr() { // from class: civm
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                                                @Override // defpackage.ejxr
                                                public final Object get() {
                                                    MessageCoreData messageCoreData2;
                                                    final civx civxVar = this.a;
                                                    final MessageCoreData messageCoreData3 = messageCoreDataJ;
                                                    final cive civeVar6 = civeVar5;
                                                    final String str5 = str2;
                                                    Runnable runnable = new Runnable() { // from class: civi
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            MessageCoreData messageCoreData4;
                                                            civx civxVar2 = civxVar;
                                                            eygg eyggVar2 = civxVar2.l;
                                                            Iterator it3 = ((Set) eyggVar2.b()).iterator();
                                                            while (true) {
                                                                messageCoreData4 = messageCoreData3;
                                                                if (!it3.hasNext()) {
                                                                    break;
                                                                } else {
                                                                    ((bayb) it3.next()).g(messageCoreData4);
                                                                }
                                                            }
                                                            if (civeVar6.d()) {
                                                                civxVar2.h.a(str5, messageCoreData4, true);
                                                            }
                                                            civxVar2.j.g(messageCoreData4);
                                                            ((bauh) civxVar2.n.b()).a(messageCoreData4);
                                                            Iterator it4 = ((Set) eyggVar2.b()).iterator();
                                                            while (it4.hasNext()) {
                                                                ((bayb) it4.next()).k(messageCoreData4);
                                                            }
                                                        }
                                                    };
                                                    dqsn dqsnVar = civxVar.i;
                                                    dqsnVar.d("IncomingRcsMessageProcessor#insertMessage", runnable);
                                                    final chxo chxoVar6 = chxoVar5;
                                                    bvdx bvdxVarL = messageCoreData3.L();
                                                    bvdx bvdxVar = bvdx.NOT_SENT;
                                                    if (bvdxVarL != bvdxVar && messageCoreData3.N() != bvdxVar) {
                                                        messageCoreData2 = messageCoreData3;
                                                    } else {
                                                        if (dqsnVar.i()) {
                                                            throw new IllegalArgumentException("Failed requirement.");
                                                        }
                                                        cjnr cjnrVar = civxVar.g;
                                                        aubq aubqVarH = chxoVar6.h();
                                                        chxoVar6.w();
                                                        elny elnyVar = elny.INCOMING_RCS_MESSAGE_PROCESSOR;
                                                        eieu eieuVarK = eiiy.k("SendReportAction#sendReportsForNewMessage");
                                                        try {
                                                            ekrg ekrgVar = cjnr.a;
                                                            ekrd ekrdVar3 = (ekrd) ekrgVar.h();
                                                            ekrz ekrzVar = cqnc.f;
                                                            ekrdVar3.X(ekrzVar, messageCoreData3.F());
                                                            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/rcs/outgoing/RcsReportSender", "sendReportsForNewMessage", 180, "RcsReportSender.java")).q("Starting sending reports for new message");
                                                            messageCoreData2 = messageCoreData3;
                                                            cjnq cjnqVarA = cjnrVar.a(messageCoreData2, aubqVarH, false, null, elnyVar);
                                                            ekrd ekrdVar4 = (ekrd) ekrgVar.h();
                                                            ekrdVar4.X(ekrzVar, messageCoreData2.F());
                                                            ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/rcs/outgoing/RcsReportSender", "sendReportsForNewMessage", 190, "RcsReportSender.java")).t("Finished queuing reports for new message. Result: %s", cjnqVarA);
                                                            eieuVarK.close();
                                                        } finally {
                                                        }
                                                    }
                                                    final ConversationIdType conversationIdType5 = conversationIdType4;
                                                    final MessageCoreData messageCoreData4 = messageCoreData2;
                                                    final ParticipantsTable.BindData bindData2 = bindData;
                                                    chxoVar6.D();
                                                    civxVar.i.d("IncomingRcsMessageProcessor#insertMessageFollowUpWork", new Runnable() { // from class: civj
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                                                        @Override // java.lang.Runnable
                                                        public final void run() throws IOException {
                                                            chxo chxoVar7 = chxoVar6;
                                                            ParticipantsTable.BindData bindData3 = bindData2;
                                                            civx civxVar2 = civxVar;
                                                            ConversationIdType conversationIdType6 = conversationIdType5;
                                                            MessageCoreData messageCoreData5 = messageCoreData4;
                                                            if (!messageCoreData5.cF()) {
                                                                eieu eieuVarH = eiiy.h("ReceiveSmsMessageHelper.extractAndPersistOtp");
                                                                try {
                                                                    ((cpez) civxVar2.k.b()).f(messageCoreData5);
                                                                    fczl.a(eieuVarH, null);
                                                                    ((baqi) civxVar2.c.b()).j(conversationIdType6, messageCoreData5.C(), Long.valueOf(messageCoreData5.o()), civxVar2.a(conversationIdType6, bindData3.T(), chxoVar7.w()), chxoVar7.c(), 0);
                                                                } catch (Throwable th) {
                                                                    try {
                                                                        throw th;
                                                                    } catch (Throwable th2) {
                                                                        fczl.a(eieuVarH, th);
                                                                        throw th2;
                                                                    }
                                                                }
                                                            }
                                                            bbca bbcaVar2 = (bbca) civxVar2.b.b();
                                                            final String strR2 = bindData3.R();
                                                            chxoVar7.z();
                                                            eieu eieuVarK2 = eiiy.k("ParticipantDatabaseOperations#updateParticipantAlias");
                                                            try {
                                                                cqaz.h();
                                                                if (TextUtils.equals((String) ParticipantsTable.k(strR2, new Function() { // from class: bbbp
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    /* renamed from: andThen */
                                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                                        return Function$CC.$default$andThen(this, function);
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    public final Object apply(Object obj5) {
                                                                        return ((ParticipantsTable.BindData) obj5).K();
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    public final /* synthetic */ Function compose(Function function) {
                                                                        return Function$CC.$default$compose(this, function);
                                                                    }
                                                                }), null)) {
                                                                    cqbd cqbdVarD = bbca.b.d();
                                                                    cqbdVarD.I("Not updating alias. Existing alias matches new alias for");
                                                                    cqbdVarD.D("participantId", strR2);
                                                                    cqbdVarD.r();
                                                                } else {
                                                                    bsbs bsbsVarF = ParticipantsTable.f();
                                                                    bsbsVarF.ap("updateParticipantAlias");
                                                                    int iIntValue = ParticipantsTable.i().intValue();
                                                                    int iIntValue2 = ParticipantsTable.i().intValue();
                                                                    if (iIntValue2 < 20060) {
                                                                        dqru.x("alias", iIntValue2);
                                                                    }
                                                                    if (iIntValue >= 20060) {
                                                                        dqru.v(bsbsVarF.a, "alias", null);
                                                                    }
                                                                    bsbsVarF.U(new Function() { // from class: bbbf
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // java.util.function.Function
                                                                        /* renamed from: andThen */
                                                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                                                            return Function$CC.$default$andThen(this, function);
                                                                        }

                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // java.util.function.Function
                                                                        public final Object apply(Object obj5) {
                                                                            bsbx bsbxVar = (bsbx) obj5;
                                                                            eksp ekspVar = bbca.a;
                                                                            bsbxVar.k(strR2);
                                                                            return bsbxVar;
                                                                        }

                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        public final /* synthetic */ Function compose(Function function) {
                                                                            return Function$CC.$default$compose(this, function);
                                                                        }
                                                                    });
                                                                    int iE = bsbsVarF.b().e();
                                                                    bbcaVar2.p(iE, iE != 1 ? "Failed to update participants' alias." : "Successfully updated participants' alias");
                                                                    ((bxlc) bbcaVar2.h.b()).b();
                                                                }
                                                                eieuVarK2.close();
                                                                if (!civxVar2.q.a()) {
                                                                    civxVar2.d.c(conversationIdType6, 11);
                                                                }
                                                                civxVar2.f.b(conversationIdType6, ParticipantsTable.b(bindData3.R()), messageCoreData5);
                                                            } finally {
                                                            }
                                                        }
                                                    });
                                                    civxVar.e.j(messageCoreData4.A(), messageCoreData4.C());
                                                    return fctx.a;
                                                }
                                            });
                                            Iterator it3 = ((Set) eyggVar.b()).iterator();
                                            while (it3.hasNext()) {
                                                ((bayb) it3.next()).d(messageCoreDataJ);
                                            }
                                            MessageIdType messageIdTypeC = messageCoreDataJ.C();
                                            ekrw ekrwVarH5 = a.h();
                                            ekrwVarH5.X(eksq.a, "BugleDataModel");
                                            ekrd ekrdVar3 = (ekrd) ekrwVarH5;
                                            ekrz ekrzVar = cqnc.b;
                                            ekrdVar3.X(ekrzVar, messageCoreDataJ.C());
                                            ekrz ekrzVar2 = cqnc.f;
                                            ekrdVar3.X(ekrzVar2, messageCoreDataJ.F());
                                            ekrz ekrzVar3 = cqnc.s;
                                            ekrdVar3.X(ekrzVar3, messageCoreDataJ.A());
                                            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/rcs/incoming/IncomingRcsMessageProcessor", "insertMessageForPrimaryUser", 871, "IncomingRcsMessageProcessor.kt")).q("Received RCS message.");
                                            ((cscx) this.w.b()).a(messageCoreDataJ, Integer.valueOf(chxoVar5.b()), chxoVar5.o());
                                            if (chxoVar5.w()) {
                                                chxoVar5.A();
                                            }
                                            String strR2 = (chxoVar5.w() && TextUtils.isEmpty(null)) ? chxoVar5.r() : null;
                                            String strP = chxoVar5.p();
                                            LocationInformation locationInformationN2 = chxoVar5.n();
                                            if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(strP) && locationInformationN2 == null) {
                                                conversationIdType2 = conversationIdType4;
                                            } else {
                                                InsertRcsMessageInTelephonyAction insertRcsMessageInTelephonyActionB = ((axrs) this.C).b(conversationIdType4, messageIdTypeC, chxoVar5.g(), axcyVar4.e(), Optional.ofNullable(strR2), z62);
                                                conversationIdType2 = conversationIdType4;
                                                insertRcsMessageInTelephonyActionB.w(0L);
                                            }
                                            ((aypv) this.Y.b()).b(3).w(0L);
                                            if (messageCoreDataJ.cF() && messageCoreDataJ.cM()) {
                                                ((eksl) r.h()).q("Skipping notification from IncomingRcsMessageProcessor due to message being hidden and notified");
                                            } else if (z4) {
                                                eksl ekslVar = (eksl) r.h();
                                                ekslVar.X(ekrzVar, messageCoreDataJ.C());
                                                ekslVar.X(ekrzVar2, messageCoreDataJ.F());
                                                ekslVar.X(ekrzVar3, messageCoreDataJ.A());
                                                ekslVar.q("Skipping notification from IncomingRcsMessageProcessor due to this being a silent delivery message.");
                                            } else {
                                                ((cgpi) this.S.b()).b(messageCoreDataJ.A(), Duration.ofMillis(messageCoreDataJ.o()), messageCoreDataJ.cM());
                                            }
                                            int iE = axcyVar4.e();
                                            elof elofVar = (elof) crrq.a(chxoVar5.f().getByteArray("chat.extra.logData")).toBuilder();
                                            elofVar.copyOnWrite();
                                            elpg elpgVar = (elpg) elofVar.instance;
                                            elpgVar.i = 2;
                                            elpgVar.c = 2 | elpgVar.c;
                                            boolean zCM = messageCoreDataJ.cM();
                                            elofVar.copyOnWrite();
                                            elpg elpgVar2 = (elpg) elofVar.instance;
                                            elpgVar2.d |= 1073741824;
                                            elpgVar2.ag = zCM;
                                            ((ajhd) this.y.b()).H(messageCoreDataJ, iE, elofVar);
                                            Optional optional2 = this.B;
                                            final fdap fdapVar = new fdap() { // from class: civg
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.fdap
                                                public final Object invoke(Object obj5) {
                                                    aikq aikqVar = (aikq) obj5;
                                                    ekrg ekrgVar = civx.a;
                                                    aikqVar.getClass();
                                                    String strR3 = bindData.R();
                                                    int i4 = bbbd.a;
                                                    aikqVar.a(messageCoreDataJ, ParticipantsTable.b(strR3));
                                                    return fctx.a;
                                                }
                                            };
                                            optional2.ifPresent(new Consumer() { // from class: civh
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Consumer
                                                /* renamed from: accept */
                                                public final void z(Object obj5) {
                                                    ekrg ekrgVar = civx.a;
                                                    fdapVar.invoke(obj5);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                    return Consumer$CC.$default$andThen(this, consumer);
                                                }
                                            });
                                            MessageIdType messageIdTypeC2 = messageCoreDataJ.C();
                                            if (z9 && str32 != null) {
                                                cqzn cqznVar = (cqzn) this.aa.b();
                                                messageIdTypeC2.getClass();
                                                conversationIdType2.getClass();
                                                cqyx cqyxVar = (cqyx) cqznVar.a.b();
                                                ArrayList arrayList2 = new ArrayList(fcva.p(iterable2, 10));
                                                for (diip diipVar : iterable2) {
                                                    diipVar.getClass();
                                                    ezdr ezdrVar = (ezdr) ezds.a.createBuilder();
                                                    ezdrVar.getClass();
                                                    eyvu.b(eyzy.UX_COMPONENT_ANNOTATION, ezdrVar);
                                                    eyvu.e(ezdrVar);
                                                    eyvu.d(diipVar.b(), ezdrVar);
                                                    eyvu.c(diipVar.a(), ezdrVar);
                                                    if (diipVar instanceof diin) {
                                                        switch (((diin) diipVar).a.ordinal()) {
                                                            case 0:
                                                                i = 3;
                                                                break;
                                                            case 1:
                                                                i = 4;
                                                                break;
                                                            case 2:
                                                                i = 5;
                                                                break;
                                                            case 3:
                                                                i = 6;
                                                                break;
                                                            case 4:
                                                                i = 7;
                                                                break;
                                                            case 5:
                                                                i = 8;
                                                                break;
                                                            case 6:
                                                                i = 9;
                                                                break;
                                                            case 7:
                                                                i = 10;
                                                                break;
                                                            case 8:
                                                                i = 11;
                                                                break;
                                                            case 9:
                                                                i = 16;
                                                                break;
                                                            case 10:
                                                                i = 12;
                                                                break;
                                                            case 11:
                                                                i = 13;
                                                                break;
                                                            case 12:
                                                                i = 14;
                                                                break;
                                                            case 13:
                                                                i = 17;
                                                                break;
                                                            case 14:
                                                                i = 18;
                                                                break;
                                                            case 15:
                                                                i = 19;
                                                                break;
                                                            case 16:
                                                                i = 20;
                                                                break;
                                                            case 17:
                                                                i = 21;
                                                                break;
                                                            default:
                                                                throw new fctg();
                                                        }
                                                        eyvu.f(i, ezdrVar);
                                                    } else if (diipVar instanceof diio) {
                                                        ezdj ezdjVar = (ezdj) ezdk.a.createBuilder();
                                                        ezdjVar.getClass();
                                                        String str5 = ((diio) diipVar).a;
                                                        ezdjVar.copyOnWrite();
                                                        ((ezdk) ezdjVar.instance).c = str5;
                                                        evsn evsnVarBuild = ezdjVar.build();
                                                        evsnVarBuild.getClass();
                                                        ezdrVar.copyOnWrite();
                                                        ezds ezdsVar = (ezds) ezdrVar.instance;
                                                        ezdsVar.d = (ezdk) evsnVarBuild;
                                                        ezdsVar.c = 8;
                                                    } else if (diipVar instanceof diim) {
                                                        ezdd ezddVar = (ezdd) ezde.a.createBuilder();
                                                        ezddVar.getClass();
                                                        String str6 = ((diim) diipVar).a;
                                                        ezddVar.copyOnWrite();
                                                        ((ezde) ezddVar.instance).b = str6;
                                                        evsn evsnVarBuild2 = ezddVar.build();
                                                        evsnVarBuild2.getClass();
                                                        ezdrVar.copyOnWrite();
                                                        ezds ezdsVar2 = (ezds) ezdrVar.instance;
                                                        ezdsVar2.d = (ezde) evsnVarBuild2;
                                                        ezdsVar2.c = 21;
                                                    } else {
                                                        if (!(diipVar instanceof diil)) {
                                                            throw new fctg();
                                                        }
                                                        eyvu.f(15, ezdrVar);
                                                    }
                                                    arrayList2.add(eyvu.a(ezdrVar));
                                                }
                                                ezdr ezdrVar2 = (ezdr) ezds.a.createBuilder();
                                                ezdrVar2.getClass();
                                                eyvu.b(eyzy.UX_COMPONENT_ANNOTATION, ezdrVar2);
                                                eyvu.e(ezdrVar2);
                                                eyvu.d(0, ezdrVar2);
                                                eyvu.c(0, ezdrVar2);
                                                ezdn ezdnVar = (ezdn) ezdo.a.createBuilder();
                                                ezdnVar.getClass();
                                                ezdnVar.copyOnWrite();
                                                ((ezdo) ezdnVar.instance).b = str32;
                                                evsn evsnVarBuild3 = ezdnVar.build();
                                                evsnVarBuild3.getClass();
                                                ezdrVar2.copyOnWrite();
                                                ezds ezdsVar3 = (ezds) ezdrVar2.instance;
                                                ezdsVar3.d = (ezdo) evsnVarBuild3;
                                                ezdsVar3.c = 22;
                                                cqyxVar.b(conversationIdType2, messageIdTypeC2, fcva.ai(arrayList2, eyvu.a(ezdrVar2)));
                                            }
                                            auvh.h(((crbi) this.z.b()).d(conversationIdType2, messageCoreDataJ.o(), elny.INCOMING));
                                            messageIdTypeC2.getClass();
                                            if (((crlk) this.D.b()).b() && !z62 && !messageIdTypeC2.c()) {
                                                ayeo ayeoVar = this.at;
                                                Object objE = crbf.c.e();
                                                objE.getClass();
                                                ayeoVar.a(conversationIdType2, messageIdTypeC2, ((Number) objE).intValue()).w(0L);
                                            }
                                            this.F.d();
                                            if (!civeVar5.f()) {
                                                eieu eieuVarH = eiiy.h("IncomingRcsMessageProcessor#generateLinkPreview");
                                                try {
                                                    this.A.a(messageCoreDataJ.C());
                                                    fczl.a(eieuVarH, null);
                                                } finally {
                                                }
                                            }
                                            if (!this.q.a()) {
                                                auvh.h(((assl) this.O.b()).a(((alrj) this.M.b()).b(chxoVar5.g()), messageCoreDataJ));
                                            }
                                            this.e.l(conversationIdType2, messageIdTypeC2, new String[0]);
                                            if (!chxoVar5.w() && !chxoVar5.x() && ((alrj) this.M.b()).b(chxoVar5.g()).y()) {
                                                ((bbcw) this.R.b()).b(bindData, conversationIdType2);
                                            }
                                            UUID uuidRandomUUID2 = UUID.randomUUID();
                                            ArrayList arrayList3 = new ArrayList();
                                            arrayList3.add(new batw(bvds.FROM, chxoVar5.t()));
                                            arrayList3.add(new batw(bvds.SELF, chxoVar5.h().d));
                                            if (chxoVar5.w()) {
                                                String strS2 = chxoVar5.s();
                                                if (strS2 == null) {
                                                    strS2 = "";
                                                }
                                                arrayList3.add(new batw(bvds.RCS_GROUP_ID, strS2));
                                            }
                                            baxl baxlVar = (baxl) this.T.b();
                                            long jD = chxoVar5.d();
                                            ekgb ekgbVarA = ekfv.a(arrayList3);
                                            enyw enywVarA = ((asrf) this.U.b()).a();
                                            if (enywVarA != null) {
                                                switch (enywVarA.ordinal()) {
                                                    case 1:
                                                        bveaVar = bvea.RCS_LEGACY;
                                                        break;
                                                    case 2:
                                                        bveaVar = bvea.RCS_SMAPI;
                                                        break;
                                                    case 3:
                                                        bveaVar = bvea.RCS_TACHYGRAM;
                                                        break;
                                                    case 4:
                                                        bveaVar = bvea.NOT_RCS;
                                                        break;
                                                    case 5:
                                                        bveaVar = bvea.RCS_SINGLE_REG;
                                                        break;
                                                    case 6:
                                                        bveaVar = bvea.RCS_DUAL_REG;
                                                        break;
                                                }
                                            } else {
                                                bveaVar = bvea.UNKNOWN_RCS_TYPE;
                                            }
                                            baxlVar.c(uuidRandomUUID2, messageIdTypeC2, jD, ekgbVarA, bveaVar, axcyVar4.e());
                                            if (((Boolean) this.X.b()).booleanValue()) {
                                                Optional optional3 = (Optional) ((eyig) this.W).a;
                                                final fdap fdapVar2 = new fdap() { // from class: civk
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.fdap
                                                    public final Object invoke(Object obj5) {
                                                        bxet bxetVar = (bxet) obj5;
                                                        ekrg ekrgVar = civx.a;
                                                        bxetVar.getClass();
                                                        if (bxetVar.a()) {
                                                            ConversationIdType conversationIdType5 = conversationIdType2;
                                                            ekrw ekrwVarH6 = civx.a.h();
                                                            ekrwVarH6.X(eksq.a, "BugleDataModel");
                                                            ekrd ekrdVar4 = (ekrd) ekrwVarH6;
                                                            ekrdVar4.X(cqnc.s, conversationIdType5);
                                                            ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/rcs/incoming/IncomingRcsMessageProcessor", "updateMatrixParticipant$lambda$4", 753, "IncomingRcsMessageProcessor.kt")).q("Found fake Matrix user");
                                                            bxetVar.c();
                                                            bxetVar.b();
                                                        }
                                                        return fctx.a;
                                                    }
                                                };
                                                optional3.ifPresent(new Consumer() { // from class: civl
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Consumer
                                                    /* renamed from: accept */
                                                    public final void z(Object obj5) {
                                                        ekrg ekrgVar = civx.a;
                                                        fdapVar2.invoke(obj5);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                        return Consumer$CC.$default$andThen(this, consumer);
                                                    }
                                                });
                                            }
                                            ((cmqf) this.I.b()).i(chxoVar5.d());
                                            return messageCoreDataJ;
                                        }
                                        ekrg ekrgVar = a;
                                        ekrw ekrwVarH6 = ekrgVar.h();
                                        ekrz ekrzVar4 = eksq.a;
                                        ekrwVarH6.X(ekrzVar4, "BugleDataModel");
                                        ekrd ekrdVar4 = (ekrd) ekrwVarH6;
                                        ekrz ekrzVar5 = cqnc.f;
                                        eyga eygaVar2 = eygaVarO;
                                        ekrdVar4.X(ekrzVar5, chxoVar2.m());
                                        ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/rcs/incoming/IncomingRcsMessageProcessor", "processInternal", 407, "IncomingRcsMessageProcessor.kt")).q("duplicate message.");
                                        if (!((arym) this.an.b()).a()) {
                                            obj2.getClass();
                                            ConversationIdType conversationIdType5 = conversationIdType;
                                            MessageCoreData messageCoreData2 = messageCoreDataY;
                                            MessageCoreData messageCoreDataJ2 = j(chxoVar2, (ParticipantsTable.BindData) obj2, axcyVar2, conversationIdType5, civeVar2, str2, z8, z3, locationInformation, eygaVar2);
                                            ekrw ekrwVarH7 = ekrgVar.h();
                                            ekrwVarH7.X(ekrzVar4, "BugleDataModel");
                                            ekrd ekrdVar5 = (ekrd) ekrwVarH7;
                                            ekrdVar5.X(ekrzVar5, messageCoreDataJ2.F());
                                            ((ekrd) ekrdVar5.h("com/google/android/apps/messaging/shared/rcs/incoming/IncomingRcsMessageProcessor", "sendBestEffortDeliveryReport", 1395, "IncomingRcsMessageProcessor.kt")).q("Sending best-effort delivery report for duplicate message");
                                            auvw.m(this.ai, null, new civt(this, messageCoreDataJ2, null), 3);
                                            return messageCoreData2;
                                        }
                                        civrVar2.a = messageCoreDataY;
                                        civrVar2.h = null;
                                        civrVar2.b = null;
                                        civrVar2.i = null;
                                        civrVar2.k = null;
                                        civrVar2.j = null;
                                        civrVar2.c = null;
                                        civrVar2.g = 3;
                                        if (h(chxoVar2, civrVar2) != fcylVar) {
                                            return messageCoreDataY;
                                        }
                                    } else {
                                        conversationIdType = conversationIdType32;
                                        civeVar2 = civeVar;
                                    }
                                    Iterable arrayList4 = new ArrayList();
                                    if (z5) {
                                    }
                                    eygaVarO = chxoVar2.o();
                                    if (eygaVarO == null) {
                                    }
                                    if (basd.l(chxoVar2.m())) {
                                    }
                                    if (messageCoreDataY != null) {
                                    }
                                }
                            }
                            z3 = zF;
                            z4 = false;
                            boolean z82 = z4 | z7;
                            if (z2) {
                            }
                            if (((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue()) {
                                Optional optional4 = this.Z;
                                optional4.isPresent();
                                if (str32 != null) {
                                }
                                Iterable arrayList42 = new ArrayList();
                                if (z5) {
                                }
                                eygaVarO = chxoVar2.o();
                                if (eygaVarO == null) {
                                }
                                if (basd.l(chxoVar2.m())) {
                                }
                                if (messageCoreDataY != null) {
                                }
                            } else {
                                Optional optional42 = this.Z;
                                optional42.isPresent();
                                if (str32 != null) {
                                }
                                Iterable arrayList422 = new ArrayList();
                                if (z5) {
                                }
                                eygaVarO = chxoVar2.o();
                                if (eygaVarO == null) {
                                }
                                if (basd.l(chxoVar2.m())) {
                                }
                                if (messageCoreDataY != null) {
                                }
                            }
                        } else {
                            if (!k(conversationIdType32, chxoVar2.h())) {
                                ekrw ekrwVarJ2 = a.j();
                                ekrwVarJ2.X(eksq.a, "BugleDataModel");
                                ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/rcs/incoming/IncomingRcsMessageProcessor", "getGroupSubscriptionInternal", 718, "IncomingRcsMessageProcessor.kt")).q("The identity on which the message was received is not longer part of the group. ");
                            }
                            axcyVarI = i(chxoVar2);
                        }
                    }
                }
                obj3 = obj;
            } else {
                obj2 = objB;
                obj3 = obj;
                axcyVarI = i(chxoVar2);
            }
            axcyVar = axcyVarI;
            if (chxoVar2.w()) {
            }
            if (z62) {
            }
            civeVar.getClass();
            locationInformation = (LocationInformation) obj3;
            if (!civn.a(str32, locationInformation, civeVar)) {
            }
            fcsu fcsuVar22 = this.v;
            boolean zF2 = z62 & ((bwwe) fcsuVar22.b()).f(conversationIdType32);
            boolean zG2 = ((bwwe) fcsuVar22.b()).g(conversationIdType32);
            if (zF2) {
                if (chxoVar2.x()) {
                }
                z3 = zF2;
                z4 = false;
                boolean z822 = z4 | z7;
                if (z2) {
                }
                if (((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue()) {
                }
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0087, code lost:
    
        if (r12 == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0095, code lost:
    
        if (r12 == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(chxo chxoVar, aubq aubqVar, fcxy fcxyVar) throws Throwable {
        civu civuVar;
        Object obj;
        chwo chwoVar;
        Object obj2;
        Object obj3;
        if (fcxyVar instanceof civu) {
            civuVar = (civu) fcxyVar;
            int i = civuVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                civuVar.d = i - Integer.MIN_VALUE;
            } else {
                civuVar = new civu(this, fcxyVar);
            }
        }
        Object objG = civuVar.b;
        Object obj4 = fcyl.a;
        int i2 = civuVar.d;
        if (i2 == 0) {
            fctl.b(objG);
            if (!chxoVar.u()) {
                ekrw ekrwVarE = a.e();
                ekrwVarE.X(eksq.a, "BugleDataModel");
                ekrd ekrdVar = (ekrd) ekrwVarE;
                ekrdVar.X(cqnc.f, chxoVar.m());
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/rcs/incoming/IncomingRcsMessageProcessor", "sendDeliveredReportForBlockedUser", 1279, "IncomingRcsMessageProcessor.kt")).q("No need to send a delivered report for blocked user.");
                return fctx.a;
            }
            if (((arym) this.an.b()).a()) {
                civuVar.a = chxoVar;
                civuVar.d = 1;
                objG = h(chxoVar, civuVar);
                obj = chxoVar;
            } else {
                civuVar.a = chxoVar;
                civuVar.d = 2;
                objG = g(chxoVar, aubqVar, civuVar);
                obj3 = chxoVar;
            }
            return obj4;
        }
        if (i2 == 1) {
            Object obj5 = civuVar.a;
            fctl.b(objG);
            obj = obj5;
            chwoVar = (chwo) objG;
            obj2 = obj;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj6 = civuVar.a;
            fctl.b(objG);
            obj3 = obj6;
            chwoVar = (chwo) objG;
            obj2 = obj3;
        }
        ((ajhd) this.y.b()).aa(((chxo) obj2).m(), chwoVar.b, chwoVar.c);
        ekrw ekrwVarE2 = a.e();
        ekrwVarE2.X(eksq.a, "BugleDataModel");
        ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/rcs/incoming/IncomingRcsMessageProcessor", "sendDeliveredReportForBlockedUser", 1296, "IncomingRcsMessageProcessor.kt")).q("Stop incoming RCS message processing from blocked user.");
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(chxo chxoVar, aubq aubqVar, fcxy fcxyVar) throws Throwable {
        civv civvVar;
        asrg asrgVar;
        Optional optionalEmpty;
        if (fcxyVar instanceof civv) {
            civvVar = (civv) fcxyVar;
            int i = civvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                civvVar.c = i - Integer.MIN_VALUE;
            } else {
                civvVar = new civv(this, fcxyVar);
            }
        }
        Object objC = civvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = civvVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (chxoVar.w()) {
                String strS = chxoVar.s();
                String strR = chxoVar.r();
                if (strS == null || strR == null) {
                    throw new IllegalArgumentException("RCS group conversation information not found");
                }
                audu auduVarA = this.K.a(strS, strR);
                auduVarA.getClass();
                asrgVar = asrh.e(auduVarA, aubqVar);
            } else {
                asrgVar = new asrg(aubqVar);
            }
            cmpq cmpqVar = this.J;
            basd basdVarM = chxoVar.m();
            Instant instantOfEpochMilli = Instant.ofEpochMilli(chxoVar.e());
            Bundle bundleF = chxoVar.f();
            String string = bundleF.getString("chat.extra.customDeliveryReceiptContentType");
            byte[] byteArray = bundleF.getByteArray("chat.extra.customDeliveryReceipt");
            if (string != null && byteArray != null) {
                optionalEmpty = Optional.of(new cmnr(string, byteArray));
            } else {
                if (string != null || byteArray != null) {
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleDataModel");
                    ekrd ekrdVar = (ekrd) ekrwVarJ;
                    ekrdVar.X(cqnc.f, chxoVar.m());
                    ekrdVar.X(cqnc.B, string);
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/rcs/incoming/IncomingRcsMessageProcessor", "getOptionalRcsMessageReceiptConverter", 1433, "IncomingRcsMessageProcessor.kt")).q("custom report contentType or receipt is null");
                    throw new IllegalArgumentException("custom contentType and receipt must both be null or not null");
                }
                optionalEmpty = Optional.empty();
            }
            eiju eijuVarB = cmpqVar.b(basdVarM, instantOfEpochMilli, asrgVar, optionalEmpty, chxoVar.h(), chxoVar.f());
            eijuVarB.getClass();
            civvVar.c = 1;
            objC = fdxs.c(eijuVarB, civvVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(chxo chxoVar, fcxy fcxyVar) throws Throwable {
        civw civwVar;
        basd basdVarM;
        auib auibVar;
        aubt aubtVarA;
        cbqz cbqzVarA;
        aubq aubqVarH;
        Object objD;
        chgn chgnVar;
        String str;
        String str2;
        Object obj;
        String str3;
        Object objC;
        basd basdVar;
        chwo chwoVar;
        chxo chxoVar2 = chxoVar;
        if (fcxyVar instanceof civw) {
            civwVar = (civw) fcxyVar;
            int i = civwVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                civwVar.e = i - Integer.MIN_VALUE;
            } else {
                civwVar = new civw(this, fcxyVar);
            }
        }
        Object obj2 = civwVar.c;
        Object obj3 = fcyl.a;
        int i2 = civwVar.e;
        if (i2 == 0) {
            fctl.b(obj2);
            basdVarM = chxoVar2.m();
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleDataModel");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(cqnc.f, basdVarM);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/rcs/incoming/IncomingRcsMessageProcessor", "sendDeliveryReportWithPipeline", 1310, "IncomingRcsMessageProcessor.kt")).q("Sending best-effort delivery report for duplicate message or blocked user");
            chxoVar2.E();
            atau atauVar = (atau) this.ap.b();
            auibVar = (auib) atauVar.fM(cqdr.a());
            fcsu fcsuVar = this.am;
            aubtVarA = ((chgn) fcsuVar.b()).a(chxoVar2.f());
            chxoVar2.f();
            cbqzVarA = this.as.a(chxoVar2.f());
            chgn chgnVar2 = (chgn) fcsuVar.b();
            aubqVarH = chxoVar2.h();
            civwVar.a = chxoVar2;
            civwVar.f = basdVarM;
            civwVar.g = aubtVarA;
            civwVar.h = cbqzVarA;
            civwVar.b = chgnVar2;
            civwVar.i = auibVar;
            civwVar.j = aubqVarH;
            civwVar.e = 1;
            objD = d(chxoVar2, civwVar);
            chgnVar = chgnVar2;
            if (objD == obj3) {
                return obj3;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                basd basdVar2 = (basd) civwVar.a;
                fctl.b(obj2);
                basdVar = basdVar2;
                objC = obj2;
                str = "sendDeliveryReportWithPipeline";
                str2 = "com/google/android/apps/messaging/shared/rcs/incoming/IncomingRcsMessageProcessor";
                obj = "BugleDataModel";
                str3 = "IncomingRcsMessageProcessor.kt";
                chwoVar = (chwo) objC;
                if (chwoVar.a) {
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, obj);
                    ekrd ekrdVar2 = (ekrd) ekrwVarJ;
                    ekrdVar2.X(cqnc.f, basdVar);
                    ((ekrd) ekrdVar2.h(str2, str, 1352, str3)).t("Failed to send best-effort delivery report: %s", chwoVar);
                    return chwoVar;
                }
                ekrw ekrwVarH2 = a.h();
                ekrwVarH2.X(eksq.a, obj);
                ekrd ekrdVar3 = (ekrd) ekrwVarH2;
                ekrdVar3.X(cqnc.f, basdVar);
                ((ekrd) ekrdVar3.h(str2, str, 1347, str3)).t("Best-effort delivery report sent. %s", chwoVar);
                return chwoVar;
            }
            aubq aubqVar = civwVar.j;
            auibVar = civwVar.i;
            Object obj4 = civwVar.b;
            cbqzVarA = civwVar.h;
            aubtVarA = civwVar.g;
            basd basdVar3 = civwVar.f;
            chxo chxoVar3 = (chxo) civwVar.a;
            fctl.b(obj2);
            aubqVarH = aubqVar;
            chxoVar2 = chxoVar3;
            objD = obj2;
            basdVarM = basdVar3;
            chgnVar = obj4;
        }
        axcm axcmVar = (axcm) objD;
        Instant instantOfEpochMilli = Instant.ofEpochMilli(chxoVar2.e());
        instantOfEpochMilli.getClass();
        chbs chbsVar = new chbs(chxoVar2.i(), chxoVar2.j());
        eyga eygaVarO = chxoVar2.o();
        if (eygaVarO == null) {
            eyfy eyfyVar = (eyfy) eyga.a.createBuilder();
            eyfyVar.getClass();
            eygaVarO = eygb.b(eyfyVar);
        }
        eyga eygaVar = eygaVarO;
        basd basdVarM2 = chxoVar2.m();
        boolean z = !fdbq.f(cbqzVarA, cbqz.a);
        cbqzVarA.getClass();
        auhk auhkVar = auhk.DELIVERY;
        elny elnyVar = elny.INCOMING_RCS_MESSAGE_PROCESSOR;
        Bundle bundleF = chxoVar2.f();
        civwVar.a = basdVarM;
        civwVar.f = null;
        civwVar.g = null;
        civwVar.h = null;
        civwVar.b = null;
        civwVar.i = null;
        civwVar.j = null;
        civwVar.e = 2;
        str = "sendDeliveryReportWithPipeline";
        civw civwVar2 = civwVar;
        str2 = "com/google/android/apps/messaging/shared/rcs/incoming/IncomingRcsMessageProcessor";
        basd basdVar4 = basdVarM;
        obj = "BugleDataModel";
        str3 = "IncomingRcsMessageProcessor.kt";
        objC = chgnVar.c(auibVar, aubqVarH, axcmVar, instantOfEpochMilli, chbsVar, eygaVar, basdVarM2, z, cbqzVarA, aubtVarA, auhkVar, elnyVar, bundleF, civwVar2);
        if (objC == obj3) {
            return obj3;
        }
        basdVar = basdVar4;
        chwoVar = (chwo) objC;
        if (chwoVar.a) {
        }
    }
}
