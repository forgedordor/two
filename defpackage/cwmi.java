package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.text.format.Formatter;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.apps.messaging.ui.conversation.message.MessageDetails;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwmi {
    private final crny a;
    private final cqjy b;
    private final Context c;
    private final fcsu d;
    private final fcsu e;
    private final cssf f;
    private final cqjk g;
    private final fcsu h;
    private final cwme i;
    private final alrj j;
    private final eygg k;
    private final fcsu l;
    private final fcsu m;
    private final fcsu n;
    private final bwdo o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwmi(Context context, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, cssf cssfVar, crny crnyVar, bwdo bwdoVar, cqjy cqjyVar, cqjk cqjkVar, fcsu fcsuVar4, cwme cwmeVar, alrj alrjVar, eygg eyggVar, fcsu fcsuVar5, fcsu fcsuVar6) {
        this.c = context;
        this.l = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.f = cssfVar;
        this.a = crnyVar;
        this.o = bwdoVar;
        this.b = cqjyVar;
        this.g = cqjkVar;
        this.h = fcsuVar4;
        this.i = cwmeVar;
        this.j = alrjVar;
        this.k = eyggVar;
        this.m = fcsuVar5;
        this.n = fcsuVar6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final List b(bafo bafoVar, String str, boolean z, SelfIdentityId selfIdentityId) {
        ArrayList arrayList = new ArrayList();
        Iterator<ParticipantsTable.BindData> it = bafoVar.iterator();
        while (it.hasNext()) {
            ParticipantsTable.BindData next = it.next();
            if (!TextUtils.equals(next.R(), str) && (!bbdl.k(next) || (next.R().equals(aoet.b(selfIdentityId)) && z))) {
                String strP = this.j.q(next).p(true);
                if (!TextUtils.isEmpty(strP)) {
                    arrayList.add(strP);
                }
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v4, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r12v26, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    private final void c(cwmd cwmdVar, final baea baeaVar, bafo bafoVar, long j, axcy axcyVar) {
        cmny cmnyVarT;
        List list;
        ecem.b();
        cwmdVar.c("\n\n");
        cwmdVar.c("DEBUG");
        cwmdVar.a('\n');
        cwmdVar.c("Message id: ");
        cwmdVar.c(baeaVar.r().b());
        cwmdVar.a('\n');
        cwmdVar.c("Rcs Message id: ");
        cwmdVar.c(baeaVar.t().b);
        cwmdVar.a('\n');
        cwmdVar.c("Xms Transport: ");
        cwmdVar.c(baeaVar.c.N().toString());
        cwmdVar.a('\n');
        cwmdVar.c("Web id: ");
        cwmdVar.c(baeaVar.I());
        cwmdVar.a('\n');
        cwmdVar.c("Cms id: ");
        cwmdVar.c(baeaVar.c.U());
        cwmdVar.a('\n');
        cwmdVar.c("CMS lifecycle: ");
        cwmdVar.c(baeaVar.c.P().toString());
        for (MessagePartCoreData messagePartCoreData : baeaVar.g) {
            cwmdVar.a('\n');
            cwmdVar.c("CMS Full size blob ID: ");
            cwmdVar.c(messagePartCoreData.P());
            cwmdVar.a('\n');
            cwmdVar.c("CMS Compressed blob ID: ");
            cwmdVar.c(messagePartCoreData.O());
        }
        cwmdVar.a('\n');
        cwmdVar.c("Status: ");
        cwmdVar.c(avbn.a(baeaVar.e()));
        cwmdVar.c(" (");
        cwmdVar.b(baeaVar.e());
        cwmdVar.c(")");
        cwmdVar.a('\n');
        cwmdVar.c("Result code: ");
        cwmdVar.b(baeaVar.c.p());
        cwmdVar.a('\n');
        cwmdVar.c("Error code: ");
        cwmdVar.b(baeaVar.d());
        cwmdVar.a('\n');
        cwmdVar.c("Content type: ");
        cwmdVar.c((String) Collection.EL.stream(baeaVar.g).map(new Function() { // from class: cwmh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String strR = ((MessagePartCoreData) obj).R();
                return strR == null ? "" : strR;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(Collectors.joining(",")));
        int iC = baeaVar.c();
        cwmdVar.a('\n');
        cwmdVar.c("Status code: ");
        cwmdVar.b(iC);
        String strX = baeaVar.c.X();
        if (!TextUtils.isEmpty(strX)) {
            cwmdVar.a('\n');
            cwmdVar.c("Error: ");
            cwmdVar.c(strX);
        }
        String strF = baeaVar.F();
        cwmdVar.a('\n');
        cwmdVar.c("Telephony uri: ");
        cwmdVar.c(strF);
        ConversationIdType conversationIdTypeQ = baeaVar.q();
        if (conversationIdTypeQ.b()) {
            return;
        }
        cwmdVar.a('\n');
        cwmdVar.c("Conversation id: ");
        cwmdVar.c(conversationIdTypeQ.a());
        cwmdVar.a('\n');
        cwmdVar.c("Conversation participants: [");
        Iterator<ParticipantsTable.BindData> it = bafoVar.iterator();
        while (it.hasNext()) {
            ParticipantsTable.BindData next = it.next();
            if (!bbdl.k(next)) {
                cwmdVar.a(' ');
                cwmdVar.c(this.j.t(next).p(true));
            }
        }
        cwmdVar.c(" ]");
        cwmdVar.a('\n');
        cwmdVar.c("RCS Session id: ");
        cwmdVar.b(j);
        cwmdVar.a('\n');
        cwmdVar.a('\n');
        cwmdVar.c("RCS MSISDNs: [");
        Stream map = Collection.EL.stream(((cozg) this.l.b()).e()).map(new Function() { // from class: cwmg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((aubq) obj).d;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        int i = ekgb.d;
        cwmdVar.c(cwmf.a(", ", (ekgb) map.collect(ekcv.a)));
        cwmdVar.c("]");
        cwmdVar.a('\n');
        cwmdVar.a('\n');
        cwmdVar.c("RCS Group Id: ");
        cwmdVar.c(ejwk.b(baeaVar.y()));
        cwmdVar.a('\n');
        cwmdVar.a('\n');
        cwmdVar.c("Self participant number: ");
        bsbo bsboVarE = ParticipantsTable.e();
        bsboVarE.A("getSelfParticipantSendDestination");
        bsboVarE.h(new Function() { // from class: badw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bsbx bsbxVar = (bsbx) obj;
                bsbxVar.k(ejwk.b(aoet.b(baeaVar.p())));
                return bsbxVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        brzj brzjVar = (brzj) bsboVarE.b().q(ParticipantsTable.c.g);
        try {
            ekgb ekgbVarM = brzjVar.m();
            brzjVar.close();
            cwmdVar.c(((ekoe) ekgbVarM).c != 1 ? "" : (String) ekgbVarM.get(0));
            cwmdVar.a('\n');
            cnqj cnqjVarA = ((bxjh) this.d.b()).a(conversationIdTypeQ);
            cwmdVar.a('\n');
            cwmdVar.c("BCM: ".concat(String.valueOf(String.valueOf(avos.a.e()))));
            cwmdVar.a('\n');
            cwmdVar.c("Conversation telephony thread id: ");
            cwmdVar.c(cnqjVarA.toString());
            if (!baeaVar.ac()) {
                cmnyVarT = null;
            } else {
                if (strF == null || (cmnyVarT = ((cmqj) this.e.b()).t(Uri.parse(strF))) == null) {
                    return;
                }
                long j2 = cmnyVarT.i;
                cwmdVar.a('\n');
                cwmdVar.c("Telephony thread id: ");
                cwmdVar.b(j2);
                String str = cmnyVarT.n;
                cwmdVar.a('\n');
                cwmdVar.c("Content location URL: ");
                cwmdVar.c(str);
            }
            fcsu fcsuVar = this.e;
            String strD = ((cmqj) fcsuVar.b()).D(cnqjVarA);
            if (strD != null) {
                cwmdVar.a('\n');
                cwmdVar.c("Thread recipient ids: ");
                cwmdVar.c(strD);
                cwmdVar.a('\n');
                cwmdVar.c("Group canonical address: ");
                cwmdVar.c(baeaVar.y() != null ? ejwk.b(((csrx) this.m.b()).c(ejwk.b(((cmqj) fcsuVar.b()).z(Long.parseLong(strD))))) : "");
            }
            String strF2 = cmnyVarT != null ? cmnyVarT.a : baeaVar.F();
            if (strF2 != null) {
                cmtz cmtzVarX = ((cmqj) fcsuVar.b()).x(cmmo.a, cnqjVarA, strF2, Integer.valueOf(axcyVar.e()));
                cwmdVar.a('\n');
                cwmdVar.c("Thread recipients: ");
                cwmdVar.c(cmtzVarX.b.toString());
                if (cmnyVarT != null) {
                    String strA = ((cmqj) fcsuVar.b()).A(cmtzVarX, strF2);
                    if (true == TextUtils.isEmpty(strA)) {
                        strA = "ʼUNKNOWN_SENDER!ʼ";
                    }
                    cwmdVar.a('\n');
                    cwmdVar.c("Sender: ");
                    cwmdVar.d(strA);
                }
                cwmdVar.a('\n');
                cwmdVar.c("Logging id: ");
                cwmdVar.b(baeaVar.l());
            }
            if (baeaVar.Z()) {
                fcsu fcsuVar2 = this.n;
                Map mapB = ((baxl) fcsuVar2.b()).b(baeaVar.r());
                if (!mapB.keySet().isEmpty()) {
                    cwmdVar.a('\n');
                    cwmdVar.a('\n');
                    cwmdVar.c("-- Received Message Info --");
                    cwmdVar.a('\n');
                }
                for (bvds bvdsVar : bvds.values()) {
                    if (mapB.containsKey(bvdsVar) && (list = (List) mapB.get(bvdsVar)) != null && !list.isEmpty() && !((String) list.get(0)).isEmpty()) {
                        cwmdVar.c(bvdsVar.name());
                        cwmdVar.c(": ");
                        cwmdVar.c(cwmf.a(",", list));
                        cwmdVar.a('\n');
                    }
                }
                ekgb ekgbVarA = ((baxl) fcsuVar2.b()).a(baeaVar.r());
                if (ekgbVarA.isEmpty()) {
                    return;
                }
                baxj baxjVar = (baxj) ekgbVarA.get(0);
                cwmdVar.c("TRANSPORT_PROTOCOL: ");
                cwmdVar.c(baxjVar.a().name());
                cwmdVar.a('\n');
                String strS = this.a.h(axcyVar.e()).s();
                ekqg ekqgVarListIterator = baxjVar.b().keySet().listIterator();
                while (ekqgVarListIterator.hasNext()) {
                    String str2 = (String) ekqgVarListIterator.next();
                    String str3 = (String) baxjVar.b().get(str2);
                    if (str3 != null && !str3.isEmpty() && !ejuf.e(strS, str3) && !ejuf.e("auto", str3)) {
                        cwmdVar.c(String.valueOf(str2).concat(": "));
                        cwmdVar.c((String) baxjVar.b().get(str2));
                        cwmdVar.a('\n');
                    }
                }
            }
        } catch (Throwable th) {
            try {
                brzjVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0032 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void d(Resources resources, cwmd cwmdVar, baea baeaVar, bafo bafoVar) {
        cwmi cwmiVar;
        Resources resources2;
        cwmd cwmdVar2;
        long j;
        if (baeaVar.Z() || baeaVar.am()) {
            cwmiVar = this;
            resources2 = resources;
            cwmdVar2 = cwmdVar;
            cwmiVar.f(resources2, cwmdVar2, R.string.sent_label, baeaVar.i());
        } else {
            cwmiVar = this;
            resources2 = resources;
            cwmdVar2 = cwmdVar;
        }
        if (baeaVar.Z()) {
            cwmiVar.f(resources2, cwmdVar2, R.string.received_label, baeaVar.h());
            return;
        }
        for (badz badzVar : baeaVar.h) {
            String str = badzVar.a;
            ParticipantsTable.BindData bindDataB = bafoVar.b(str);
            if (bindDataB == null) {
                cqca.f("Bugle", "Participant id: " + str + " has a report for message " + String.valueOf(baeaVar.r()) + " but isn't in the conversation");
            } else {
                String strA = ((bbcc) cwmiVar.h.b()).a(bindDataB, false);
                Optional optional = badzVar.d;
                if (optional.isPresent()) {
                    long j2 = badzVar.b;
                    boolean z = j2 == 0 || ((Instant) optional.get()).isAfter(Instant.ofEpochMilli(j2));
                    long j3 = badzVar.b;
                    if (j3 == 0) {
                        if (z) {
                            String string = cwmiVar.g.b(((Instant) optional.get()).toEpochMilli()).toString();
                            cwmdVar2.a('\n');
                            cwmdVar2.c(resources2.getString(R.string.report_person_ftd, strA, string));
                        } else {
                            cwmdVar2.a('\n');
                            cwmdVar2.c(resources2.getString(R.string.report_person_sent, strA));
                        }
                        j = badzVar.c;
                        if (j == 0) {
                            String string2 = cwmiVar.g.b(j).toString();
                            cwmdVar2.a('\n');
                            cwmdVar2.c(resources2.getString(R.string.report_person_read, strA, string2));
                        }
                    } else {
                        String string3 = cwmiVar.g.b(j3).toString();
                        cwmdVar2.a('\n');
                        cwmdVar2.c(resources2.getString(R.string.report_person_delivered, strA, string3));
                        if (z) {
                        }
                        j = badzVar.c;
                        if (j == 0) {
                        }
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e(Resources resources, axcy axcyVar, cwmd cwmdVar) {
        if (this.a.a() < 2) {
            return;
        }
        cwmdVar.a('\n');
        StringBuilder sb = new StringBuilder();
        sb.append(resources.getString(R.string.sim_label));
        String strG = axcyVar.g();
        if (TextUtils.isEmpty(strG)) {
            sb.append(resources.getString(R.string.sim_slot_identifier, Integer.valueOf(axcyVar.c())));
        } else {
            sb.append(strG);
        }
        cssf cssfVar = this.f;
        String string = sb.toString();
        lbq lbqVar = lbu.b;
        if (cssfVar.e() && !TextUtils.isEmpty(string)) {
            lbo lboVarA = lbo.a();
            if (string.contains(":")) {
                String[] strArrSplit = string.split(":");
                for (int i = 0; i < strArrSplit.length; i++) {
                    strArrSplit[i] = lboVarA.c(strArrSplit[i], lbqVar);
                }
                string = new ejwc(":").f(strArrSplit);
            } else {
                string = lboVarA.c(string, lbqVar);
            }
        }
        cwmdVar.c(string);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f(Resources resources, cwmd cwmdVar, int i, long j) {
        if (j != 0) {
            cwmdVar.a('\n');
            cwmdVar.c(resources.getString(i));
            cwmdVar.c(this.g.b(j).toString());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c6 A[PHI: r12
      0x00c6: PHI (r12v2 cwmd) = (r12v1 cwmd), (r12v5 cwmd) binds: [B:70:0x021d, B:23:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r9v19, types: [alqm, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MessageDetails a(baea baeaVar, bafo bafoVar, axcy axcyVar, long j) throws Resources.NotFoundException {
        cwmd cwmdVarA;
        cwmd cwmdVar;
        int i = 0;
        if (baeaVar.ap()) {
            Context context = this.c;
            cwme cwmeVar = this.i;
            Resources resources = context.getResources();
            cwmdVarA = cwmeVar.a(baeaVar.r());
            cwmdVarA.c(resources.getString(R.string.message_type_label));
            cwmdVarA.c(resources.getString(R.string.text_message));
            String strP = baeaVar.Z() ? baeaVar.o().p(true) : axcyVar.b().isPresent() ? axcyVar.b().get().F().a : null;
            if (!TextUtils.isEmpty(strP)) {
                cwmdVarA.a('\n');
                cwmdVarA.c(resources.getString(R.string.from_label));
                cwmdVarA.d(strP);
            }
            List listB = b(bafoVar, baeaVar.x(), baeaVar.Z(), baeaVar.p());
            if (!listB.isEmpty()) {
                cwmdVarA.a('\n');
                cwmdVarA.c(resources.getString(R.string.to_address_label));
                while (i < listB.size()) {
                    if (i > 0) {
                        cwmdVarA.c(", ");
                    }
                    cwmdVarA.d((String) listB.get(i));
                    i++;
                }
            }
            e(resources, axcyVar, cwmdVarA);
            d(resources, cwmdVarA, baeaVar, bafoVar);
            if (this.b.q()) {
                cwmdVar = cwmdVarA;
                c(cwmdVar, baeaVar, bafoVar, -1L, axcyVar);
            } else {
                cwmdVar = cwmdVarA;
            }
        } else {
            Context context2 = this.c;
            cwme cwmeVar2 = this.i;
            Resources resources2 = context2.getResources();
            cwmdVarA = cwmeVar2.a(baeaVar.r());
            cwmdVarA.c(resources2.getString(R.string.message_type_label));
            if (baeaVar.ah()) {
                bwdo bwdoVar = this.o;
                boolean zX = baeaVar.X();
                String string = resources2.getString(R.string.rcs_message);
                if (zX && bwbt.e()) {
                    string = bwdoVar.a.getString(R.string.encrypted_rcs_message);
                }
                cwmdVarA.c(string);
            } else {
                cwmdVarA.c(resources2.getString(R.string.multimedia_message));
            }
            String strP2 = baeaVar.o().p(true);
            cwmdVarA.a('\n');
            cwmdVarA.c(resources2.getString(R.string.from_label));
            if (TextUtils.isEmpty(strP2)) {
                cwmdVarA.c(resources2.getString(R.string.hidden_sender_address));
            } else {
                cwmdVarA.d(strP2);
            }
            List listB2 = b(bafoVar, baeaVar.x(), baeaVar.Z(), baeaVar.p());
            if (!listB2.isEmpty()) {
                cwmdVarA.a('\n');
                cwmdVarA.c(resources2.getString(R.string.to_address_label));
                while (i < listB2.size()) {
                    if (i > 0) {
                        cwmdVarA.c(", ");
                    }
                    cwmdVarA.d((String) listB2.get(i));
                    i++;
                }
            }
            if (baeaVar.ac()) {
                cwmdVarA.a('\n');
                cwmdVarA.c(resources2.getString(R.string.subject_label));
                if (!TextUtils.isEmpty(((cmvy) this.k.b()).c(resources2, baeaVar.w()))) {
                    cwmdVarA.c(baeaVar.w());
                }
            }
            cwmdVarA.a('\n');
            cwmdVarA.c(resources2.getString(R.string.priority_label));
            int iR = baeaVar.c.r();
            cwmdVarA.c(iR != 128 ? iR != 130 ? resources2.getString(R.string.priority_normal) : resources2.getString(R.string.priority_high) : resources2.getString(R.string.priority_low));
            if (baeaVar.j() > 0 && (!baeaVar.Z() || baeaVar.U())) {
                cwmdVarA.a('\n');
                cwmdVarA.c(resources2.getString(R.string.message_size_label));
                cwmdVarA.c(Formatter.formatFileSize(context2, baeaVar.j()));
            }
            e(resources2, axcyVar, cwmdVarA);
            d(resources2, cwmdVarA, baeaVar, bafoVar);
            if (this.b.q() || ((Boolean) cwkl.a.e()).booleanValue()) {
                cwmdVar = cwmdVarA;
                c(cwmdVar, baeaVar, bafoVar, j, axcyVar);
            }
        }
        cwmd cwmdVar2 = cwmdVar;
        return new MessageDetails(cwmdVar2.a, cwmdVar2.b.toString(), cwmdVar2.c);
    }
}
