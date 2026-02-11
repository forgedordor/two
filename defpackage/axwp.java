package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.car.app.hardware.info.EnergyProfile;
import com.google.android.apps.messaging.shared.datamodel.action.ProcessDownloadedMmsAction;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.data.MessageData;
import com.google.android.apps.messaging.shared.datamodel.data.MessagePartData;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.time.Duration;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class axwp implements axur {
    public final Action A;
    public final aymo B;
    private final cogw D;
    private final cmvy E;
    private final fcsu F;
    private final bbhh G;
    private final Optional H;
    private final fcsu I;
    private final aipo J;
    private final crtq K;
    private final fcsu L;
    private final cmop M;
    private final axkf N;
    private final ayqd O;
    private final bxlc P;
    private final bbfn Q;
    private final dqsn R;
    private final cqjy S;
    private final cmqf T;
    private final bydb U;
    private final ckxh V;
    private final aiyt W;
    private final Optional X;
    private final fcsu Y;
    private final fcyh Z;
    private final fcsu aa;
    private final eygg ab;
    private final dzuc ac;
    private final fcsu ad;
    private final fcsu ae;
    private final fcsu af;
    private final fcsu ag;
    private final fcsu ah;
    private final fcsu ai;
    private final aprr aj;
    private final fcsu ak;
    private final fcsu al;
    private final fcsu am;
    private final fcsu an;
    private final fcsu ao;
    private final awlc ap;
    private final fcsu aq;
    private final fcsu ar;
    private final fcsu as;
    private final fcsu at;
    private final ayeo au;
    public final Context c;
    public final cmos d;
    public final byeb e;
    public final ajhd f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public final fcsu j;
    public final fcsu k;
    public final fcsu l;
    public final cmqj m;
    public final bbdl n;
    public final cmoq o;
    public final axsh p;
    public final bahv q;
    public final fcsu r;
    public final fcsu s;
    public final fdjx t;
    public final fdjx u;
    public final fcyh v;
    public final fcsu w;
    public final fcsu x;
    public final fcsu y;
    public final anty z;
    public static final cqce a = cqce.g("BugleDataModel", "ProcessDownloadedMmsAction");
    public static final eksp b = eksp.c("Bugle");
    private static final eksp C = eksp.c("BugleNotifications");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public axwp(Context context, cogw cogwVar, cmos cmosVar, cmvy cmvyVar, fcsu fcsuVar, bbhh bbhhVar, Optional optional, byeb byebVar, ajhd ajhdVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, aipo aipoVar, crtq crtqVar, fcsu fcsuVar8, cmqj cmqjVar, fcsu fcsuVar9, bbdl bbdlVar, cmop cmopVar, axkf axkfVar, cmoq cmoqVar, ayqd ayqdVar, bxlc bxlcVar, bbfn bbfnVar, dqsn dqsnVar, ayeo ayeoVar, axsh axshVar, bahv bahvVar, cqjy cqjyVar, cmqf cmqfVar, bydb bydbVar, ckxh ckxhVar, aiyt aiytVar, fcsu fcsuVar10, Optional optional2, fcsu fcsuVar11, fcsu fcsuVar12, fdjx fdjxVar, fdjx fdjxVar2, fcyh fcyhVar, fcyh fcyhVar2, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, eygg eyggVar, dzuc dzucVar, fcsu fcsuVar16, fcsu fcsuVar17, fcsu fcsuVar18, fcsu fcsuVar19, fcsu fcsuVar20, fcsu fcsuVar21, fcsu fcsuVar22, aprr aprrVar, fcsu fcsuVar23, fcsu fcsuVar24, fcsu fcsuVar25, fcsu fcsuVar26, fcsu fcsuVar27, awlc awlcVar, anty antyVar, fcsu fcsuVar28, fcsu fcsuVar29, fcsu fcsuVar30, fcsu fcsuVar31, Action action) {
        this.c = context;
        this.D = cogwVar;
        this.d = cmosVar;
        this.E = cmvyVar;
        this.F = fcsuVar;
        this.G = bbhhVar;
        this.H = optional;
        this.e = byebVar;
        this.f = ajhdVar;
        this.g = fcsuVar2;
        this.h = fcsuVar3;
        this.i = fcsuVar4;
        this.j = fcsuVar5;
        this.k = fcsuVar6;
        this.I = fcsuVar7;
        this.J = aipoVar;
        this.K = crtqVar;
        this.l = fcsuVar8;
        this.m = cmqjVar;
        this.L = fcsuVar9;
        this.n = bbdlVar;
        this.M = cmopVar;
        this.N = axkfVar;
        this.o = cmoqVar;
        this.O = ayqdVar;
        this.P = bxlcVar;
        this.Q = bbfnVar;
        this.R = dqsnVar;
        this.au = ayeoVar;
        this.p = axshVar;
        this.q = bahvVar;
        this.S = cqjyVar;
        this.T = cmqfVar;
        this.U = bydbVar;
        this.V = ckxhVar;
        this.W = aiytVar;
        this.r = fcsuVar10;
        this.X = optional2;
        this.s = fcsuVar11;
        this.Y = fcsuVar12;
        this.t = fdjxVar;
        this.u = fdjxVar2;
        this.v = fcyhVar;
        this.Z = fcyhVar2;
        this.w = fcsuVar13;
        this.x = fcsuVar14;
        this.aa = fcsuVar15;
        this.ab = eyggVar;
        this.ac = dzucVar;
        this.y = fcsuVar16;
        this.ad = fcsuVar17;
        this.ae = fcsuVar18;
        this.af = fcsuVar19;
        this.ag = fcsuVar20;
        this.ah = fcsuVar21;
        this.ai = fcsuVar22;
        this.aj = aprrVar;
        this.ak = fcsuVar23;
        this.al = fcsuVar24;
        this.am = fcsuVar25;
        this.an = fcsuVar26;
        this.ao = fcsuVar27;
        this.ap = awlcVar;
        this.z = antyVar;
        this.aq = fcsuVar28;
        this.ar = fcsuVar29;
        this.as = fcsuVar30;
        this.at = fcsuVar31;
        this.A = action;
        aymo aymoVar = action.v;
        aymoVar.getClass();
        this.B = aymoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final cczi b() {
        return cdag.h(cdag.b, "bug_193237225_use_lightweight_scope", false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object o(int i, int i2, Uri uri, long j, int i3, fcxy fcxyVar) {
        return ((Boolean) avos.a.e()).booleanValue() ? i(i, i2, uri, j, i3, fcxyVar) : j(i, i2, uri, j, i3, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object p(ekgb ekgbVar, fcxy fcxyVar) {
        return k(Optional.of(ekgbVar), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final fcti q() {
        aymo aymoVar = this.B;
        return new fcti(bary.b(aymoVar.l("message_id")), barn.b(aymoVar.l("conversation_id")));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void r(MessageIdType messageIdType, int i) {
        aiyc aiycVar = (aiyc) aiyd.a.createBuilder();
        aiycVar.copyOnWrite();
        aiyd aiydVar = (aiyd) aiycVar.instance;
        aiydVar.c = 2;
        aiydVar.b |= 1;
        elpq elpqVar = (elpq) elpr.a.createBuilder();
        String strB = messageIdType.b();
        elpqVar.copyOnWrite();
        elpr elprVar = (elpr) elpqVar.instance;
        strB.getClass();
        elprVar.b |= 1;
        elprVar.c = strB;
        aiycVar.copyOnWrite();
        aiyd aiydVar2 = (aiyd) aiycVar.instance;
        elpr elprVar2 = (elpr) elpqVar.build();
        elprVar2.getClass();
        aiydVar2.d = elprVar2;
        aiydVar2.b |= 2;
        aiycVar.copyOnWrite();
        aiyd aiydVar3 = (aiyd) aiycVar.instance;
        aiydVar3.b |= 4;
        aiydVar3.e = i;
        aymo aymoVar = this.B;
        int iA = aymoVar.a("result_code");
        aiycVar.copyOnWrite();
        aiyd aiydVar4 = (aiyd) aiycVar.instance;
        aiydVar4.b |= 16;
        aiydVar4.g = iA;
        int iA2 = aymoVar.a("mms_last_connection_failure_cause_code");
        aiycVar.copyOnWrite();
        aiyd aiydVar5 = (aiyd) aiycVar.instance;
        aiydVar5.b |= 64;
        aiydVar5.i = iA2;
        this.W.e((aiyd) aiycVar.build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void s(axus axusVar) {
        MessageCoreData messageCoreDataE;
        if (axusVar.d() != null) {
            ContentValues contentValues = new ContentValues(1);
            contentValues.put("read", Boolean.valueOf(axusVar.k()));
            ainv ainvVarB = this.J.b("Bugle.Telephony.Update.Mms.Read.Latency");
            cdzz.b(axusVar.c().getContentResolver(), axusVar.d(), contentValues, null, null);
            ainvVarB.c();
        }
        if (!axusVar.m().b() && (messageCoreDataE = axusVar.e()) != null && !messageCoreDataE.cF()) {
            ((eksl) C.h()).q("Creating notification from ProcessDownloadedMmsAsyncAction");
            ((cgpi) this.ad.b()).b(axusVar.m(), Duration.ofMillis(axusVar.b()), false);
        }
        ((cggg) this.am.b()).b();
        final ConversationIdType conversationIdTypeM = axusVar.m();
        if (!conversationIdTypeM.b()) {
            this.P.l(conversationIdTypeM, axusVar.h(), new String[0]);
            if (((crlk) this.L.b()).b() && !conversationIdTypeM.b()) {
                String[] strArr = bprf.a;
                bppg bppgVar = new bppg();
                bppgVar.c(1);
                bppgVar.b(axusVar.h().b());
                bppgVar.d(2);
                final bppd bppdVarA = bppgVar.a();
                final dqsy dqsyVarB = bprf.b();
                dqru.b(bprf.b(), "generic_worker_queue", bppdVarA, new Function() { // from class: bppb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return Long.valueOf(dqsyVarB.P("generic_worker_queue", (dqst) obj));
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }, new Consumer() { // from class: bppc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj) {
                        Long l = (Long) obj;
                        if (l.longValue() >= 0) {
                            bppd bppdVar = bppdVarA;
                            bppdVar.a = String.valueOf(l);
                            bppdVar.fN(0);
                        }
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                ayeo ayeoVar = this.au;
                MessageIdType messageIdTypeH = axusVar.h();
                Object objE = crbf.c.e();
                objE.getClass();
                ayeoVar.a(conversationIdTypeM, messageIdTypeH, ((Number) objE).intValue()).z();
            }
        }
        final MessageCoreData messageCoreDataE2 = axusVar.e();
        if (messageCoreDataE2 != null) {
            Iterator it = ((Set) this.ab.b()).iterator();
            while (it.hasNext()) {
                ((baxz) it.next()).gb(messageCoreDataE2);
            }
            final ParticipantsTable.BindData bindDataI = axusVar.i();
            if (bindDataI != null) {
                this.ap.d(new Consumer() { // from class: axvd
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj) {
                        baxy baxyVar = (baxy) obj;
                        baxyVar.getClass();
                        axwp axwpVar = this;
                        baxyVar.b(conversationIdTypeM, axwpVar.z.h(((alrj) axwpVar.r.b()).t(bindDataI)));
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            }
            Optional optional = this.H;
            final fdap fdapVar = new fdap() { // from class: axvf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    aikq aikqVar = (aikq) obj;
                    cqce cqceVar = axwp.a;
                    aikqVar.getClass();
                    MessageCoreData messageCoreData = messageCoreDataE2;
                    String strAB = messageCoreData.aB();
                    int i = bbbd.a;
                    aikqVar.a(messageCoreData, ParticipantsTable.b(strAB));
                    return fctx.a;
                }
            };
            optional.ifPresent(new Consumer() { // from class: axvg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    cqce cqceVar = axwp.a;
                    fdapVar.invoke(obj);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
        this.G.a(axusVar.h());
        this.P.l(axusVar.g(), axusVar.h(), new String[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void t(cmny cmnyVar) {
        String strC;
        for (baxz baxzVar : (Set) this.ab.b()) {
            Iterator it = cmnyVar.x.iterator();
            while (true) {
                if (!it.hasNext()) {
                    strC = null;
                    break;
                }
                cmnz cmnzVar = (cmnz) it.next();
                if (cmnzVar.e()) {
                    strC = cmop.c(cmnzVar);
                    break;
                }
            }
            baxzVar.e(strC);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void u(bvds bvdsVar, ekhx ekhxVar, ekfw ekfwVar) {
        ekqg ekqgVarListIterator = ekhxVar.listIterator();
        ekqgVarListIterator.getClass();
        while (ekqgVarListIterator.hasNext()) {
            ekfwVar.h(new batw(bvdsVar, (String) ekqgVarListIterator.next()));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final axus a(int i, int i2, Uri uri) {
        long jS;
        int iF;
        int i3;
        aymo aymoVar = this.B;
        int iB = aymoVar.b("sub_id", -1);
        ConversationIdType conversationIdTypeB = barn.b(aymoVar.l("conversation_id"));
        Uri uri2 = (Uri) aymoVar.h("notification_uri");
        MessageIdType messageIdTypeB = bary.b(aymoVar.l("message_id"));
        boolean zY = aymoVar.y("auto_download");
        boolean zF = ((bwwe) this.F.b()).f(conversationIdTypeB);
        int iA = i != 2 ? i != 3 ? aymoVar.a("status_if_failed") : 107 : zY ? EnergyProfile.EVCONNECTOR_TYPE_OTHER : 106;
        cqjy cqjyVar = this.S;
        if (cqjyVar.p()) {
            iA = cqjyVar.l;
        }
        int i4 = iA;
        this.p.a(uri2, messageIdTypeB, conversationIdTypeB, i4, i2, uri2 != null, false);
        MessageCoreData messageCoreDataA = ((baxe) this.g.b()).A(messageIdTypeB);
        ajhd ajhdVar = this.f;
        ConversationIdType conversationIdTypeA = barn.a;
        if (messageCoreDataA != null) {
            jS = messageCoreDataA.s();
            conversationIdTypeA = messageCoreDataA.A();
            conversationIdTypeA.getClass();
            iF = messageCoreDataA.f();
        } else {
            jS = -1;
            iF = 0;
        }
        ConversationIdType conversationIdType = conversationIdTypeA;
        long j = jS;
        int iB2 = aymoVar.b("sub_id", -1);
        int iA2 = aymoVar.a("result_code");
        int iA3 = aymoVar.a("http_status_code");
        long jD = aymoVar.d("received_timestamp") * 1000;
        String strL = aymoVar.l("content_location");
        if (cqjyVar.p()) {
            i3 = i4;
        } else {
            ajhdVar.J(iB2, iA2, iA3, iF, aika.i(null, strL, jD, null, null), i4, j, conversationIdType);
            i3 = i4;
            ajft ajftVarE = ajhdVar.e();
            if (ajftVarE != null) {
                ajftVarE.a(0, uri, iA3);
            }
        }
        r(messageIdTypeB, i3);
        ((baqi) this.j.b()).b(conversationIdTypeB, true, bvdk.UNARCHIVED);
        return axus.l(uri, this.c, messageIdTypeB, conversationIdTypeB.a(), zF, null, null, iB, -1L, null, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v36, resolved type: embv */
    /* JADX DEBUG: Multi-variable search result rejected for r3v37, resolved type: embv */
    /* JADX DEBUG: Multi-variable search result rejected for r3v49, resolved type: embv */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01b3, code lost:
    
        if (defpackage.fdin.a(r5, r6, r14) != r15) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0316 A[EDGE_INSN: B:116:0x0316->B:84:0x0316 BREAK  A[LOOP:0: B:61:0x0265->B:83:0x030f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x032e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        axvy axvyVar;
        String strL;
        String str;
        String str2;
        String str3;
        int iA;
        String str4;
        Uri uriD;
        int iA2;
        long j;
        int i;
        String str5;
        long j2;
        String str6;
        String str7;
        long j3;
        String str8;
        String str9;
        String str10;
        String str11;
        lx lxVar;
        String str12;
        String str13;
        Uri uri;
        lx lxVar2;
        final int i2;
        String str14;
        String str15;
        String str16;
        String str17;
        embx embxVar;
        int i3;
        long j4;
        lx lxVar3;
        ln lnVar;
        int i4;
        final embx embxVar2;
        if (fcxyVar instanceof axvy) {
            axvyVar = (axvy) fcxyVar;
            int i5 = axvyVar.g;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                axvyVar.g = i5 - Integer.MIN_VALUE;
            } else {
                axvyVar = new axvy(this, fcxyVar);
            }
        }
        axvy axvyVar2 = axvyVar;
        Object objA = axvyVar2.e;
        fcyl fcylVar = fcyl.a;
        int i6 = axvyVar2.g;
        if (i6 == 0) {
            fctl.b(objA);
            aymo aymoVar = this.B;
            int iB = aymoVar.b("sub_id", -1);
            MessageIdType messageIdTypeB = bary.b(aymoVar.l("message_id"));
            String strL2 = aymoVar.l("transaction_id");
            strL = aymoVar.l("content_location");
            boolean z = aymoVar.z("send_deferred_resp_status", false);
            long jD = aymoVar.d("message_logging_id");
            if (!z) {
                if (aymoVar.y("downloaded_by_mms_api_or_lib")) {
                    int iA3 = aymoVar.a("result_code");
                    if (iA3 == -1) {
                        Uri uri2 = (Uri) aymoVar.h("content_uri");
                        axvyVar2.b = strL2;
                        axvyVar2.h = strL;
                        axvyVar2.a = iB;
                        axvyVar2.c = jD;
                        axvyVar2.g = 2;
                        objA = fdin.a(eicg.a(this.v), new axwd(null, this, uri2), axvyVar2);
                        if (objA != fcylVar) {
                            i = iB;
                            str5 = strL2;
                            j2 = jD;
                        }
                    } else {
                        str = "raw_status";
                        str2 = "request_status";
                        str3 = "message_size";
                        int iA4 = this.B.a("http_status_code");
                        cqbd cqbdVarE = a.e();
                        cqbdVarE.I("Platform returned error. resultCode:");
                        cqbdVarE.G(iA3);
                        cqbdVarE.v(", httpCode:");
                        cqbdVarE.G(iA4);
                        cqbdVarE.r();
                        iA2 = this.d.a(iA3, iA4, iB);
                        if (this.aj.a() && iA3 == 13) {
                            uriD = null;
                            iA = 10006;
                        } else {
                            iA = 0;
                            uriD = null;
                        }
                        j = 0;
                        str4 = "mms_uri";
                    }
                } else {
                    str = "raw_status";
                    str2 = "request_status";
                    str3 = "message_size";
                    aymo aymoVar2 = this.B;
                    aprr aprrVar = this.aj;
                    int iA5 = aymoVar2.a("status");
                    iA = (aprrVar.a() && aymoVar2.a("result_code") == 13) ? 10006 : 0;
                    str4 = "mms_uri";
                    uriD = (Uri) aymoVar2.h(str4);
                    iA2 = iA5;
                    j = 0;
                }
                Bundle bundle = new Bundle();
                bundle.putInt(str2, iA2);
                bundle.putInt(str, iA);
                bundle.putParcelable(str4, uriD);
                bundle.putLong(str3, j);
                return bundle;
            }
            cqbd cqbdVarC = a.c();
            cqbdVarC.I("Auto-download of message failed; sending DEFERRED NotifyRespInd.");
            cqbdVarC.d(messageIdTypeB);
            cqbdVarC.r();
            fcyh fcyhVarA = eicg.a(this.v);
            axvv axvvVar = new axvv(null, this, iB, strL2, strL, jD);
            axvyVar2.g = 1;
            if (fdin.a(fcyhVarA, axvvVar, axvyVar2) != fcylVar) {
                return null;
            }
            return fcylVar;
        }
        if (i6 == 1) {
            fctl.b(objA);
            return null;
        }
        if (i6 != 2) {
            if (i6 != 3) {
                if (i6 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j4 = axvyVar2.c;
                int i7 = axvyVar2.a;
                lxVar3 = (lx) axvyVar2.b;
                fctl.b(objA);
                str14 = "message_size";
                str15 = "mms_uri";
                str16 = "raw_status";
                str17 = "request_status";
                i2 = i7;
                i3 = 4;
                embxVar = null;
                chvf chvfVar = (chvf) objA;
                iA2 = chvfVar.c();
                iA = chvfVar.a();
                uriD = chvfVar.d();
                ckxh ckxhVar = this.V;
                lnVar = lxVar3.b;
                if (((Boolean) ckwu.b.e()).booleanValue() && lnVar != null) {
                    int i8 = ckxg.a;
                    i4 = 0;
                    while (true) {
                        if (i4 >= lnVar.a()) {
                            break;
                        }
                        lt ltVarB = lnVar.b(i4);
                        byte[] bArrN = ltVarB.n();
                        if (bArrN == null || !"application/smil".equals(new String(bArrN))) {
                            i4++;
                        } else {
                            embv embvVarB = ckxg.b(ltVarB.p());
                            if (embvVarB != null) {
                                embvVarB.copyOnWrite();
                                embx embxVar3 = (embx) embvVarB.instance;
                                embx embxVar4 = embx.a;
                                embxVar3.f = 2;
                                embxVar3.b |= 8;
                                embxVar2 = (embx) embvVarB.build();
                            } else {
                                embv embvVarB2 = ckxg.b(ltVarB.m());
                                if (embvVarB2 == null) {
                                    byte[] bArrL = ltVarB.l();
                                    if (bArrL != null) {
                                        String str18 = new String(bArrL);
                                        embv embvVarA = (str18.startsWith("<") && str18.endsWith(">")) ? ckxg.a(str18.substring(1, str18.length() - 1)) : embxVar;
                                        if (embvVarA != 0) {
                                            embvVarA.copyOnWrite();
                                            embx embxVar5 = (embx) embvVarA.instance;
                                            embx embxVar6 = embx.a;
                                            embxVar5.f = i3;
                                            embxVar5.b |= 8;
                                            embxVar2 = (embx) embvVarA.build();
                                        }
                                    }
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putInt(str2, iA2);
                                    bundle2.putInt(str, iA);
                                    bundle2.putParcelable(str4, uriD);
                                    bundle2.putLong(str3, j);
                                    return bundle2;
                                }
                                embvVarB2.copyOnWrite();
                                embx embxVar7 = (embx) embvVarB2.instance;
                                embx embxVar8 = embx.a;
                                embxVar7.f = 3;
                                embxVar7.b |= 8;
                                embxVar2 = (embx) embvVarB2.build();
                            }
                        }
                    }
                    embxVar2 = embxVar;
                    if (embxVar2 != null) {
                        final ckxc ckxcVar = ckxhVar.a;
                        ckxcVar.k(new Supplier() { // from class: ckxb
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                embr embrVar = (embr) embs.a.createBuilder();
                                embrVar.copyOnWrite();
                                embs embsVar = (embs) embrVar.instance;
                                embsVar.c = embxVar2;
                                embsVar.b |= 1;
                                embx embxVarA = ckxcVar.a.a(i2);
                                embrVar.copyOnWrite();
                                embs embsVar2 = (embs) embrVar.instance;
                                embxVarA.getClass();
                                embsVar2.d = embxVarA;
                                embsVar2.b |= 2;
                                return (embs) embrVar.build();
                            }
                        });
                    }
                }
                j = j4;
                str3 = str14;
                str4 = str15;
                str = str16;
                str2 = str17;
                Bundle bundle22 = new Bundle();
                bundle22.putInt(str2, iA2);
                bundle22.putInt(str, iA);
                bundle22.putParcelable(str4, uriD);
                bundle22.putLong(str3, j);
                return bundle22;
            }
            long j5 = axvyVar2.d;
            j2 = axvyVar2.c;
            i = axvyVar2.a;
            lx lxVar4 = axvyVar2.i;
            str6 = axvyVar2.h;
            str5 = (String) axvyVar2.b;
            fctl.b(objA);
            str13 = "message_size";
            str11 = "raw_status";
            str12 = "request_status";
            lxVar = lxVar4;
            str7 = "mms_uri";
            j3 = j5;
            uri = null;
            String str19 = str5;
            String str20 = str6;
            long j6 = j2;
            lxVar2 = lxVar;
            int i9 = i;
            j = j3;
            str4 = str7;
            if (lxVar2 == null) {
                iA2 = 2;
                uriD = uri;
                str3 = str13;
                str = str11;
                str2 = str12;
                iA = 0;
                Bundle bundle222 = new Bundle();
                bundle222.putInt(str2, iA2);
                bundle222.putInt(str, iA);
                bundle222.putParcelable(str4, uriD);
                bundle222.putLong(str3, j);
                return bundle222;
            }
            aymo aymoVar3 = this.B;
            Uri uri3 = (Uri) aymoVar3.h("notification_uri");
            cmqf cmqfVar = this.T;
            String strL3 = aymoVar3.l("sub_phone_number");
            boolean zY = aymoVar3.y("auto_download");
            long jD2 = aymoVar3.d("received_timestamp");
            cmqfVar.i(jD2 * 1000);
            lxVar2.a.h(j, 142);
            fcyh fcyhVarA2 = eicg.a(this.v);
            i2 = i9;
            str14 = str13;
            str15 = str4;
            str16 = str11;
            str17 = str12;
            embxVar = null;
            axvx axvxVar = new axvx(null, this, uri3, i2, strL3, str19, str20, zY, jD2, lxVar2, j6);
            axvyVar2.b = lxVar2;
            axvyVar2.h = null;
            axvyVar2.i = null;
            axvyVar2.a = i2;
            axvyVar2.c = j;
            i3 = 4;
            axvyVar2.g = 4;
            objA = fdin.a(fcyhVarA2, axvxVar, axvyVar2);
            if (objA == fcylVar) {
                return fcylVar;
            }
            j4 = j;
            lxVar3 = lxVar2;
            chvf chvfVar2 = (chvf) objA;
            iA2 = chvfVar2.c();
            iA = chvfVar2.a();
            uriD = chvfVar2.d();
            ckxh ckxhVar2 = this.V;
            lnVar = lxVar3.b;
            if (((Boolean) ckwu.b.e()).booleanValue()) {
                int i82 = ckxg.a;
                i4 = 0;
                while (true) {
                    if (i4 >= lnVar.a()) {
                    }
                    i4++;
                }
                embxVar2 = embxVar;
                if (embxVar2 != null) {
                }
            }
            j = j4;
            str3 = str14;
            str4 = str15;
            str = str16;
            str2 = str17;
            Bundle bundle2222 = new Bundle();
            bundle2222.putInt(str2, iA2);
            bundle2222.putInt(str, iA);
            bundle2222.putParcelable(str4, uriD);
            bundle2222.putLong(str3, j);
            return bundle2222;
        }
        long j7 = axvyVar2.c;
        i = axvyVar2.a;
        strL = axvyVar2.h;
        String str21 = (String) axvyVar2.b;
        fctl.b(objA);
        str5 = str21;
        j2 = j7;
        str6 = strL;
        axvs axvsVar = (axvs) objA;
        byte[] bArr = axvsVar.a;
        str3 = "message_size";
        str7 = "mms_uri";
        j3 = axvsVar.b;
        if (bArr == null) {
            str = "raw_status";
            str2 = "request_status";
            j = j3;
            iA2 = 2;
            iA = 0;
            str4 = str7;
            uriD = null;
            Bundle bundle22222 = new Bundle();
            bundle22222.putInt(str2, iA2);
            bundle22222.putInt(str, iA);
            bundle22222.putParcelable(str4, uriD);
            bundle22222.putLong(str3, j);
            return bundle22222;
        }
        try {
            str11 = "raw_status";
        } catch (lr e) {
            e = e;
            str8 = "raw_status";
            str9 = "request_status";
            str10 = str3;
        }
        try {
            lh lhVarA = new ls(bArr, this.d.c.a(i).v()).a();
            if (lhVarA == null) {
                cmos.a.n("downloaded pdu could not be parsed (invalid)");
            } else if (lhVarA instanceof lx) {
                lxVar = (lx) lhVarA;
                if (this.o.f()) {
                    str12 = "request_status";
                    str13 = str3;
                    uri = null;
                } else {
                    fcyh fcyhVarA3 = eicg.a(this.v);
                    str12 = "request_status";
                    str13 = str3;
                    uri = null;
                    axvw axvwVar = new axvw(null, this, bArr, lxVar);
                    axvyVar2.b = str5;
                    axvyVar2.h = str6;
                    axvyVar2.i = lxVar;
                    axvyVar2.a = i;
                    axvyVar2.c = j2;
                    axvyVar2.d = j3;
                    axvyVar2.g = 3;
                }
                String str192 = str5;
                String str202 = str6;
                long j62 = j2;
                lxVar2 = lxVar;
                int i92 = i;
                j = j3;
                str4 = str7;
                if (lxVar2 == null) {
                }
            } else {
                cqbd cqbdVarB = cmos.a.b();
                cqbdVarB.I("downloaded pdu not RetrieveConf.");
                cqbdVarB.I(lhVarA.getClass());
                cqbdVarB.r();
            }
            lxVar = null;
            if (this.o.f()) {
            }
            String str1922 = str5;
            String str2022 = str6;
            long j622 = j2;
            lxVar2 = lxVar;
            int i922 = i;
            j = j3;
            str4 = str7;
            if (lxVar2 == null) {
            }
        } catch (lr e2) {
            e = e2;
            str9 = "request_status";
            str10 = str3;
            str8 = str11;
            cqbd cqbdVarE2 = a.e();
            cqbdVarE2.v("Failed to parse retrieveConf.");
            cqbdVarE2.s(e);
            Bundle bundle3 = new Bundle();
            bundle3.putInt(str9, 3);
            bundle3.putInt(str8, 0);
            bundle3.putLong(str10, j3);
            return bundle3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x0033 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:47:0x0025 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v14, types: [dzub] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v2, types: [axwb, fcxy] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v0, types: [axwp] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) {
        ?? axwbVar;
        Throwable th;
        dzub dzubVarD;
        Object objA;
        Throwable th2;
        ?? r1;
        dzub dzubVar;
        ?? r12;
        dzub dzubVar2;
        if (fcxyVar instanceof axwb) {
            axwb axwbVar2 = (axwb) fcxyVar;
            int i = axwbVar2.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                axwbVar2.d = i - Integer.MIN_VALUE;
                axwbVar = axwbVar2;
            } else {
                axwbVar = new axwb(this, fcxyVar);
            }
        }
        Object objH = axwbVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = axwbVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objH);
                dzubVarD = this.ac.d();
                dzubVarD.getClass();
                try {
                    objA = eiiy.a("ProcessDownloadedMmsAction.executeAction");
                    try {
                        axwbVar.e = dzubVarD;
                        axwbVar.a = objA;
                        axwbVar.d = 1;
                        Object objC = c(axwbVar);
                        if (objC != fcylVar) {
                            dzubVar = dzubVarD;
                            objH = objC;
                            axwbVar.e = dzubVar;
                            axwbVar.a = objA;
                            axwbVar.d = 2;
                            objH = h((Bundle) objH, axwbVar);
                            if (objH != fcylVar) {
                            }
                        }
                        return fcylVar;
                    } catch (Throwable th3) {
                        axwbVar = dzubVarD;
                        th2 = th3;
                        r1 = objA;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    a.l("MMS receiving END");
                    this.ac.f(dzubVarD, new dzfh("ProcessDownloadedMmsAsyncAction#executeActionSuspend"), null, dzua.SUCCESS);
                    throw th;
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r1 = axwbVar.a;
                axwbVar = axwbVar.e;
                try {
                    fctl.b(objH);
                    dzubVar2 = axwbVar;
                    r12 = r1;
                    fczl.a(r12, null);
                    a.l("MMS receiving END");
                    this.ac.f(dzubVar2, new dzfh("ProcessDownloadedMmsAsyncAction#executeActionSuspend"), null, dzua.SUCCESS);
                    return objH;
                } catch (Throwable th5) {
                    th2 = th5;
                    try {
                        throw th2;
                    } catch (Throwable th6) {
                        fczl.a(r1, th2);
                        throw th6;
                    }
                }
            }
            objA = axwbVar.a;
            dzubVar = axwbVar.e;
            try {
                fctl.b(objH);
                axwbVar.e = dzubVar;
                axwbVar.a = objA;
                axwbVar.d = 2;
                objH = h((Bundle) objH, axwbVar);
                if (objH != fcylVar) {
                    r12 = objA;
                    dzubVar2 = dzubVar;
                    fczl.a(r12, null);
                    a.l("MMS receiving END");
                    this.ac.f(dzubVar2, new dzfh("ProcessDownloadedMmsAsyncAction#executeActionSuspend"), null, dzua.SUCCESS);
                    return objH;
                }
                return fcylVar;
            } catch (Throwable th7) {
                th2 = th7;
                r1 = objA;
                axwbVar = dzubVar;
                throw th2;
            }
        } catch (Throwable th8) {
            dzub dzubVar3 = axwbVar;
            th = th8;
            dzubVarD = dzubVar3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, int i, fcxy fcxyVar) throws Throwable {
        axwc axwcVar;
        Object objA;
        ekhx ekhxVarB;
        Object obj;
        AtomicBoolean atomicBoolean;
        bojh bojhVarD;
        bojh bojhVar;
        baqv baqvVar;
        Object obj2;
        Object obj3;
        final int i2 = i;
        if (fcxyVar instanceof axwc) {
            axwcVar = (axwc) fcxyVar;
            int i3 = axwcVar.h;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                axwcVar.h = i3 - Integer.MIN_VALUE;
            } else {
                axwcVar = new axwc(this, fcxyVar);
            }
        }
        Object obj4 = axwcVar.f;
        fcyl fcylVar = fcyl.a;
        int i4 = axwcVar.h;
        if (i4 == 0) {
            fctl.b(obj4);
            fcsu fcsuVar = this.ar;
            ayqq ayqqVar = (ayqq) fcsuVar.b();
            Uri uri = Uri.parse(str);
            uri.getClass();
            new Integer(i2);
            objA = ayqqVar.a(uri);
            ayqq ayqqVar2 = (ayqq) fcsuVar.b();
            Uri uri2 = Uri.parse(str);
            uri2.getClass();
            new Integer(i2);
            ekhxVarB = ayqqVar2.b(uri2);
            Object atomicBoolean2 = new AtomicBoolean(false);
            AtomicBoolean atomicBoolean3 = new AtomicBoolean(false);
            ayqw ayqwVar = (ayqw) this.aq.b();
            Uri uri3 = Uri.parse(str);
            uri3.getClass();
            axwcVar.b = objA;
            axwcVar.c = ekhxVarB;
            axwcVar.d = atomicBoolean2;
            axwcVar.e = atomicBoolean3;
            axwcVar.a = i2;
            axwcVar.h = 1;
            Object objA2 = ayqwVar.a(uri3, i2, axwcVar);
            if (objA2 != fcylVar) {
                obj = atomicBoolean2;
                atomicBoolean = atomicBoolean3;
                obj4 = objA2;
            }
            return fcylVar;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            baqv baqvVar2 = (baqv) axwcVar.e;
            obj3 = axwcVar.d;
            bojh bojhVar2 = (bojh) axwcVar.c;
            obj2 = axwcVar.b;
            fctl.b(obj4);
            baqvVar = baqvVar2;
            bojhVar = bojhVar2;
            Boolean bool = (Boolean) obj4;
            boolean zBooleanValue = bool.booleanValue();
            eksl ekslVar = (eksl) b.h();
            ekslVar.X(cqnc.S, "ProcessDownloadedMmsAsyncAction");
            ekslVar.t("Bcm isAllowedByParents: %s", bool);
            return new axvq((ekhx) obj2, bojhVar, baqvVar, zBooleanValue, ((areh) this.an.b()).a() ? ((AtomicBoolean) obj3).get() : false);
        }
        i2 = axwcVar.a;
        AtomicBoolean atomicBoolean4 = (AtomicBoolean) axwcVar.e;
        Object obj5 = axwcVar.d;
        ekhxVarB = (ekhx) axwcVar.c;
        Object obj6 = axwcVar.b;
        fctl.b(obj4);
        obj = obj5;
        atomicBoolean = atomicBoolean4;
        objA = obj6;
        ekhx ekhxVar = ekhxVarB;
        Object obj7 = obj;
        bojh bojhVar3 = (bojh) obj4;
        atomicBoolean.set(bojhVar3 != null);
        if (bojhVar3 == null) {
            final ekhx ekhxVar2 = (ekhx) objA;
            final AtomicBoolean atomicBoolean5 = (AtomicBoolean) obj7;
            bojhVarD = ((avpc) this.w.b()).d(((ekfn) objA).g(), new fcsu() { // from class: axvo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fcsu
                public final Object b() {
                    atomicBoolean5.set(true);
                    return ((cnqt) this.y.b()).g(ekhxVar2, i2);
                }
            });
            ((eksl) b.h()).E("BCM: conversationId: %s, isNew: %b", bojhVarD.C(), atomicBoolean5.get());
        } else {
            bojhVarD = bojhVar3;
        }
        if (bojhVarD == null) {
            throw new IllegalStateException("Required value was null.");
        }
        bakc bakcVar = new bakc();
        bakcVar.b(bojhVarD.C());
        bakcVar.c(((AtomicBoolean) obj7).get());
        baqv baqvVarA = bakcVar.a();
        akbs akbsVar = (akbs) this.ak.b();
        bakd bakdVar = (bakd) baqvVarA;
        ConversationIdType conversationIdType = bakdVar.a;
        List listAo = fcva.ao(ekhxVar);
        boolean z = bakdVar.b;
        axwcVar.b = objA;
        axwcVar.c = bojhVarD;
        axwcVar.d = atomicBoolean;
        axwcVar.e = baqvVarA;
        axwcVar.h = 2;
        Object objD = akbsVar.d(conversationIdType, listAo, z, axwcVar);
        if (objD != fcylVar) {
            bojhVar = bojhVarD;
            baqvVar = baqvVarA;
            obj4 = objD;
            obj2 = objA;
            obj3 = atomicBoolean;
            Boolean bool2 = (Boolean) obj4;
            boolean zBooleanValue2 = bool2.booleanValue();
            eksl ekslVar2 = (eksl) b.h();
            ekslVar2.X(cqnc.S, "ProcessDownloadedMmsAsyncAction");
            ekslVar2.t("Bcm isAllowedByParents: %s", bool2);
            return new axvq((ekhx) obj2, bojhVar, baqvVar, zBooleanValue2, ((areh) this.an.b()).a() ? ((AtomicBoolean) obj3).get() : false);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) {
        axwe axweVar;
        if (fcxyVar instanceof axwe) {
            axweVar = (axwe) fcxyVar;
            int i = axweVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                axweVar.c = i - Integer.MIN_VALUE;
            } else {
                axweVar = new axwe(this, fcxyVar);
            }
        }
        Object objG = axweVar.a;
        Object obj = fcyl.a;
        int i2 = axweVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objG);
                axweVar.c = 1;
                objG = g(axweVar);
                if (objG == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objG);
            }
            return (MessageCoreData) objG;
        } finally {
            a.l("MMS receiving END");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        axwh axwhVar;
        axwp axwpVar;
        if (fcxyVar instanceof axwh) {
            axwhVar = (axwh) fcxyVar;
            int i = axwhVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                axwhVar.c = i - Integer.MIN_VALUE;
            } else {
                axwhVar = new axwh(this, fcxyVar);
            }
        }
        axwh axwhVar2 = axwhVar;
        Object obj = axwhVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = axwhVar2.c;
        if (i2 == 0) {
            fctl.b(obj);
            aymo aymoVar = this.B;
            if (aymoVar.y("send_deferred_resp_status")) {
                a.r("Exception while sending deferred NotifyRespInd");
                return null;
            }
            int iB = aymoVar.b("sub_id", -1);
            axwhVar2.c = 1;
            axwpVar = this;
            if (axwpVar.o(2, 0, null, 0L, iB, axwhVar2) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            axwpVar = this;
        }
        axtl.d(axvr.a(!TextUtils.isEmpty(axwpVar.B.l("cloud_sync_id")), false), axwpVar.A);
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x027d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Bundle bundle, fcxy fcxyVar) throws Throwable {
        axwj axwjVar;
        boolean z;
        boolean z2;
        axwj axwjVar2;
        fcyl fcylVar;
        int i;
        int i2;
        MessageIdType messageIdType;
        Object obj;
        int i3;
        final MessageCoreData messageCoreData;
        fcyl fcylVar2;
        MessageIdType messageIdType2;
        Uri uri;
        int i4;
        int i5;
        MessageCoreData messageCoreData2;
        MessageIdType messageIdType3;
        boolean z3;
        int i6;
        boolean z4;
        ConversationIdType conversationIdTypeB;
        int i7;
        fcyh fcyhVarA;
        axwi axwiVar;
        int i8;
        int i9;
        Object obj2;
        String strN;
        final axwp axwpVar = this;
        if (fcxyVar instanceof axwj) {
            axwjVar = (axwj) fcxyVar;
            int i10 = axwjVar.h;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                axwjVar.h = i10 - Integer.MIN_VALUE;
            } else {
                axwjVar = new axwj(axwpVar, fcxyVar);
            }
        }
        axwj axwjVar3 = axwjVar;
        Object obj3 = axwjVar3.f;
        fcyl fcylVar3 = fcyl.a;
        int i11 = axwjVar3.h;
        if (i11 == 0) {
            fctl.b(obj3);
            if (bundle == null) {
                cqaz.k(axwpVar.B.y("send_deferred_resp_status"));
                return null;
            }
            final int i12 = bundle.getInt("request_status");
            int i13 = bundle.getInt("raw_status");
            Uri uri2 = (Uri) bundle.getParcelable("mms_uri");
            aymo aymoVar = axwpVar.B;
            long j = bundle.getLong("message_size");
            boolean zY = aymoVar.y("auto_download");
            MessageIdType messageIdTypeB = bary.b(aymoVar.l("message_id"));
            int iB = aymoVar.b("sub_id", -1);
            final String strL = aymoVar.l("cloud_sync_id");
            boolean zIsEmpty = TextUtils.isEmpty(strL);
            boolean z5 = !zIsEmpty;
            if (zIsEmpty) {
                z = zY;
                axwjVar3.c = uri2;
                axwjVar3.i = messageIdTypeB;
                axwjVar3.a = i12;
                axwjVar3.e = z;
                axwjVar3.b = iB;
                z2 = true;
                axwjVar3.h = 1;
                axwjVar2 = axwjVar3;
                Object objO = axwpVar.o(i12, i13, uri2, j, iB, axwjVar2);
                fcylVar = fcylVar3;
                if (objO != fcylVar) {
                    i = i12;
                    i2 = iB;
                    messageIdType = messageIdTypeB;
                    obj = uri2;
                    obj3 = objO;
                }
                return fcylVar;
            }
            strL.getClass();
            fcsu fcsuVar = axwpVar.g;
            final String[] strArrB = aymoVar.B("attachments_types");
            final String[] strArrB2 = aymoVar.B("attachments_values");
            final boolean zY2 = aymoVar.y("auto_download");
            baxe baxeVar = (baxe) fcsuVar.b();
            eieu eieuVarK = eiiy.k("MessageDatabaseOperations#readCloudSyncMessage");
            try {
                cqaz.h();
                MessageCoreData messageCoreDataV = baxeVar.v(strL);
                if (messageCoreDataV != null) {
                    ((bbae) baxeVar.f.b()).c(messageCoreDataV, false);
                }
                eieuVarK.close();
                final int iA = axwpVar.B.a("status_if_failed");
                cqce cqceVar = a;
                cqbd cqbdVarC = cqceVar.c();
                cqbdVarC.I("Processed Cloud sync download of message.");
                cqbdVarC.A("cloudSyncId", strL);
                cqbdVarC.A("status", axwpVar.E.d(i12));
                cqbdVarC.r();
                if (messageCoreDataV == null) {
                    cqbd cqbdVarC2 = cqceVar.c();
                    cqbdVarC2.I("Cloud sync message already deleted.");
                    cqbdVarC2.A("cloudSyncId", strL);
                    cqbdVarC2.r();
                    uri = uri2;
                    fcylVar2 = fcylVar3;
                    i3 = iB;
                    messageCoreData = messageCoreDataV;
                    i4 = i12;
                    z = zY;
                    messageIdType2 = messageIdTypeB;
                } else {
                    dqsn dqsnVar = axwpVar.R;
                    final bvdk bvdkVar = bvdk.UNARCHIVED;
                    final ConversationIdType conversationIdTypeA = messageCoreDataV.A();
                    i3 = iB;
                    messageCoreData = messageCoreDataV;
                    z = zY;
                    fcylVar2 = fcylVar3;
                    messageIdType2 = messageIdTypeB;
                    uri = uri2;
                    Runnable runnable = new Runnable() { // from class: axvl
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            MessagePartData messagePartDataC;
                            ConversationIdType conversationIdType = conversationIdTypeA;
                            int i14 = i12;
                            MessageCoreData messageCoreData3 = messageCoreData;
                            axwp axwpVar2 = axwpVar;
                            bvdk bvdkVar2 = bvdkVar;
                            if (i14 != 0) {
                                int i15 = iA;
                                if (i14 == 2) {
                                    i15 = zY2 ? EnergyProfile.EVCONNECTOR_TYPE_OTHER : 106;
                                } else if (i14 == 3) {
                                    i15 = 107;
                                }
                                int i16 = i15;
                                String str = strL;
                                axwpVar2.p.a(null, messageCoreData3.C(), conversationIdType, i16, 0, false, false);
                                aymo aymoVar2 = axwpVar2.B;
                                axwpVar2.f.Z(aymoVar2.a("result_code"), aymoVar2.a("http_status_code"), messageCoreData3.f(), aika.i(null, aymoVar2.l("content_location"), aymoVar2.d("received_timestamp") * 1000, str, messageCoreData3.F()), i16, messageCoreData3.s(), messageCoreData3.A());
                                ((baqi) axwpVar2.j.b()).b(conversationIdType, true, bvdkVar2);
                                return;
                            }
                            String[] strArr = strArrB2;
                            String[] strArr2 = strArrB;
                            int length = strArr2.length;
                            cqaz.l(Integer.valueOf(length));
                            int length2 = strArr.length;
                            cqaz.l(Integer.valueOf(length2));
                            cqaz.a(length, length2);
                            MessageData messageData = (MessageData) messageCoreData3;
                            Iterator it = messageData.i.iterator();
                            while (it.hasNext()) {
                                ((MessagePartCoreData) it.next()).aO(bary.a);
                            }
                            int length3 = strArr.length;
                            for (int i17 = 0; i17 < length3; i17++) {
                                if (le.w(strArr2[i17])) {
                                    messagePartDataC = axwpVar2.q.i(strArr[i17]);
                                } else {
                                    bahv bahvVar = axwpVar2.q;
                                    bahx bahxVarD = bahy.D();
                                    bacm bacmVar = (bacm) bahxVarD;
                                    bacmVar.c = strArr2[i17];
                                    bacmVar.d = Uri.parse(strArr[i17]);
                                    bahxVarD.p(-1);
                                    bahxVarD.i(-1);
                                    bahxVarD.n(elha.UNKNOWN);
                                    messagePartDataC = bahvVar.c(bahxVarD.q());
                                    messagePartDataC.af();
                                }
                                messageCoreData3.aM(messagePartDataC);
                            }
                            messageCoreData3.cf();
                            messageData.j.aq(100);
                            ((baxe) axwpVar2.g.b()).P(messageCoreData3);
                            axwpVar2.f.ai(messageCoreData3, -1, 0L, true, 1);
                            ((baqi) axwpVar2.j.b()).b(conversationIdType, true, bvdkVar2);
                        }
                    };
                    i4 = i12;
                    axwpVar = axwpVar;
                    dqsnVar.d("ProcessDownloadedMmsAsyncAction#processCloudSyncResult", runnable);
                    axwpVar.O.h(conversationIdTypeA);
                }
                i5 = i3;
                messageCoreData2 = messageCoreData;
                axwjVar2 = axwjVar3;
                messageIdType3 = messageIdType2;
                obj = uri;
                z3 = z5;
                fcylVar = fcylVar2;
                z2 = true;
                i6 = i4;
                if (i6 == 0) {
                    if (messageCoreData2 != null || z3) {
                        z4 = z2;
                        i6 = 0;
                        if (z) {
                            MessageCoreData messageCoreDataA = messageCoreData2 == null ? ((baxe) axwpVar.g.b()).A(messageIdType3) : messageCoreData2;
                            if (messageCoreDataA != null) {
                                String strAB = messageCoreDataA.aB();
                                int i14 = bbbd.a;
                                axwpVar.Q.b(messageCoreDataA.A(), ParticipantsTable.b(strAB), messageCoreDataA);
                            }
                        } else if (!z3 || messageCoreData2 != null) {
                            if (messageCoreData2 == null || i6 != 0) {
                                conversationIdTypeB = barn.b(axwpVar.B.l("conversation_id"));
                                i7 = i6;
                            } else {
                                conversationIdTypeB = messageCoreData2.A();
                                i7 = 0;
                            }
                            axwpVar.Q.c(conversationIdTypeB, z4, i7, 1, i5, false);
                        }
                        boolean z6 = z4;
                        int i15 = i5;
                        fcyhVarA = eicg.a(axwpVar.Z);
                        axwiVar = new axwi(null, z3, z6, axwpVar);
                        axwjVar2.c = obj;
                        axwjVar2.i = messageIdType3;
                        axwjVar2.d = messageCoreData2;
                        axwjVar2.a = i15;
                        axwjVar2.b = z6 ? 1 : 0;
                        axwjVar2.h = 2;
                        if (fdin.a(fcyhVarA, axwiVar, axwjVar2) != fcylVar) {
                            i8 = z6 ? 1 : 0;
                            i9 = i15;
                            obj2 = messageCoreData2;
                            Object obj4 = obj2;
                            MessageIdType messageIdType4 = messageIdType3;
                            if (i8 == 0) {
                            }
                            messageIdType4.getClass();
                            long jD = axwpVar.B.d("received_timestamp");
                            if (obj != null) {
                            }
                        }
                        return fcylVar;
                    }
                    i6 = 0;
                }
                z4 = false;
                if (z) {
                }
                boolean z62 = z4;
                int i152 = i5;
                fcyhVarA = eicg.a(axwpVar.Z);
                axwiVar = new axwi(null, z3, z62, axwpVar);
                axwjVar2.c = obj;
                axwjVar2.i = messageIdType3;
                axwjVar2.d = messageCoreData2;
                axwjVar2.a = i152;
                axwjVar2.b = z62 ? 1 : 0;
                axwjVar2.h = 2;
                if (fdin.a(fcyhVarA, axwiVar, axwjVar2) != fcylVar) {
                }
                return fcylVar;
            } finally {
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i8 = axwjVar3.b;
                int i16 = axwjVar3.a;
                Object obj5 = axwjVar3.d;
                messageIdType3 = axwjVar3.i;
                obj = axwjVar3.c;
                fctl.b(obj3);
                i9 = i16;
                obj2 = obj5;
                Object obj42 = obj2;
                MessageIdType messageIdType42 = messageIdType3;
                if (i8 == 0) {
                    axwpVar.O.f();
                }
                messageIdType42.getClass();
                long jD2 = axwpVar.B.d("received_timestamp");
                if (obj != null) {
                    ((eksl) b.j()).q("MMS URI is null, skipping storing receiving attempt");
                    return obj42;
                }
                cmqj cmqjVar = axwpVar.m;
                UUID uuidRandomUUID = UUID.randomUUID();
                cmqi cmqiVarAi = cmqjVar.ai((Uri) obj);
                int i17 = ekgb.d;
                ekfw ekfwVar = new ekfw();
                cmmn cmmnVar = (cmmn) cmqiVarAi;
                u(bvds.FROM, cmmnVar.a, ekfwVar);
                u(bvds.CC, cmmnVar.c, ekfwVar);
                u(bvds.TO, cmmnVar.b, ekfwVar);
                Optional optionalK = ((crny) axwpVar.ag.b()).h(i9).k(false);
                if (optionalK.isPresent() && ((alqm) optionalK.get()).n() != null && (strN = ((alqm) optionalK.get()).n()) != null) {
                    u(bvds.SELF, new ekph(strN), ekfwVar);
                }
                ((baxl) axwpVar.af.b()).c(uuidRandomUUID, messageIdType42, jD2, ekfwVar.g(), bvea.MMS_TELEPHONY, i9);
                return obj42;
            }
            int i18 = axwjVar3.b;
            boolean z7 = axwjVar3.e;
            i = axwjVar3.a;
            MessageIdType messageIdType5 = axwjVar3.i;
            obj = axwjVar3.c;
            fctl.b(obj3);
            i2 = i18;
            messageIdType = messageIdType5;
            axwjVar2 = axwjVar3;
            z2 = true;
            z = z7;
            fcylVar = fcylVar3;
        }
        MessageCoreData messageCoreData3 = (MessageCoreData) obj3;
        if (z && messageCoreData3 == null && i == 2) {
            aymo aymoVar2 = axwpVar.B;
            new ProcessDownloadedMmsAction(axwpVar.Y, axwpVar.ao, messageIdType, aymoVar2.l("transaction_id"), aymoVar2.l("content_location"), i2).z();
        }
        i6 = i;
        messageIdType3 = messageIdType;
        i5 = i2;
        z3 = false;
        messageCoreData2 = messageCoreData3;
        if (i6 == 0) {
        }
        z4 = false;
        if (z) {
        }
        boolean z622 = z4;
        int i1522 = i5;
        fcyhVarA = eicg.a(axwpVar.Z);
        axwiVar = new axwi(null, z3, z622, axwpVar);
        axwjVar2.c = obj;
        axwjVar2.i = messageIdType3;
        axwjVar2.d = messageCoreData2;
        axwjVar2.a = i1522;
        axwjVar2.b = z622 ? 1 : 0;
        axwjVar2.h = 2;
        if (fdin.a(fcyhVarA, axwiVar, axwjVar2) != fcylVar) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v26, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v8, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(int i, final int i2, Uri uri, long j, int i3, fcxy fcxyVar) throws Throwable {
        axwk axwkVar;
        cmny cmnyVar;
        axus axusVar;
        Object obj;
        final cmny cmnyVar2;
        final alqm alqmVar;
        final long j2;
        final int i4 = i;
        final Uri uri2 = uri;
        if (fcxyVar instanceof axwk) {
            axwkVar = (axwk) fcxyVar;
            int i5 = axwkVar.f;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                axwkVar.f = i5 - Integer.MIN_VALUE;
            } else {
                axwkVar = new axwk(this, fcxyVar);
            }
        }
        Object obj2 = axwkVar.d;
        Object obj3 = fcyl.a;
        int i6 = axwkVar.f;
        if (i6 == 0) {
            fctl.b(obj2);
            fcti fctiVarQ = q();
            Object obj4 = fctiVarQ.a;
            ConversationIdType conversationIdType = (ConversationIdType) fctiVarQ.b;
            cqce cqceVar = a;
            cqbd cqbdVarC = cqceVar.c();
            cqbdVarC.I("Processing MMS download of message with BCM");
            cqbdVarC.o((MessageIdType) obj4, conversationIdType);
            cqbdVarC.A("status", this.E.d(i4));
            cqbdVarC.r();
            if (uri2 == null || i4 != 0) {
                cmnyVar = null;
                if (cmnyVar != null) {
                    String str = cmnyVar.a;
                    if (str == null) {
                        cqceVar.n("Can't process MMS downloaded result: MMS URI is null.");
                        return null;
                    }
                    cmqj cmqjVar = this.m;
                    final Optional optionalAh = cmqjVar.ah(null, str);
                    Optional optionalAh2 = cmqjVar.ah(null, str);
                    final fdap fdapVar = new fdap() { // from class: axuy
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj5) {
                            alrj alrjVar = (alrj) this.a.r.b();
                            final Optional optional = optionalAh;
                            return alrjVar.g((alqm) obj5, new ejxr() { // from class: axva
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejxr
                                public final Object get() {
                                    cqce cqceVar2 = axwp.a;
                                    return ((alqm) optional.get()).n();
                                }
                            });
                        }
                    };
                    alqm alqmVar2 = (alqm) optionalAh2.map(new Function() { // from class: axuz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj5) {
                            cqce cqceVar2 = axwp.a;
                            return fdapVar.invoke(obj5);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).orElse(null);
                    if (alqmVar2 != null) {
                        cczv cczvVar = alvx.a;
                        ((Boolean) new alux().get()).booleanValue();
                        if (alqmVar2.p(false) == null) {
                            alqmVar2 = null;
                        }
                        if (alqmVar2 == null) {
                            alqm alqmVarF = ((alrj) this.r.b()).f();
                            cqceVar.r("Downloaded an MMS without sender address; using unknown sender.");
                            alqmVar2 = alqmVarF;
                        }
                        ((bbca) this.i.b()).j(bbbd.h(alqmVar2, null, i3));
                        axwkVar.a = uri2;
                        axwkVar.g = cmnyVar;
                        axwkVar.b = alqmVar2;
                        axwkVar.c = j;
                        axwkVar.f = 1;
                        Object objE = e(str, i3, axwkVar);
                        if (objE == obj3) {
                            return obj3;
                        }
                        obj = objE;
                        cmnyVar2 = cmnyVar;
                        alqmVar = alqmVar2;
                        j2 = j;
                    }
                } else {
                    Object objC = this.R.c("ProcessDownloadedMmsAction#processResult", new ejxr() { // from class: axvn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejxr
                        public final Object get() {
                            return this.a.a(i4, i2, uri2);
                        }
                    });
                    objC.getClass();
                    axusVar = (axus) objC;
                }
            } else {
                ainv ainvVarB = this.J.b("Bugle.Telephony.Delete.MmsNotif.Latency");
                try {
                    cdzz.a(this.c.getContentResolver(), (Uri) this.B.h("notification_uri"), null, null);
                    ainvVarB.c();
                    cmny cmnyVarT = this.m.t(uri2);
                    if (cmnyVarT != null) {
                        cqjy cqjyVar = this.S;
                        if (cqjyVar.p()) {
                            int i7 = cqjyVar.l;
                            cqbd cqbdVarE = cqceVar.e();
                            cqbdVarE.I("Debug menu option enabled to force downloaded MMS to");
                            cqbdVarE.I(avbn.a(i7));
                            cqbdVarE.r();
                            if (true == MessageData.cL(i7)) {
                                cmnyVarT = null;
                            }
                        }
                        cmnyVar = cmnyVarT;
                        i4 = 0;
                        if (cmnyVar != null) {
                        }
                    } else {
                        i4 = 0;
                        cmnyVar = null;
                        if (cmnyVar != null) {
                        }
                    }
                } catch (Throwable th) {
                    ainvVarB.c();
                    throw th;
                }
            }
            s(axusVar);
            return axusVar.e();
        }
        if (i6 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        long j3 = axwkVar.c;
        Object obj5 = axwkVar.b;
        cmny cmnyVar3 = axwkVar.g;
        Object obj6 = axwkVar.a;
        fctl.b(obj2);
        alqmVar = obj5;
        obj = obj2;
        j2 = j3;
        uri2 = obj6;
        cmnyVar2 = cmnyVar3;
        axvq axvqVar = (axvq) obj;
        final ekhx ekhxVar = axvqVar.a;
        bojh bojhVar = axvqVar.b;
        final baqv baqvVar = axvqVar.c;
        final boolean z = axvqVar.d;
        boolean z2 = axvqVar.e;
        t(cmnyVar2);
        final Uri uri3 = uri2;
        Object objC2 = this.R.c("ProcessDownloadedMmsAction#processResult", new ejxr() { // from class: axvm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:18:0x0187  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0189  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0194  */
            @Override // defpackage.ejxr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object get() {
                ConversationIdType conversationIdType2;
                baqv baqvVar2;
                baqv baqvVar3;
                long j4;
                axwp axwpVar = this.a;
                aymo aymoVar = axwpVar.B;
                int iB = aymoVar.b("sub_id", -1);
                String strL = aymoVar.l("participant_id");
                ConversationIdType conversationIdTypeB = barn.b(aymoVar.l("conversation_id"));
                MessageIdType messageIdTypeB = bary.b(aymoVar.l("message_id"));
                Uri uri4 = (Uri) aymoVar.h("content_uri");
                long jD = aymoVar.d("message_logging_id");
                Uri uri5 = (Uri) aymoVar.h("notification_uri");
                bbdl bbdlVar = axwpVar.n;
                cmny cmnyVar4 = cmnyVar2;
                axcy axcyVarF = bbdlVar.f(cmnyVar4.q);
                axcyVarF.getClass();
                brvp brvpVarH = bbbd.h(alqmVar, null, iB);
                ((bbca) axwpVar.i.b()).j(brvpVarH);
                ParticipantsTable.BindData bindDataA = brvpVarH.a();
                String strR = bindDataA.R();
                if (!fdbq.f(strR, strL)) {
                    cqbd cqbdVarB = axwp.a.b();
                    cqbdVarB.I("Downloaded MMS");
                    cqbdVarB.o(messageIdTypeB, conversationIdTypeB);
                    cqbdVarB.I("has different sender");
                    cqbdVarB.f(strR);
                    cqbdVarB.I("than notification sender");
                    cqbdVarB.f(strL);
                    cqbdVarB.r();
                }
                baqv baqvVar4 = baqvVar;
                ((eksl) axwp.b.h()).G("Using BCM for incoming MMS, mmsGroupAlreadyExists=%b, id=%s", !baqvVar4.b(), baqvVar4.a());
                fcti fctiVar = new fcti(Boolean.valueOf(!baqvVar4.b()), baqvVar4);
                boolean zBooleanValue = ((Boolean) fctiVar.a).booleanValue();
                baqv baqvVar5 = (baqv) fctiVar.b;
                ConversationIdType conversationIdTypeA = baqvVar5.a();
                ArrayList arrayList = new ArrayList(((bakt) axwpVar.h.b()).K(conversationIdTypeA));
                byeb byebVar = axwpVar.e;
                ConversationIdType conversationIdTypeA2 = baqvVar5.a();
                if (arrayList.size() <= 1) {
                    conversationIdType2 = conversationIdTypeA;
                    if (!zBooleanValue) {
                        ekrg ekrgVar = byeb.a;
                        ekrw ekrwVarJ = ekrgVar.j();
                        ekrz ekrzVar = eksq.a;
                        ekrwVarJ.X(ekrzVar, "Bugle");
                        baqvVar2 = baqvVar4;
                        baqvVar3 = baqvVar5;
                        j4 = jD;
                        ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/datamodel/tombstones/TombstoneInserter", "insertMmsGroupCreationTombstone", 789, "TombstoneInserter.java")).q("MMS group doesn't exist. Skipping insert of new tombstone.");
                        if (arrayList.size() <= 1) {
                            ekrw ekrwVarJ2 = ekrgVar.j();
                            ekrwVarJ2.X(ekrzVar, "Bugle");
                            ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/datamodel/tombstones/TombstoneInserter", "insertMmsGroupCreationTombstone", 793, "TombstoneInserter.java")).r("Unexpected participant count: %d", arrayList.size());
                        }
                    }
                    boolean z3 = z;
                    bvdk bvdkVarG = ((baxe) axwpVar.g.b()).G(conversationIdType2, bindDataA.T(), ((cpjp) axwpVar.s.b()).e(bindDataA.T()), ekhxVar.size() <= 1);
                    if (baqvVar2.b()) {
                        axwpVar.m(conversationIdType2, z3);
                    }
                    long j5 = j2;
                    Uri uri6 = uri3;
                    uri5.getClass();
                    bindDataA.getClass();
                    return axwpVar.n(baqvVar3, cmnyVar4, axcyVarF, j4, messageIdTypeB, conversationIdTypeB, j5, uri4, uri6, bvdkVarG, bindDataA, z3);
                }
                if (zBooleanValue) {
                    conversationIdType2 = conversationIdTypeA;
                } else {
                    arrayList.add(axcyVarF.a());
                    cogw cogwVar = byebVar.f;
                    Optional optionalEmpty = Optional.empty();
                    long epochMilli = cogwVar.f().toEpochMilli();
                    conversationIdType2 = conversationIdTypeA;
                    byebVar.k(optionalEmpty, conversationIdTypeA2, axcyVarF, bindDataA, arrayList, 204, epochMilli, -1L);
                }
                baqvVar2 = baqvVar4;
                baqvVar3 = baqvVar5;
                j4 = jD;
                boolean z32 = z;
                bvdk bvdkVarG2 = ((baxe) axwpVar.g.b()).G(conversationIdType2, bindDataA.T(), ((cpjp) axwpVar.s.b()).e(bindDataA.T()), ekhxVar.size() <= 1);
                if (baqvVar2.b()) {
                }
                long j52 = j2;
                Uri uri62 = uri3;
                uri5.getClass();
                bindDataA.getClass();
                return axwpVar.n(baqvVar3, cmnyVar4, axcyVarF, j4, messageIdTypeB, conversationIdTypeB, j52, uri4, uri62, bvdkVarG2, bindDataA, z32);
            }
        });
        objC2.getClass();
        axusVar = (axus) objC2;
        long jB = axusVar.b();
        if (jB != -1) {
            this.m.I(cmnyVar2.b, jB);
        }
        if (((areh) this.an.b()).a() && z2) {
            MessageCoreData messageCoreDataE = axusVar.e();
            if (messageCoreDataE == null) {
                ekrd ekrdVarK = a.k();
                ekrdVarK.X(cqnc.s, axusVar.m());
                ekrdVarK.X(cqnc.b, axusVar.h());
                ((ekrd) ekrdVarK.h("com/google/android/apps/messaging/shared/datamodel/action/ProcessDownloadedMmsAsyncAction", "updateTransactionIdForMmsMergedIntoRcsGroup", 1036, "ProcessDownloadedMmsAsyncAction.kt")).q("Can't update transactionId for merged MMS because message data is null");
            } else {
                Uri uriU = messageCoreDataE.u();
                if (uriU == null) {
                    ekrd ekrdVarK2 = a.k();
                    ekrdVarK2.X(cqnc.s, axusVar.m());
                    ekrdVarK2.X(cqnc.b, axusVar.h());
                    ((ekrd) ekrdVarK2.h("com/google/android/apps/messaging/shared/datamodel/action/ProcessDownloadedMmsAsyncAction", "updateTransactionIdForMmsMergedIntoRcsGroup", 1045, "ProcessDownloadedMmsAsyncAction.kt")).q("Can't update transactionId for merged MMS because message uri is null");
                } else {
                    bojh bojhVarR = ((bakt) this.h.b()).r(axusVar.m());
                    if (bojhVarR == null) {
                        ekrd ekrdVarK3 = a.k();
                        ekrdVarK3.X(cqnc.s, axusVar.m());
                        ekrdVarK3.X(cqnc.b, axusVar.h());
                        ((ekrd) ekrdVarK3.h("com/google/android/apps/messaging/shared/datamodel/action/ProcessDownloadedMmsAsyncAction", "updateTransactionIdForMmsMergedIntoRcsGroup", 1057, "ProcessDownloadedMmsAsyncAction.kt")).q("Can't update transactionId for merged MMS because conversation data is null");
                    } else {
                        this.m.R(uriU, chxq.a(messageCoreDataE, bojhVarR.ad(), bojhVarR));
                    }
                }
            }
        }
        s(axusVar);
        return axusVar.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x044d, code lost:
    
        if (r4 != r11) goto L97;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0451 A[PHI: r0 r2 r3 r11
      0x0451: PHI (r0v33 axvu) = (r0v29 axvu), (r0v35 axvu) binds: [B:94:0x0433, B:97:0x044f] A[DONT_GENERATE, DONT_INLINE]
      0x0451: PHI (r2v26 axus) = (r2v22 axus), (r2v28 axus) binds: [B:94:0x0433, B:97:0x044f] A[DONT_GENERATE, DONT_INLINE]
      0x0451: PHI (r3v29 cmny) = (r3v25 cmny), (r3v30 cmny) binds: [B:94:0x0433, B:97:0x044f] A[DONT_GENERATE, DONT_INLINE]
      0x0451: PHI (r11v9 java.lang.Object) = (r11v6 java.lang.Object), (r11v10 java.lang.Object) binds: [B:94:0x0433, B:97:0x044f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0453  */
    /* JADX WARN: Type inference failed for: r9v32, types: [java.lang.Iterable, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(int i, final int i2, final Uri uri, long j, int i3, fcxy fcxyVar) throws Throwable {
        axwl axwlVar;
        cmny cmnyVarT;
        cmny cmnyVar;
        axus axusVar;
        String strP;
        ekhx ekhxVarA;
        long j2;
        Uri uri2;
        cmny cmnyVar2;
        alqm alqmVar;
        cmtz cmtzVar;
        boolean z;
        cmny cmnyVar3;
        axvu axvuVar;
        cmtz cmtzVar2;
        alqm alqmVar2;
        cmny cmnyVar4;
        cmny cmnyVar5;
        long j3;
        Uri uri3;
        cmny cmnyVar6;
        cmtz cmtzVar3;
        alqm alqmVar3;
        axvu axvuVar2;
        axvu axvuVar3;
        String str;
        Uri uri4;
        axvu axvuVar4;
        cmny cmnyVar7;
        Uri uri5;
        cmny cmnyVar8;
        Iterator it;
        Object objB;
        axvu axvuVar5;
        axvu axvuVar6;
        cmtz cmtzVar4;
        final cmny cmnyVar9;
        axvu axvuVar7;
        final alqm alqmVar4;
        final boolean z2;
        final long j4;
        final Uri uri6;
        axus axusVar2;
        axvu axvuVar8;
        axvu axvuVar9;
        cmny cmnyVar10;
        axus axusVar3;
        cmny cmnyVar11;
        long jB;
        final int i4 = i;
        if (fcxyVar instanceof axwl) {
            axwlVar = (axwl) fcxyVar;
            int i5 = axwlVar.j;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                axwlVar.j = i5 - Integer.MIN_VALUE;
            } else {
                axwlVar = new axwl(this, fcxyVar);
            }
        }
        axwl axwlVar2 = axwlVar;
        Object objP = axwlVar2.h;
        Object obj = fcyl.a;
        switch (axwlVar2.j) {
            case 0:
                fctl.b(objP);
                fcti fctiVarQ = q();
                Object obj2 = fctiVarQ.a;
                ConversationIdType conversationIdType = (ConversationIdType) fctiVarQ.b;
                cqce cqceVar = a;
                cqbd cqbdVarC = cqceVar.c();
                cqbdVarC.I("Processed MMS download of message without BCM");
                cqbdVarC.o((MessageIdType) obj2, conversationIdType);
                cqbdVarC.A("status", this.E.d(i4));
                cqbdVarC.r();
                if (i4 == 0) {
                    if (uri != null) {
                        aipo aipoVar = this.J;
                        Context context = this.c;
                        aymo aymoVar = this.B;
                        ainv ainvVarB = aipoVar.b("Bugle.Telephony.Delete.MmsNotif.Latency");
                        cdzz.a(context.getContentResolver(), (Uri) aymoVar.h("notification_uri"), null, null);
                        ainvVarB.c();
                        cmnyVarT = this.m.t(uri);
                    } else {
                        cmnyVarT = null;
                    }
                    i4 = 0;
                } else {
                    cmnyVarT = null;
                }
                cqjy cqjyVar = this.S;
                int i6 = cqjyVar.l;
                if (cqjyVar.p()) {
                    cqbd cqbdVarE = cqceVar.e();
                    cqbdVarE.I("Debug menu option enabled to force downloaded MMS to");
                    cqbdVarE.I(avbn.a(i6));
                    cqbdVarE.r();
                    cmnyVar = MessageData.cL(i6) ? null : cmnyVarT;
                    if (cmnyVar != null) {
                        cmqj cmqjVar = this.m;
                        String str2 = cmnyVar.a;
                        cmtz cmtzVarW = cmqjVar.w(cmmo.b, cmnyVar.i, str2, new Integer(cmnyVar.q));
                        if (str2 == null) {
                            cqceVar.n("Can't process MMS downloaded result: MMS URI is null.");
                            return null;
                        }
                        final String strA = cmqjVar.A(cmtzVarW, str2);
                        new Integer(i3);
                        Optional optionalAh = cmqjVar.ah(cmtzVarW, str2);
                        final fdap fdapVar = new fdap() { // from class: axuu
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj3) {
                                alrj alrjVar = (alrj) this.a.r.b();
                                final String str3 = strA;
                                return alrjVar.g((alqm) obj3, new ejxr() { // from class: axuv
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejxr
                                    public final Object get() {
                                        cqce cqceVar2 = axwp.a;
                                        return str3;
                                    }
                                });
                            }
                        };
                        alqm alqmVarF = (alqm) optionalAh.map(new Function() { // from class: axve
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj3) {
                                cqce cqceVar2 = axwp.a;
                                return fdapVar.invoke(obj3);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }).orElse(null);
                        if (alqmVarF != null) {
                            cczv cczvVar = alvx.a;
                            ((Boolean) new alux().get()).booleanValue();
                            strP = alqmVarF.p(false);
                        } else {
                            strP = null;
                        }
                        if (strP == null) {
                            cqceVar.r("Downloaded an MMS without sender address; using unknown sender.");
                            alqmVarF = ((alrj) this.r.b()).f();
                        }
                        ArrayList arrayList = cmtzVarW.b;
                        if (arrayList.isEmpty()) {
                            cqceVar.r("Received an MMS without recipient list; using 1:1 with sender.");
                            cczv cczvVar2 = alvx.a;
                            ((Boolean) new alux().get()).booleanValue();
                            arrayList.add(((alrj) this.r.b()).u(strA, i3));
                        }
                        int iB = this.B.b("sub_id", -1);
                        brvp brvpVarH = bbbd.h(alqmVarF, null, iB);
                        ((bbca) this.i.b()).j(brvpVarH);
                        boolean zE = ((cpjp) this.s.b()).e(brvpVarH.a().T());
                        cczi ccziVar = avow.a;
                        if (((Boolean) ccziVar.e()).booleanValue()) {
                            ayqq ayqqVar = (ayqq) this.ar.b();
                            Uri uri7 = Uri.parse(str2);
                            uri7.getClass();
                            new Integer(iB);
                            ekhxVarA = ayqqVar.a(uri7);
                        } else {
                            ekhxVarA = ekon.a;
                            ekhxVarA.getClass();
                        }
                        if (((Boolean) ccziVar.e()).booleanValue()) {
                            ekgb ekgbVarG = ekhxVarA.g();
                            ekgbVarG.getClass();
                            axwlVar2.a = uri;
                            axwlVar2.b = cmnyVar;
                            axwlVar2.c = cmnyVar;
                            axwlVar2.d = cmtzVarW;
                            axwlVar2.e = alqmVarF;
                            j2 = j;
                            axwlVar2.f = j2;
                            axwlVar2.g = zE;
                            axwlVar2.j = 1;
                            objP = p(ekgbVarG, axwlVar2);
                            if (objP != obj) {
                                cmtzVar2 = cmtzVarW;
                                uri2 = uri;
                                z = zE;
                                alqmVar2 = alqmVarF;
                                cmnyVar4 = cmnyVar;
                                cmnyVar2 = cmnyVar4;
                                cmnyVar3 = cmnyVar;
                                cmtzVar = cmtzVar2;
                                alqmVar = alqmVar2;
                                axvuVar = (axvu) objP;
                                if (((Boolean) avow.b.e()).booleanValue()) {
                                    ekgb ekgbVarB = ekfv.b(fdey.i(fdey.j(fcva.ax(cmtzVar.b), new fdap() { // from class: axvh
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj3) {
                                            cqce cqceVar2 = axwp.a;
                                            return ((alqm) obj3).n();
                                        }
                                    })));
                                    axwlVar2.a = uri2;
                                    axwlVar2.b = cmnyVar2;
                                    axwlVar2.c = cmnyVar3;
                                    axwlVar2.d = cmtzVar;
                                    axwlVar2.e = alqmVar;
                                    axwlVar2.k = axvuVar;
                                    axwlVar2.f = j2;
                                    axwlVar2.g = z;
                                    axwlVar2.j = 2;
                                    objP = p(ekgbVarB, axwlVar2);
                                    if (objP != obj) {
                                        Uri uri8 = uri2;
                                        cmnyVar5 = cmnyVar2;
                                        j3 = j2;
                                        uri3 = uri8;
                                        axvu axvuVar10 = axvuVar;
                                        axvuVar3 = (axvu) objP;
                                        cmnyVar6 = cmnyVar3;
                                        cmtzVar3 = cmtzVar;
                                        alqmVar3 = alqmVar;
                                        axvuVar2 = axvuVar10;
                                        if (((Boolean) avow.c.e()).booleanValue()) {
                                            cmqj cmqjVar2 = this.m;
                                            Uri uri9 = uri3;
                                            long j5 = cmtzVar3.a;
                                            str = "ProcessDownloadedMmsAction#processResult";
                                            new Integer(cmnyVar5.q);
                                            Optional optionalAf = cmqjVar2.af(j5);
                                            if (optionalAf.isPresent()) {
                                                ekgb ekgbVarB2 = ekfv.b(fdey.i(fdey.j(fcva.ax(optionalAf.get()), new fdap() { // from class: axvi
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.fdap
                                                    public final Object invoke(Object obj3) {
                                                        cqce cqceVar2 = axwp.a;
                                                        return ((alqm) obj3).n();
                                                    }
                                                })));
                                                uri5 = uri9;
                                                axwlVar2.a = uri5;
                                                axwlVar2.b = cmnyVar6;
                                                axwlVar2.c = cmtzVar3;
                                                axwlVar2.d = alqmVar3;
                                                axwlVar2.e = axvuVar2;
                                                axwlVar2.k = axvuVar3;
                                                axwlVar2.f = j3;
                                                axwlVar2.g = z;
                                                axwlVar2.j = 3;
                                                Object objP2 = p(ekgbVarB2, axwlVar2);
                                                if (objP2 != obj) {
                                                    cmnyVar8 = cmnyVar6;
                                                    objP = objP2;
                                                    uri4 = uri5;
                                                    cmnyVar7 = cmnyVar8;
                                                    axvuVar4 = (axvu) objP;
                                                    cmtz cmtzVar5 = cmtzVar3;
                                                    alqm alqmVar5 = alqmVar3;
                                                    axvu axvuVar11 = axvuVar2;
                                                    anvh anvhVar = (anvh) this.ah.b();
                                                    ArrayList arrayList2 = new ArrayList();
                                                    it = cmtzVar5.b.iterator();
                                                    while (it.hasNext()) {
                                                        Iterator it2 = it;
                                                        Object next = it2.next();
                                                        Object obj3 = obj;
                                                        anvh anvhVar2 = anvhVar;
                                                        if (!this.n.j((alqm) next)) {
                                                            arrayList2.add(next);
                                                        }
                                                        it = it2;
                                                        anvhVar = anvhVar2;
                                                        obj = obj3;
                                                    }
                                                    axwlVar2.a = uri4;
                                                    axwlVar2.b = cmnyVar7;
                                                    axwlVar2.c = cmtzVar5;
                                                    axwlVar2.d = alqmVar5;
                                                    axwlVar2.e = axvuVar11;
                                                    axwlVar2.k = axvuVar3;
                                                    axwlVar2.l = axvuVar4;
                                                    axwlVar2.f = j3;
                                                    axwlVar2.g = z;
                                                    axwlVar2.j = 4;
                                                    objB = anvhVar.b(arrayList2, axwlVar2);
                                                    if (objB != obj) {
                                                        axvuVar5 = axvuVar3;
                                                        axvuVar6 = axvuVar4;
                                                        cmtzVar4 = cmtzVar5;
                                                        cmnyVar9 = cmnyVar7;
                                                        axvuVar7 = axvuVar11;
                                                        alqmVar4 = alqmVar5;
                                                        z2 = z;
                                                        j4 = j3;
                                                        uri6 = uri4;
                                                        final boolean zBooleanValue = ((Boolean) objB).booleanValue();
                                                        t(cmnyVar9);
                                                        final cmtz cmtzVar6 = cmtzVar4;
                                                        Object objC = this.R.c(str, new ejxr() { // from class: axvj
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.ejxr
                                                            public final Object get() {
                                                                bvdk bvdkVar;
                                                                long j6;
                                                                axwp axwpVar = this.a;
                                                                aymo aymoVar2 = axwpVar.B;
                                                                int iB2 = aymoVar2.b("sub_id", -1);
                                                                String strL = aymoVar2.l("participant_id");
                                                                ConversationIdType conversationIdTypeB = barn.b(aymoVar2.l("conversation_id"));
                                                                MessageIdType messageIdTypeB = bary.b(aymoVar2.l("message_id"));
                                                                Uri uri10 = (Uri) aymoVar2.h("content_uri");
                                                                long jD = aymoVar2.d("message_logging_id");
                                                                Uri uri11 = (Uri) aymoVar2.h("notification_uri");
                                                                bbdl bbdlVar = axwpVar.n;
                                                                cmny cmnyVar12 = cmnyVar9;
                                                                axcy axcyVarF = bbdlVar.f(cmnyVar12.q);
                                                                axcyVarF.getClass();
                                                                brvp brvpVarH2 = bbbd.h(alqmVar4, null, iB2);
                                                                ((bbca) axwpVar.i.b()).j(brvpVarH2);
                                                                ParticipantsTable.BindData bindDataA = brvpVarH2.a();
                                                                String strR = bindDataA.R();
                                                                if (!fdbq.f(strR, strL)) {
                                                                    cqbd cqbdVarB = axwp.a.b();
                                                                    cqbdVarB.I("Downloaded MMS");
                                                                    cqbdVarB.o(messageIdTypeB, conversationIdTypeB);
                                                                    cqbdVarB.I("has different sender");
                                                                    cqbdVarB.f(strR);
                                                                    cqbdVarB.I("than notification sender");
                                                                    cqbdVarB.f(strL);
                                                                    cqbdVarB.r();
                                                                }
                                                                boolean z3 = z2;
                                                                cmtz cmtzVar7 = cmtzVar6;
                                                                baxe baxeVar = (baxe) axwpVar.g.b();
                                                                String strT = bindDataA.T();
                                                                ArrayList arrayList3 = cmtzVar7.b;
                                                                boolean z4 = arrayList3.size() > 1;
                                                                long j7 = cmtzVar7.a;
                                                                bvdk bvdkVarF = baxeVar.F(j7, strT, z3, z4);
                                                                boolean zAe = ((bakt) axwpVar.h.b()).ae(j7);
                                                                baqv baqvVarB = ((baqy) axwpVar.k.b()).b(cmtzVar7, bvdkVarF, iB2);
                                                                baqvVarB.getClass();
                                                                fcti fctiVar = new fcti(Boolean.valueOf(zAe), baqvVarB);
                                                                boolean zBooleanValue2 = ((Boolean) fctiVar.a).booleanValue();
                                                                Object obj4 = fctiVar.b;
                                                                byeb byebVar = axwpVar.e;
                                                                baqv baqvVar = (baqv) obj4;
                                                                ConversationIdType conversationIdTypeA = baqvVar.a();
                                                                if (cmtzVar7 != null) {
                                                                    bvdkVar = bvdkVarF;
                                                                    if (arrayList3.size() > 1 && !zBooleanValue2) {
                                                                        ArrayList arrayList4 = ((Boolean) avos.a.e()).booleanValue() ? new ArrayList(((bakt) byebVar.d.b()).K(conversationIdTypeA)) : ((bakt) byebVar.d.b()).J(cmtzVar7, iB2);
                                                                        arrayList4.add(axcyVarF.a());
                                                                        byebVar.k(Optional.empty(), conversationIdTypeA, axcyVarF, bindDataA, arrayList4, 204, byebVar.f.f().toEpochMilli(), -1L);
                                                                    }
                                                                    j6 = jD;
                                                                    boolean z5 = zBooleanValue;
                                                                    long j8 = j4;
                                                                    Uri uri12 = uri6;
                                                                    axwpVar.m(baqvVar.a(), z5);
                                                                    uri11.getClass();
                                                                    bindDataA.getClass();
                                                                    return axwpVar.n(baqvVar, cmnyVar12, axcyVarF, j6, messageIdTypeB, conversationIdTypeB, j8, uri10, uri12, bvdkVar, bindDataA, z5);
                                                                }
                                                                bvdkVar = bvdkVarF;
                                                                if (zBooleanValue2) {
                                                                    j6 = jD;
                                                                } else {
                                                                    ekrg ekrgVar = byeb.a;
                                                                    ekrw ekrwVarJ = ekrgVar.j();
                                                                    ekrz ekrzVar = eksq.a;
                                                                    ekrwVarJ.X(ekrzVar, "Bugle");
                                                                    j6 = jD;
                                                                    ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/datamodel/tombstones/TombstoneInserter", "insertMmsGroupCreationTombstone", 750, "TombstoneInserter.java")).q("MMS group creation tombstone could not be created");
                                                                    if (cmtzVar7 == null) {
                                                                        ekrw ekrwVarJ2 = ekrgVar.j();
                                                                        ekrwVarJ2.X(ekrzVar, "Bugle");
                                                                        ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/datamodel/tombstones/TombstoneInserter", "insertMmsGroupCreationTombstone", 752, "TombstoneInserter.java")).q("threadData is null");
                                                                    } else if (arrayList3.size() <= 1) {
                                                                        ekrw ekrwVarJ3 = ekrgVar.j();
                                                                        ekrwVarJ3.X(ekrzVar, "Bugle");
                                                                        ((ekrd) ((ekrd) ekrwVarJ3).h("com/google/android/apps/messaging/shared/datamodel/tombstones/TombstoneInserter", "insertMmsGroupCreationTombstone", 756, "TombstoneInserter.java")).r("Unexpected threadData.recipients size: %d", arrayList3.size());
                                                                    }
                                                                }
                                                                boolean z52 = zBooleanValue;
                                                                long j82 = j4;
                                                                Uri uri122 = uri6;
                                                                axwpVar.m(baqvVar.a(), z52);
                                                                uri11.getClass();
                                                                bindDataA.getClass();
                                                                return axwpVar.n(baqvVar, cmnyVar12, axcyVarF, j6, messageIdTypeB, conversationIdTypeB, j82, uri10, uri122, bvdkVar, bindDataA, z52);
                                                            }
                                                        });
                                                        objC.getClass();
                                                        axusVar2 = (axus) objC;
                                                        if (axvuVar7 == null) {
                                                            emum emumVar = emum.PROCESS_DOWNLOADED_MMS_ACTION_MESSAGE_RECIPIENTS;
                                                            axwlVar2.a = cmnyVar9;
                                                            axwlVar2.b = axusVar2;
                                                            axwlVar2.c = axvuVar5;
                                                            axwlVar2.d = axvuVar6;
                                                            axwlVar2.e = null;
                                                            axwlVar2.k = null;
                                                            axwlVar2.l = null;
                                                            axwlVar2.j = 5;
                                                            objP = axvuVar7.a(axusVar2, emumVar, axwlVar2);
                                                            if (objP != obj) {
                                                                axvuVar8 = axvuVar6;
                                                                axvuVar9 = axvuVar5;
                                                                axvuVar5 = axvuVar9;
                                                                axusVar = axusVar2;
                                                                cmnyVar10 = cmnyVar9;
                                                                if (axvuVar5 != null) {
                                                                    emum emumVar2 = emum.PROCESS_DOWNLOADED_MMS_ACTION_THREAD_DATA_RECIPIENTS;
                                                                    axwlVar2.a = cmnyVar10;
                                                                    axwlVar2.b = axusVar;
                                                                    axwlVar2.c = axvuVar8;
                                                                    axwlVar2.d = null;
                                                                    axwlVar2.e = null;
                                                                    axwlVar2.k = null;
                                                                    axwlVar2.l = null;
                                                                    axwlVar2.j = 6;
                                                                    objP = axvuVar5.a(axusVar, emumVar2, axwlVar2);
                                                                    break;
                                                                } else {
                                                                    if (axvuVar8 != null) {
                                                                        emum emumVar3 = emum.PROCESS_DOWNLOADED_MMS_ACTION_TELEPHONY_MANAGER_ADDRESSES;
                                                                        axwlVar2.a = cmnyVar10;
                                                                        axwlVar2.b = axusVar;
                                                                        axwlVar2.c = null;
                                                                        axwlVar2.d = null;
                                                                        axwlVar2.e = null;
                                                                        axwlVar2.k = null;
                                                                        axwlVar2.l = null;
                                                                        axwlVar2.j = 7;
                                                                        objP = axvuVar8.a(axusVar, emumVar3, axwlVar2);
                                                                        if (objP != obj) {
                                                                            axusVar3 = axusVar;
                                                                            cmnyVar11 = cmnyVar10;
                                                                            cmnyVar10 = cmnyVar11;
                                                                            axusVar = axusVar3;
                                                                        }
                                                                    }
                                                                    jB = axusVar.b();
                                                                    if (jB != -1) {
                                                                        this.m.I(cmnyVar10.b, jB);
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            axvuVar8 = axvuVar6;
                                                            axusVar = axusVar2;
                                                            cmnyVar10 = cmnyVar9;
                                                            if (axvuVar5 != null) {
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                Optional optionalEmpty = Optional.empty();
                                                int i7 = ekgb.d;
                                                ekgb ekgbVar = ekoe.a;
                                                ekgbVar.getClass();
                                                axvuVar4 = new axvu(this, optionalEmpty, ekgbVar);
                                                uri4 = uri9;
                                            }
                                        } else {
                                            str = "ProcessDownloadedMmsAction#processResult";
                                            uri4 = uri3;
                                            axvuVar4 = null;
                                        }
                                        cmnyVar7 = cmnyVar6;
                                        cmtz cmtzVar52 = cmtzVar3;
                                        alqm alqmVar52 = alqmVar3;
                                        axvu axvuVar112 = axvuVar2;
                                        anvh anvhVar3 = (anvh) this.ah.b();
                                        ArrayList arrayList22 = new ArrayList();
                                        it = cmtzVar52.b.iterator();
                                        while (it.hasNext()) {
                                        }
                                        axwlVar2.a = uri4;
                                        axwlVar2.b = cmnyVar7;
                                        axwlVar2.c = cmtzVar52;
                                        axwlVar2.d = alqmVar52;
                                        axwlVar2.e = axvuVar112;
                                        axwlVar2.k = axvuVar3;
                                        axwlVar2.l = axvuVar4;
                                        axwlVar2.f = j3;
                                        axwlVar2.g = z;
                                        axwlVar2.j = 4;
                                        objB = anvhVar3.b(arrayList22, axwlVar2);
                                        if (objB != obj) {
                                        }
                                    }
                                } else {
                                    Uri uri10 = uri2;
                                    cmnyVar5 = cmnyVar2;
                                    j3 = j2;
                                    uri3 = uri10;
                                    cmnyVar6 = cmnyVar3;
                                    cmtzVar3 = cmtzVar;
                                    alqmVar3 = alqmVar;
                                    axvuVar2 = axvuVar;
                                    axvuVar3 = null;
                                    if (((Boolean) avow.c.e()).booleanValue()) {
                                    }
                                    cmnyVar7 = cmnyVar6;
                                    cmtz cmtzVar522 = cmtzVar3;
                                    alqm alqmVar522 = alqmVar3;
                                    axvu axvuVar1122 = axvuVar2;
                                    anvh anvhVar32 = (anvh) this.ah.b();
                                    ArrayList arrayList222 = new ArrayList();
                                    it = cmtzVar522.b.iterator();
                                    while (it.hasNext()) {
                                    }
                                    axwlVar2.a = uri4;
                                    axwlVar2.b = cmnyVar7;
                                    axwlVar2.c = cmtzVar522;
                                    axwlVar2.d = alqmVar522;
                                    axwlVar2.e = axvuVar1122;
                                    axwlVar2.k = axvuVar3;
                                    axwlVar2.l = axvuVar4;
                                    axwlVar2.f = j3;
                                    axwlVar2.g = z;
                                    axwlVar2.j = 4;
                                    objB = anvhVar32.b(arrayList222, axwlVar2);
                                    if (objB != obj) {
                                    }
                                }
                            }
                            return obj;
                        }
                        j2 = j;
                        uri2 = uri;
                        cmnyVar2 = cmnyVar;
                        alqmVar = alqmVarF;
                        cmtzVar = cmtzVarW;
                        z = zE;
                        cmnyVar3 = cmnyVar2;
                        axvuVar = null;
                        if (((Boolean) avow.b.e()).booleanValue()) {
                        }
                    } else {
                        Object objC2 = this.R.c("ProcessDownloadedMmsAction#processResult", new ejxr() { // from class: axvk
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejxr
                            public final Object get() {
                                return this.a.a(i4, i2, uri);
                            }
                        });
                        objC2.getClass();
                        axusVar = (axus) objC2;
                    }
                }
                s(axusVar);
                return axusVar.e();
            case 1:
                z = axwlVar2.g;
                long j6 = axwlVar2.f;
                alqmVar2 = (alqm) axwlVar2.e;
                cmtzVar2 = (cmtz) axwlVar2.d;
                cmnyVar = (cmny) axwlVar2.c;
                cmnyVar4 = (cmny) axwlVar2.b;
                uri2 = (Uri) axwlVar2.a;
                fctl.b(objP);
                j2 = j6;
                cmnyVar2 = cmnyVar4;
                cmnyVar3 = cmnyVar;
                cmtzVar = cmtzVar2;
                alqmVar = alqmVar2;
                axvuVar = (axvu) objP;
                if (((Boolean) avow.b.e()).booleanValue()) {
                }
                break;
            case 2:
                z = axwlVar2.g;
                j3 = axwlVar2.f;
                axvuVar = axwlVar2.k;
                alqmVar = (alqm) axwlVar2.e;
                cmtzVar = (cmtz) axwlVar2.d;
                cmnyVar3 = (cmny) axwlVar2.c;
                cmnyVar5 = (cmny) axwlVar2.b;
                uri3 = (Uri) axwlVar2.a;
                fctl.b(objP);
                axvu axvuVar102 = axvuVar;
                axvuVar3 = (axvu) objP;
                cmnyVar6 = cmnyVar3;
                cmtzVar3 = cmtzVar;
                alqmVar3 = alqmVar;
                axvuVar2 = axvuVar102;
                if (((Boolean) avow.c.e()).booleanValue()) {
                }
                cmnyVar7 = cmnyVar6;
                cmtz cmtzVar5222 = cmtzVar3;
                alqm alqmVar5222 = alqmVar3;
                axvu axvuVar11222 = axvuVar2;
                anvh anvhVar322 = (anvh) this.ah.b();
                ArrayList arrayList2222 = new ArrayList();
                it = cmtzVar5222.b.iterator();
                while (it.hasNext()) {
                }
                axwlVar2.a = uri4;
                axwlVar2.b = cmnyVar7;
                axwlVar2.c = cmtzVar5222;
                axwlVar2.d = alqmVar5222;
                axwlVar2.e = axvuVar11222;
                axwlVar2.k = axvuVar3;
                axwlVar2.l = axvuVar4;
                axwlVar2.f = j3;
                axwlVar2.g = z;
                axwlVar2.j = 4;
                objB = anvhVar322.b(arrayList2222, axwlVar2);
                if (objB != obj) {
                }
                return obj;
            case 3:
                z = axwlVar2.g;
                j3 = axwlVar2.f;
                axvuVar3 = axwlVar2.k;
                axvuVar2 = (axvu) axwlVar2.e;
                alqmVar3 = (alqm) axwlVar2.d;
                cmtzVar3 = (cmtz) axwlVar2.c;
                cmnyVar8 = (cmny) axwlVar2.b;
                uri5 = (Uri) axwlVar2.a;
                fctl.b(objP);
                str = "ProcessDownloadedMmsAction#processResult";
                uri4 = uri5;
                cmnyVar7 = cmnyVar8;
                axvuVar4 = (axvu) objP;
                cmtz cmtzVar52222 = cmtzVar3;
                alqm alqmVar52222 = alqmVar3;
                axvu axvuVar112222 = axvuVar2;
                anvh anvhVar3222 = (anvh) this.ah.b();
                ArrayList arrayList22222 = new ArrayList();
                it = cmtzVar52222.b.iterator();
                while (it.hasNext()) {
                }
                axwlVar2.a = uri4;
                axwlVar2.b = cmnyVar7;
                axwlVar2.c = cmtzVar52222;
                axwlVar2.d = alqmVar52222;
                axwlVar2.e = axvuVar112222;
                axwlVar2.k = axvuVar3;
                axwlVar2.l = axvuVar4;
                axwlVar2.f = j3;
                axwlVar2.g = z;
                axwlVar2.j = 4;
                objB = anvhVar3222.b(arrayList22222, axwlVar2);
                if (objB != obj) {
                }
                return obj;
            case 4:
                boolean z3 = axwlVar2.g;
                long j7 = axwlVar2.f;
                axvu axvuVar12 = axwlVar2.l;
                axvu axvuVar13 = axwlVar2.k;
                axvu axvuVar14 = (axvu) axwlVar2.e;
                alqm alqmVar6 = (alqm) axwlVar2.d;
                cmtzVar4 = (cmtz) axwlVar2.c;
                cmny cmnyVar12 = (cmny) axwlVar2.b;
                Uri uri11 = (Uri) axwlVar2.a;
                fctl.b(objP);
                axvuVar5 = axvuVar13;
                str = "ProcessDownloadedMmsAction#processResult";
                objB = objP;
                axvuVar6 = axvuVar12;
                cmnyVar9 = cmnyVar12;
                j4 = j7;
                axvuVar7 = axvuVar14;
                alqmVar4 = alqmVar6;
                uri6 = uri11;
                z2 = z3;
                final boolean zBooleanValue2 = ((Boolean) objB).booleanValue();
                t(cmnyVar9);
                final cmtz cmtzVar62 = cmtzVar4;
                Object objC3 = this.R.c(str, new ejxr() { // from class: axvj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        bvdk bvdkVar;
                        long j62;
                        axwp axwpVar = this.a;
                        aymo aymoVar2 = axwpVar.B;
                        int iB2 = aymoVar2.b("sub_id", -1);
                        String strL = aymoVar2.l("participant_id");
                        ConversationIdType conversationIdTypeB = barn.b(aymoVar2.l("conversation_id"));
                        MessageIdType messageIdTypeB = bary.b(aymoVar2.l("message_id"));
                        Uri uri102 = (Uri) aymoVar2.h("content_uri");
                        long jD = aymoVar2.d("message_logging_id");
                        Uri uri112 = (Uri) aymoVar2.h("notification_uri");
                        bbdl bbdlVar = axwpVar.n;
                        cmny cmnyVar122 = cmnyVar9;
                        axcy axcyVarF = bbdlVar.f(cmnyVar122.q);
                        axcyVarF.getClass();
                        brvp brvpVarH2 = bbbd.h(alqmVar4, null, iB2);
                        ((bbca) axwpVar.i.b()).j(brvpVarH2);
                        ParticipantsTable.BindData bindDataA = brvpVarH2.a();
                        String strR = bindDataA.R();
                        if (!fdbq.f(strR, strL)) {
                            cqbd cqbdVarB = axwp.a.b();
                            cqbdVarB.I("Downloaded MMS");
                            cqbdVarB.o(messageIdTypeB, conversationIdTypeB);
                            cqbdVarB.I("has different sender");
                            cqbdVarB.f(strR);
                            cqbdVarB.I("than notification sender");
                            cqbdVarB.f(strL);
                            cqbdVarB.r();
                        }
                        boolean z32 = z2;
                        cmtz cmtzVar7 = cmtzVar62;
                        baxe baxeVar = (baxe) axwpVar.g.b();
                        String strT = bindDataA.T();
                        ArrayList arrayList3 = cmtzVar7.b;
                        boolean z4 = arrayList3.size() > 1;
                        long j72 = cmtzVar7.a;
                        bvdk bvdkVarF = baxeVar.F(j72, strT, z32, z4);
                        boolean zAe = ((bakt) axwpVar.h.b()).ae(j72);
                        baqv baqvVarB = ((baqy) axwpVar.k.b()).b(cmtzVar7, bvdkVarF, iB2);
                        baqvVarB.getClass();
                        fcti fctiVar = new fcti(Boolean.valueOf(zAe), baqvVarB);
                        boolean zBooleanValue22 = ((Boolean) fctiVar.a).booleanValue();
                        Object obj4 = fctiVar.b;
                        byeb byebVar = axwpVar.e;
                        baqv baqvVar = (baqv) obj4;
                        ConversationIdType conversationIdTypeA = baqvVar.a();
                        if (cmtzVar7 != null) {
                            bvdkVar = bvdkVarF;
                            if (arrayList3.size() > 1 && !zBooleanValue22) {
                                ArrayList arrayList4 = ((Boolean) avos.a.e()).booleanValue() ? new ArrayList(((bakt) byebVar.d.b()).K(conversationIdTypeA)) : ((bakt) byebVar.d.b()).J(cmtzVar7, iB2);
                                arrayList4.add(axcyVarF.a());
                                byebVar.k(Optional.empty(), conversationIdTypeA, axcyVarF, bindDataA, arrayList4, 204, byebVar.f.f().toEpochMilli(), -1L);
                            }
                            j62 = jD;
                            boolean z52 = zBooleanValue2;
                            long j82 = j4;
                            Uri uri122 = uri6;
                            axwpVar.m(baqvVar.a(), z52);
                            uri112.getClass();
                            bindDataA.getClass();
                            return axwpVar.n(baqvVar, cmnyVar122, axcyVarF, j62, messageIdTypeB, conversationIdTypeB, j82, uri102, uri122, bvdkVar, bindDataA, z52);
                        }
                        bvdkVar = bvdkVarF;
                        if (zBooleanValue22) {
                            j62 = jD;
                        } else {
                            ekrg ekrgVar = byeb.a;
                            ekrw ekrwVarJ = ekrgVar.j();
                            ekrz ekrzVar = eksq.a;
                            ekrwVarJ.X(ekrzVar, "Bugle");
                            j62 = jD;
                            ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/datamodel/tombstones/TombstoneInserter", "insertMmsGroupCreationTombstone", 750, "TombstoneInserter.java")).q("MMS group creation tombstone could not be created");
                            if (cmtzVar7 == null) {
                                ekrw ekrwVarJ2 = ekrgVar.j();
                                ekrwVarJ2.X(ekrzVar, "Bugle");
                                ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/datamodel/tombstones/TombstoneInserter", "insertMmsGroupCreationTombstone", 752, "TombstoneInserter.java")).q("threadData is null");
                            } else if (arrayList3.size() <= 1) {
                                ekrw ekrwVarJ3 = ekrgVar.j();
                                ekrwVarJ3.X(ekrzVar, "Bugle");
                                ((ekrd) ((ekrd) ekrwVarJ3).h("com/google/android/apps/messaging/shared/datamodel/tombstones/TombstoneInserter", "insertMmsGroupCreationTombstone", 756, "TombstoneInserter.java")).r("Unexpected threadData.recipients size: %d", arrayList3.size());
                            }
                        }
                        boolean z522 = zBooleanValue2;
                        long j822 = j4;
                        Uri uri1222 = uri6;
                        axwpVar.m(baqvVar.a(), z522);
                        uri112.getClass();
                        bindDataA.getClass();
                        return axwpVar.n(baqvVar, cmnyVar122, axcyVarF, j62, messageIdTypeB, conversationIdTypeB, j822, uri102, uri1222, bvdkVar, bindDataA, z522);
                    }
                });
                objC3.getClass();
                axusVar2 = (axus) objC3;
                if (axvuVar7 == null) {
                }
                break;
            case 5:
                axvuVar8 = (axvu) axwlVar2.d;
                axvuVar9 = (axvu) axwlVar2.c;
                axusVar2 = (axus) axwlVar2.b;
                cmnyVar9 = (cmny) axwlVar2.a;
                fctl.b(objP);
                axvuVar5 = axvuVar9;
                axusVar = axusVar2;
                cmnyVar10 = cmnyVar9;
                if (axvuVar5 != null) {
                }
                return obj;
            case 6:
                axvuVar8 = (axvu) axwlVar2.c;
                axusVar = (axus) axwlVar2.b;
                cmnyVar10 = (cmny) axwlVar2.a;
                fctl.b(objP);
                if (axvuVar8 != null) {
                }
                jB = axusVar.b();
                if (jB != -1) {
                }
                s(axusVar);
                return axusVar.e();
            case 7:
                axusVar3 = (axus) axwlVar2.b;
                cmnyVar11 = (cmny) axwlVar2.a;
                fctl.b(objP);
                cmnyVar10 = cmnyVar11;
                axusVar = axusVar3;
                jB = axusVar.b();
                if (jB != -1) {
                }
                s(axusVar);
                return axusVar.e();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(Optional optional, fcxy fcxyVar) throws Throwable {
        axwm axwmVar;
        Object obj;
        axwp axwpVar;
        if (fcxyVar instanceof axwm) {
            axwmVar = (axwm) fcxyVar;
            int i = axwmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                axwmVar.c = i - Integer.MIN_VALUE;
            } else {
                axwmVar = new axwm(this, fcxyVar);
            }
        }
        Object obj2 = axwmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = axwmVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj2);
                axwmVar.d = optional;
                axwmVar.e = this;
                axwmVar.c = 1;
                Object objL = l(optional, axwmVar);
                if (objL == fcylVar) {
                    return fcylVar;
                }
                obj = objL;
                axwpVar = this;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                axwp axwpVar2 = axwmVar.e;
                Optional optional2 = axwmVar.d;
                fctl.b(obj2);
                axwpVar = axwpVar2;
                optional = optional2;
                obj = obj2;
            }
            return new axvu(axwpVar, (Optional) obj, (ekgb) optional.get());
        } catch (Throwable th) {
            ((eksl) ((eksl) b.j()).g(th)).q("Unable to perform BCM");
            auvh.h(((cden) this.aa.b()).a(th));
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Optional optional, fcxy fcxyVar) throws Throwable {
        axwo axwoVar;
        if (fcxyVar instanceof axwo) {
            axwoVar = (axwo) fcxyVar;
            int i = axwoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                axwoVar.c = i - Integer.MIN_VALUE;
            } else {
                axwoVar = new axwo(this, fcxyVar);
            }
        }
        Object objA = axwoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = axwoVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.v);
            axwn axwnVar = new axwn(null, optional, this);
            axwoVar.c = 1;
            objA = fdin.a(fcyhVarA, axwnVar, axwoVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(ConversationIdType conversationIdType, boolean z) {
        if (((cdmo) this.al.b()).d()) {
            if (z) {
                return;
            }
        } else if (z) {
            cdmg.c(conversationIdType);
            return;
        }
        cdmg.b(conversationIdType);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final axus n(baqv baqvVar, cmny cmnyVar, axcy axcyVar, long j, final MessageIdType messageIdType, final ConversationIdType conversationIdType, long j2, Uri uri, Uri uri2, final bvdk bvdkVar, ParticipantsTable.BindData bindData, boolean z) {
        long epochMilli;
        cqjy cqjyVar;
        int iA = elow.a(this.B.a("mms_api"));
        fcsu fcsuVar = this.F;
        boolean zF = ((bwwe) fcsuVar.b()).f(baqvVar.a());
        boolean zG = ((bwwe) fcsuVar.b()).g(baqvVar.a());
        cmnyVar.l = zF;
        cmnyVar.m = zG || this.K.a(baqvVar.a()) || !z;
        cqjy cqjyVar2 = this.S;
        int i = cqjyVar2.p() ? cqjyVar2.l : 100;
        axkf axkfVar = this.N;
        boolean zA = axkf.b(bindData.R()).a();
        if (zA) {
            axkfVar.a(bindData.R());
        }
        MessageCoreData messageCoreDataA = this.M.a(cmnyVar, baqvVar.a(), bindData.R(), axcyVar.f(), i, zA ? bvdz.VERIFICATION_UNVERIFIED : bvdz.VERIFICATION_NA, j);
        if (((csme) this.at.b()).b()) {
            ArrayList arrayList = ((MessageData) messageCoreDataA).i;
            bvdq bvdqVar = bvdq.PENDING_VERDICT;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((MessagePartCoreData) it.next()).ax(bvdqVar);
            }
        }
        messageCoreDataA.cf();
        ArrayList arrayList2 = ((MessageData) messageCoreDataA).i;
        Collection.EL.stream(arrayList2).forEach(new Consumer() { // from class: bahg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                ((MessagePartCoreData) obj).ad();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        Collection.EL.stream(arrayList2).forEach(new Consumer() { // from class: bahi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                ((MessagePartCoreData) obj).ae();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        this.T.i(messageCoreDataA.o());
        final MessageCoreData messageCoreDataA2 = ((baxe) this.g.b()).A(messageIdType);
        if (messageCoreDataA2 == null) {
            a.r("Message deleted prior to update");
            this.U.g(messageCoreDataA);
            ((bauh) this.ae.b()).a(messageCoreDataA);
            epochMilli = -1;
            cqjyVar = cqjyVar2;
        } else {
            messageCoreDataA.cc(messageIdType);
            messageCoreDataA.bW(messageCoreDataA2.t());
            epochMilli = this.D.f().toEpochMilli();
            messageCoreDataA.aZ(epochMilli);
            cqjyVar = cqjyVar2;
            if (cqjyVar2.p()) {
                messageCoreDataA.bU(cqjyVar.l);
            }
            Iterator it2 = ((Set) this.ab.b()).iterator();
            while (it2.hasNext()) {
                ((baxz) it2.next()).g(messageCoreDataA);
            }
            this.U.j(conversationIdType, messageCoreDataA);
        }
        long j3 = epochMilli;
        if (!cqjyVar.p()) {
            ajhd ajhdVar = this.f;
            ajhdVar.ai(messageCoreDataA, cmnyVar.q, j2, false, iA);
            ajft ajftVarE = ajhdVar.e();
            if (ajftVarE != null) {
                ajftVarE.b(0, uri, j2, 0L, messageCoreDataA.am());
            }
            r(messageIdType, i);
            Optional optional = this.X;
            final fdap fdapVar = new fdap() { // from class: axuw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    cdzq cdzqVar = (cdzq) obj;
                    cqce cqceVar = axwp.a;
                    cdzqVar.getClass();
                    cdzqVar.c();
                    return fctx.a;
                }
            };
            optional.ifPresent(new Consumer() { // from class: axux
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    cqce cqceVar = axwp.a;
                    fdapVar.invoke(obj);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
        if (!conversationIdType.equals(baqvVar.a()) && !((cdww) this.I.b()).g(conversationIdType)) {
            final baqi baqiVar = (baqi) this.j.b();
            baqiVar.d(new Runnable() { // from class: bapt
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    bojh bojhVarR;
                    cqaz.h();
                    baqi baqiVar2 = baqiVar;
                    ConversationIdType conversationIdType2 = conversationIdType;
                    MessageIdType messageIdType2 = messageIdType;
                    if (messageIdType2.c() || ((bojhVarR = ((bakt) baqiVar2.h.b()).r(conversationIdType2)) != null && bojhVarR.E().equals(messageIdType2))) {
                        baqiVar2.b(conversationIdType2, true, bvdkVar);
                    }
                }
            }, "ConversationMetadataDatabaseOperations#maybeRefreshConversationMetadata", conversationIdType);
        }
        ((baqi) this.j.b()).b(baqvVar.a(), true, bvdkVar);
        this.P.e(baqvVar.a(), true);
        if (messageCoreDataA2 != null) {
            this.R.g(new dqsm() { // from class: axvb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.dqsm
                public final eieu a() {
                    cqce cqceVar = axwp.a;
                    return eiiy.a("ProcessDownloadedMmsAsyncAction.createMmsResultValues.runAfterCommit.spam");
                }
            }, null, new Runnable() { // from class: axvc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    axwp axwpVar = this.a;
                    MessageCoreData messageCoreDataW = ((baxe) axwpVar.g.b()).w(messageCoreDataA2.C());
                    if (messageCoreDataW != null) {
                        ((cscx) axwpVar.l.b()).a(messageCoreDataW, null, null);
                    }
                }
            });
        }
        return axus.l(uri2, this.c, messageIdType, conversationIdType.a(), zF, baqvVar, messageCoreDataA, axcyVar.e(), j3, bindData, z);
    }
}
