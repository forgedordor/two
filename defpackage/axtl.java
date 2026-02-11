package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityIdImpl;
import com.google.android.apps.messaging.shared.datamodel.action.ProcessDownloadedMmsAction;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.data.MessageData;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.rcs.client.messaging.data.ContentType;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Map;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class axtl {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor");
    private static final Object f = new Object();
    private final Map A;
    private final aujz B;
    private final axth C;
    private final fcsu D;
    private final fcsu E;
    private final fcsu F;
    private final fcsu G;
    private final fcsu H;
    private final fcsu I;
    private final fcsu J;
    private final fcsu K;
    private final fcsu L;
    private final fcsu M;
    private final ayrm N;
    private final int O;
    private final Duration P;
    private final Action Q;
    private final cldb R;
    private final cazg S;
    private final List T = new ArrayList();
    private final List U = new ArrayList();
    private final List V = new ArrayList();
    private final List W = new ArrayList();
    private final List X = new ArrayList();
    private final Set Y = new HashSet();
    private final Set Z = new HashSet();
    private final Set aa = new HashSet();
    private final Set ab = new HashSet();
    private final Set ac = new HashSet();
    private final boolean[] ad = new boolean[8];
    private final boolean[] ae = new boolean[8];
    private final Boolean[] af = new Boolean[8];
    private boolean ag;
    public final cjpo b;
    public final cmxr c;
    public final eosc d;
    public final String e;
    private final ayqj g;
    private final cogw h;
    private final fcsu i;
    private final cqbm j;
    private final fcsu k;
    private final ajhd l;
    private final axxy m;
    private final ayqd n;
    private final ayqx o;
    private final axsj p;
    private final bveg q;
    private final fcsu r;
    private final Optional s;
    private final aypv t;
    private final bydb u;
    private final fcsu v;
    private final fcsu w;
    private final axtk x;
    private final fcsu y;
    private final ckfo z;

    /* compiled from: PG */
    public interface a {
        axtn aL();

        axxy aM();

        crmx cO();

        cogw y();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public axtl(fcsu fcsuVar, fcsu fcsuVar2, ayqj ayqjVar, cogw cogwVar, fcsu fcsuVar3, cqbm cqbmVar, fcsu fcsuVar4, ajhd ajhdVar, axxy axxyVar, ayqd ayqdVar, ayqx ayqxVar, axsj axsjVar, bveg bvegVar, aypv aypvVar, ayrm ayrmVar, Optional optional, cjpo cjpoVar, bydb bydbVar, fcsu fcsuVar5, fcsu fcsuVar6, axtk axtkVar, fcsu fcsuVar7, cmxr cmxrVar, eosc eoscVar, int i, Duration duration, Action action, cldb cldbVar, cazg cazgVar, String str, ckfo ckfoVar, Map map, aujz aujzVar, axth axthVar, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, fcsu fcsuVar16) {
        this.r = fcsuVar;
        this.G = fcsuVar2;
        this.g = ayqjVar;
        this.h = cogwVar;
        this.i = fcsuVar3;
        this.j = cqbmVar;
        this.k = fcsuVar4;
        this.l = ajhdVar;
        this.m = axxyVar;
        this.n = ayqdVar;
        this.o = ayqxVar;
        this.p = axsjVar;
        this.q = bvegVar;
        this.t = aypvVar;
        this.N = ayrmVar;
        this.s = optional;
        this.b = cjpoVar;
        this.u = bydbVar;
        this.v = fcsuVar5;
        this.w = fcsuVar6;
        this.x = axtkVar;
        this.y = fcsuVar7;
        this.c = cmxrVar;
        this.d = eoscVar;
        this.O = i;
        this.P = duration;
        this.Q = action;
        this.R = cldbVar;
        this.S = cazgVar;
        this.e = str;
        this.H = fcsuVar11;
        this.I = fcsuVar12;
        this.K = fcsuVar15;
        for (int i2 = 0; i2 < 8; i2++) {
            this.ad[i2] = false;
            this.ae[i2] = false;
            this.af[i2] = false;
        }
        this.ag = false;
        this.z = ckfoVar;
        this.A = map;
        this.B = aujzVar;
        this.C = axthVar;
        this.D = fcsuVar8;
        this.E = fcsuVar9;
        this.F = fcsuVar10;
        this.J = fcsuVar13;
        this.M = fcsuVar14;
        this.L = fcsuVar16;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static brdr b() {
        int i = ekgb.d;
        ekfw ekfwVar = new ekfw();
        ekfwVar.h(5);
        ekfwVar.h(6);
        ekfwVar.h(4);
        ekfwVar.h(7);
        ekfwVar.h(10);
        ekfwVar.h(105);
        ekfwVar.h(103);
        ekfwVar.h(104);
        ekfwVar.h(102);
        ekfwVar.h(115);
        brdr brdrVarD = MessagesTable.d();
        brdrVarD.A("+buildPendingMessagesQuery");
        brec brecVar = new brec();
        brecVar.ah(ekfwVar.g());
        brdrVarD.g(brecVar);
        brdrVarD.d(new brdo(MessagesTable.c.i, true));
        return brdrVarD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(int i, Action action) {
        e(i, Duration.ZERO, action);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void e(int i, Duration duration, Action action) throws Throwable {
        ejwl.b(true, "ProcessPendingMessagesAction: empty processing action");
        a aVar = (a) cqtf.a(a.class);
        if (!aVar.cO().G()) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleDataModel");
            ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "processPendingMessagesFromAction", 273, "PendingMessagesProcessor.java")).q("PendingMessagesProcessor: skipped - not default SMS app");
            return;
        }
        long epochMilli = aVar.y().f().toEpochMilli();
        if (aVar.aM().d(i, epochMilli)) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleDataModel");
            ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "processPendingMessagesFromAction", 284, "PendingMessagesProcessor.java")).q("PendingMessagesProcessor: skipped - too frequent");
            return;
        }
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
        duration.getClass();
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
        new axtl(axtnVarAL.K, fcsuVar, ayqjVar, cogwVar, fcsuVar2, cqbmVar, fcsuVar3, ajhdVar, axxyVar, ayqdVar, ayqxVar, axsjVar, bvegVar, aypvVar, ayrmVar, optional, cjpoVar, bydbVar, fcsuVar4, fcsuVar5, axtkVar, fcsuVar6, cmxrVar, eoscVar, i, duration, action, null, null, action.getClass().getSimpleName(), ckfoVar, map, aujzVar, axthVar, fcsuVar7, fcsuVar8, fcsuVar9, fcsuVar12, fcsuVar13, fcsuVar10, fcsuVar11, fcsuVar14, axtnVarAL.L).c();
        axxy.d = epochMilli;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f(MessageCoreData messageCoreData, List list) {
        cqaz.l(messageCoreData);
        if (((Boolean) cgwx.a.e()).booleanValue()) {
            ((bbae) this.w.b()).c(messageCoreData, false);
            list.add(messageCoreData);
            return;
        }
        cqaz.l(list);
        MessageCoreData messageCoreDataW = ((baxe) this.v.b()).w(messageCoreData.C());
        if (messageCoreDataW != null) {
            list.add(messageCoreDataW);
            return;
        }
        ekrw ekrwVarJ = a.j();
        ekrwVarJ.X(eksq.a, "BugleDataModel");
        ekrd ekrdVar = (ekrd) ekrwVarJ;
        ekrdVar.X(cqnc.b, messageCoreData.C());
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "addFullMessage", 1794, "PendingMessagesProcessor.java")).q("PendingMessageProcessor: failed to read message");
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0446 A[Catch: all -> 0x0998, TryCatch #5 {all -> 0x0998, blocks: (B:71:0x01b4, B:210:0x078d, B:213:0x079d, B:215:0x07a3, B:219:0x07cd, B:221:0x07d7, B:226:0x07ee, B:228:0x07f4, B:216:0x07ab, B:72:0x01f5, B:39:0x00a7, B:41:0x00b7, B:60:0x018a, B:62:0x0198, B:64:0x019e, B:73:0x0229, B:83:0x024b, B:85:0x0253, B:87:0x0259, B:89:0x025f, B:91:0x0271, B:92:0x0286, B:94:0x02cb, B:114:0x0373, B:120:0x038c, B:124:0x044a, B:131:0x0475, B:139:0x04ae, B:141:0x04df, B:142:0x04f4, B:144:0x04fa, B:145:0x0510, B:147:0x0535, B:179:0x061c, B:181:0x0623, B:183:0x062d, B:184:0x0631, B:186:0x0635, B:187:0x063d, B:191:0x064a, B:193:0x0658, B:195:0x065e, B:197:0x0665, B:199:0x0671, B:201:0x0678, B:203:0x0715, B:205:0x071b, B:206:0x073c, B:200:0x0675, B:202:0x06d6, B:136:0x04a2, B:137:0x04ab, B:128:0x046a, B:129:0x0473, B:123:0x0446, B:111:0x0367, B:112:0x0370, B:97:0x02d5, B:101:0x02f7, B:103:0x031f, B:151:0x0557, B:152:0x056a, B:154:0x0579, B:157:0x0580, B:158:0x058d, B:160:0x059b, B:162:0x05a1, B:164:0x05ae, B:166:0x05d5, B:174:0x060a, B:178:0x0614, B:167:0x05e0, B:169:0x05f1, B:171:0x05f7, B:173:0x05ff, B:44:0x00bf, B:46:0x00db, B:48:0x00e1, B:52:0x00ef, B:54:0x0100, B:55:0x0148, B:56:0x0172, B:57:0x017a, B:208:0x0747, B:229:0x07fa, B:231:0x083a, B:232:0x0854, B:234:0x085a, B:236:0x086e, B:243:0x087b, B:246:0x0887, B:254:0x090e, B:255:0x0915, B:257:0x091b, B:259:0x092b, B:263:0x0934, B:265:0x0942, B:272:0x0953, B:287:0x0986, B:286:0x0983, B:290:0x098f, B:283:0x097e, B:247:0x08ac, B:253:0x090b, B:280:0x097b, B:279:0x0978), top: B:313:0x01b4, inners: #1, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x04df A[Catch: all -> 0x0998, TryCatch #5 {all -> 0x0998, blocks: (B:71:0x01b4, B:210:0x078d, B:213:0x079d, B:215:0x07a3, B:219:0x07cd, B:221:0x07d7, B:226:0x07ee, B:228:0x07f4, B:216:0x07ab, B:72:0x01f5, B:39:0x00a7, B:41:0x00b7, B:60:0x018a, B:62:0x0198, B:64:0x019e, B:73:0x0229, B:83:0x024b, B:85:0x0253, B:87:0x0259, B:89:0x025f, B:91:0x0271, B:92:0x0286, B:94:0x02cb, B:114:0x0373, B:120:0x038c, B:124:0x044a, B:131:0x0475, B:139:0x04ae, B:141:0x04df, B:142:0x04f4, B:144:0x04fa, B:145:0x0510, B:147:0x0535, B:179:0x061c, B:181:0x0623, B:183:0x062d, B:184:0x0631, B:186:0x0635, B:187:0x063d, B:191:0x064a, B:193:0x0658, B:195:0x065e, B:197:0x0665, B:199:0x0671, B:201:0x0678, B:203:0x0715, B:205:0x071b, B:206:0x073c, B:200:0x0675, B:202:0x06d6, B:136:0x04a2, B:137:0x04ab, B:128:0x046a, B:129:0x0473, B:123:0x0446, B:111:0x0367, B:112:0x0370, B:97:0x02d5, B:101:0x02f7, B:103:0x031f, B:151:0x0557, B:152:0x056a, B:154:0x0579, B:157:0x0580, B:158:0x058d, B:160:0x059b, B:162:0x05a1, B:164:0x05ae, B:166:0x05d5, B:174:0x060a, B:178:0x0614, B:167:0x05e0, B:169:0x05f1, B:171:0x05f7, B:173:0x05ff, B:44:0x00bf, B:46:0x00db, B:48:0x00e1, B:52:0x00ef, B:54:0x0100, B:55:0x0148, B:56:0x0172, B:57:0x017a, B:208:0x0747, B:229:0x07fa, B:231:0x083a, B:232:0x0854, B:234:0x085a, B:236:0x086e, B:243:0x087b, B:246:0x0887, B:254:0x090e, B:255:0x0915, B:257:0x091b, B:259:0x092b, B:263:0x0934, B:265:0x0942, B:272:0x0953, B:287:0x0986, B:286:0x0983, B:290:0x098f, B:283:0x097e, B:247:0x08ac, B:253:0x090b, B:280:0x097b, B:279:0x0978), top: B:313:0x01b4, inners: #1, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x04fa A[Catch: all -> 0x0998, TryCatch #5 {all -> 0x0998, blocks: (B:71:0x01b4, B:210:0x078d, B:213:0x079d, B:215:0x07a3, B:219:0x07cd, B:221:0x07d7, B:226:0x07ee, B:228:0x07f4, B:216:0x07ab, B:72:0x01f5, B:39:0x00a7, B:41:0x00b7, B:60:0x018a, B:62:0x0198, B:64:0x019e, B:73:0x0229, B:83:0x024b, B:85:0x0253, B:87:0x0259, B:89:0x025f, B:91:0x0271, B:92:0x0286, B:94:0x02cb, B:114:0x0373, B:120:0x038c, B:124:0x044a, B:131:0x0475, B:139:0x04ae, B:141:0x04df, B:142:0x04f4, B:144:0x04fa, B:145:0x0510, B:147:0x0535, B:179:0x061c, B:181:0x0623, B:183:0x062d, B:184:0x0631, B:186:0x0635, B:187:0x063d, B:191:0x064a, B:193:0x0658, B:195:0x065e, B:197:0x0665, B:199:0x0671, B:201:0x0678, B:203:0x0715, B:205:0x071b, B:206:0x073c, B:200:0x0675, B:202:0x06d6, B:136:0x04a2, B:137:0x04ab, B:128:0x046a, B:129:0x0473, B:123:0x0446, B:111:0x0367, B:112:0x0370, B:97:0x02d5, B:101:0x02f7, B:103:0x031f, B:151:0x0557, B:152:0x056a, B:154:0x0579, B:157:0x0580, B:158:0x058d, B:160:0x059b, B:162:0x05a1, B:164:0x05ae, B:166:0x05d5, B:174:0x060a, B:178:0x0614, B:167:0x05e0, B:169:0x05f1, B:171:0x05f7, B:173:0x05ff, B:44:0x00bf, B:46:0x00db, B:48:0x00e1, B:52:0x00ef, B:54:0x0100, B:55:0x0148, B:56:0x0172, B:57:0x017a, B:208:0x0747, B:229:0x07fa, B:231:0x083a, B:232:0x0854, B:234:0x085a, B:236:0x086e, B:243:0x087b, B:246:0x0887, B:254:0x090e, B:255:0x0915, B:257:0x091b, B:259:0x092b, B:263:0x0934, B:265:0x0942, B:272:0x0953, B:287:0x0986, B:286:0x0983, B:290:0x098f, B:283:0x097e, B:247:0x08ac, B:253:0x090b, B:280:0x097b, B:279:0x0978), top: B:313:0x01b4, inners: #1, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0535 A[Catch: all -> 0x0998, TryCatch #5 {all -> 0x0998, blocks: (B:71:0x01b4, B:210:0x078d, B:213:0x079d, B:215:0x07a3, B:219:0x07cd, B:221:0x07d7, B:226:0x07ee, B:228:0x07f4, B:216:0x07ab, B:72:0x01f5, B:39:0x00a7, B:41:0x00b7, B:60:0x018a, B:62:0x0198, B:64:0x019e, B:73:0x0229, B:83:0x024b, B:85:0x0253, B:87:0x0259, B:89:0x025f, B:91:0x0271, B:92:0x0286, B:94:0x02cb, B:114:0x0373, B:120:0x038c, B:124:0x044a, B:131:0x0475, B:139:0x04ae, B:141:0x04df, B:142:0x04f4, B:144:0x04fa, B:145:0x0510, B:147:0x0535, B:179:0x061c, B:181:0x0623, B:183:0x062d, B:184:0x0631, B:186:0x0635, B:187:0x063d, B:191:0x064a, B:193:0x0658, B:195:0x065e, B:197:0x0665, B:199:0x0671, B:201:0x0678, B:203:0x0715, B:205:0x071b, B:206:0x073c, B:200:0x0675, B:202:0x06d6, B:136:0x04a2, B:137:0x04ab, B:128:0x046a, B:129:0x0473, B:123:0x0446, B:111:0x0367, B:112:0x0370, B:97:0x02d5, B:101:0x02f7, B:103:0x031f, B:151:0x0557, B:152:0x056a, B:154:0x0579, B:157:0x0580, B:158:0x058d, B:160:0x059b, B:162:0x05a1, B:164:0x05ae, B:166:0x05d5, B:174:0x060a, B:178:0x0614, B:167:0x05e0, B:169:0x05f1, B:171:0x05f7, B:173:0x05ff, B:44:0x00bf, B:46:0x00db, B:48:0x00e1, B:52:0x00ef, B:54:0x0100, B:55:0x0148, B:56:0x0172, B:57:0x017a, B:208:0x0747, B:229:0x07fa, B:231:0x083a, B:232:0x0854, B:234:0x085a, B:236:0x086e, B:243:0x087b, B:246:0x0887, B:254:0x090e, B:255:0x0915, B:257:0x091b, B:259:0x092b, B:263:0x0934, B:265:0x0942, B:272:0x0953, B:287:0x0986, B:286:0x0983, B:290:0x098f, B:283:0x097e, B:247:0x08ac, B:253:0x090b, B:280:0x097b, B:279:0x0978), top: B:313:0x01b4, inners: #1, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x05e0 A[Catch: all -> 0x0998, TryCatch #5 {all -> 0x0998, blocks: (B:71:0x01b4, B:210:0x078d, B:213:0x079d, B:215:0x07a3, B:219:0x07cd, B:221:0x07d7, B:226:0x07ee, B:228:0x07f4, B:216:0x07ab, B:72:0x01f5, B:39:0x00a7, B:41:0x00b7, B:60:0x018a, B:62:0x0198, B:64:0x019e, B:73:0x0229, B:83:0x024b, B:85:0x0253, B:87:0x0259, B:89:0x025f, B:91:0x0271, B:92:0x0286, B:94:0x02cb, B:114:0x0373, B:120:0x038c, B:124:0x044a, B:131:0x0475, B:139:0x04ae, B:141:0x04df, B:142:0x04f4, B:144:0x04fa, B:145:0x0510, B:147:0x0535, B:179:0x061c, B:181:0x0623, B:183:0x062d, B:184:0x0631, B:186:0x0635, B:187:0x063d, B:191:0x064a, B:193:0x0658, B:195:0x065e, B:197:0x0665, B:199:0x0671, B:201:0x0678, B:203:0x0715, B:205:0x071b, B:206:0x073c, B:200:0x0675, B:202:0x06d6, B:136:0x04a2, B:137:0x04ab, B:128:0x046a, B:129:0x0473, B:123:0x0446, B:111:0x0367, B:112:0x0370, B:97:0x02d5, B:101:0x02f7, B:103:0x031f, B:151:0x0557, B:152:0x056a, B:154:0x0579, B:157:0x0580, B:158:0x058d, B:160:0x059b, B:162:0x05a1, B:164:0x05ae, B:166:0x05d5, B:174:0x060a, B:178:0x0614, B:167:0x05e0, B:169:0x05f1, B:171:0x05f7, B:173:0x05ff, B:44:0x00bf, B:46:0x00db, B:48:0x00e1, B:52:0x00ef, B:54:0x0100, B:55:0x0148, B:56:0x0172, B:57:0x017a, B:208:0x0747, B:229:0x07fa, B:231:0x083a, B:232:0x0854, B:234:0x085a, B:236:0x086e, B:243:0x087b, B:246:0x0887, B:254:0x090e, B:255:0x0915, B:257:0x091b, B:259:0x092b, B:263:0x0934, B:265:0x0942, B:272:0x0953, B:287:0x0986, B:286:0x0983, B:290:0x098f, B:283:0x097e, B:247:0x08ac, B:253:0x090b, B:280:0x097b, B:279:0x0978), top: B:313:0x01b4, inners: #1, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0623 A[Catch: all -> 0x0998, TryCatch #5 {all -> 0x0998, blocks: (B:71:0x01b4, B:210:0x078d, B:213:0x079d, B:215:0x07a3, B:219:0x07cd, B:221:0x07d7, B:226:0x07ee, B:228:0x07f4, B:216:0x07ab, B:72:0x01f5, B:39:0x00a7, B:41:0x00b7, B:60:0x018a, B:62:0x0198, B:64:0x019e, B:73:0x0229, B:83:0x024b, B:85:0x0253, B:87:0x0259, B:89:0x025f, B:91:0x0271, B:92:0x0286, B:94:0x02cb, B:114:0x0373, B:120:0x038c, B:124:0x044a, B:131:0x0475, B:139:0x04ae, B:141:0x04df, B:142:0x04f4, B:144:0x04fa, B:145:0x0510, B:147:0x0535, B:179:0x061c, B:181:0x0623, B:183:0x062d, B:184:0x0631, B:186:0x0635, B:187:0x063d, B:191:0x064a, B:193:0x0658, B:195:0x065e, B:197:0x0665, B:199:0x0671, B:201:0x0678, B:203:0x0715, B:205:0x071b, B:206:0x073c, B:200:0x0675, B:202:0x06d6, B:136:0x04a2, B:137:0x04ab, B:128:0x046a, B:129:0x0473, B:123:0x0446, B:111:0x0367, B:112:0x0370, B:97:0x02d5, B:101:0x02f7, B:103:0x031f, B:151:0x0557, B:152:0x056a, B:154:0x0579, B:157:0x0580, B:158:0x058d, B:160:0x059b, B:162:0x05a1, B:164:0x05ae, B:166:0x05d5, B:174:0x060a, B:178:0x0614, B:167:0x05e0, B:169:0x05f1, B:171:0x05f7, B:173:0x05ff, B:44:0x00bf, B:46:0x00db, B:48:0x00e1, B:52:0x00ef, B:54:0x0100, B:55:0x0148, B:56:0x0172, B:57:0x017a, B:208:0x0747, B:229:0x07fa, B:231:0x083a, B:232:0x0854, B:234:0x085a, B:236:0x086e, B:243:0x087b, B:246:0x0887, B:254:0x090e, B:255:0x0915, B:257:0x091b, B:259:0x092b, B:263:0x0934, B:265:0x0942, B:272:0x0953, B:287:0x0986, B:286:0x0983, B:290:0x098f, B:283:0x097e, B:247:0x08ac, B:253:0x090b, B:280:0x097b, B:279:0x0978), top: B:313:0x01b4, inners: #1, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x064a A[Catch: all -> 0x0998, TRY_ENTER, TryCatch #5 {all -> 0x0998, blocks: (B:71:0x01b4, B:210:0x078d, B:213:0x079d, B:215:0x07a3, B:219:0x07cd, B:221:0x07d7, B:226:0x07ee, B:228:0x07f4, B:216:0x07ab, B:72:0x01f5, B:39:0x00a7, B:41:0x00b7, B:60:0x018a, B:62:0x0198, B:64:0x019e, B:73:0x0229, B:83:0x024b, B:85:0x0253, B:87:0x0259, B:89:0x025f, B:91:0x0271, B:92:0x0286, B:94:0x02cb, B:114:0x0373, B:120:0x038c, B:124:0x044a, B:131:0x0475, B:139:0x04ae, B:141:0x04df, B:142:0x04f4, B:144:0x04fa, B:145:0x0510, B:147:0x0535, B:179:0x061c, B:181:0x0623, B:183:0x062d, B:184:0x0631, B:186:0x0635, B:187:0x063d, B:191:0x064a, B:193:0x0658, B:195:0x065e, B:197:0x0665, B:199:0x0671, B:201:0x0678, B:203:0x0715, B:205:0x071b, B:206:0x073c, B:200:0x0675, B:202:0x06d6, B:136:0x04a2, B:137:0x04ab, B:128:0x046a, B:129:0x0473, B:123:0x0446, B:111:0x0367, B:112:0x0370, B:97:0x02d5, B:101:0x02f7, B:103:0x031f, B:151:0x0557, B:152:0x056a, B:154:0x0579, B:157:0x0580, B:158:0x058d, B:160:0x059b, B:162:0x05a1, B:164:0x05ae, B:166:0x05d5, B:174:0x060a, B:178:0x0614, B:167:0x05e0, B:169:0x05f1, B:171:0x05f7, B:173:0x05ff, B:44:0x00bf, B:46:0x00db, B:48:0x00e1, B:52:0x00ef, B:54:0x0100, B:55:0x0148, B:56:0x0172, B:57:0x017a, B:208:0x0747, B:229:0x07fa, B:231:0x083a, B:232:0x0854, B:234:0x085a, B:236:0x086e, B:243:0x087b, B:246:0x0887, B:254:0x090e, B:255:0x0915, B:257:0x091b, B:259:0x092b, B:263:0x0934, B:265:0x0942, B:272:0x0953, B:287:0x0986, B:286:0x0983, B:290:0x098f, B:283:0x097e, B:247:0x08ac, B:253:0x090b, B:280:0x097b, B:279:0x0978), top: B:313:0x01b4, inners: #1, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x06d6 A[Catch: all -> 0x0998, TryCatch #5 {all -> 0x0998, blocks: (B:71:0x01b4, B:210:0x078d, B:213:0x079d, B:215:0x07a3, B:219:0x07cd, B:221:0x07d7, B:226:0x07ee, B:228:0x07f4, B:216:0x07ab, B:72:0x01f5, B:39:0x00a7, B:41:0x00b7, B:60:0x018a, B:62:0x0198, B:64:0x019e, B:73:0x0229, B:83:0x024b, B:85:0x0253, B:87:0x0259, B:89:0x025f, B:91:0x0271, B:92:0x0286, B:94:0x02cb, B:114:0x0373, B:120:0x038c, B:124:0x044a, B:131:0x0475, B:139:0x04ae, B:141:0x04df, B:142:0x04f4, B:144:0x04fa, B:145:0x0510, B:147:0x0535, B:179:0x061c, B:181:0x0623, B:183:0x062d, B:184:0x0631, B:186:0x0635, B:187:0x063d, B:191:0x064a, B:193:0x0658, B:195:0x065e, B:197:0x0665, B:199:0x0671, B:201:0x0678, B:203:0x0715, B:205:0x071b, B:206:0x073c, B:200:0x0675, B:202:0x06d6, B:136:0x04a2, B:137:0x04ab, B:128:0x046a, B:129:0x0473, B:123:0x0446, B:111:0x0367, B:112:0x0370, B:97:0x02d5, B:101:0x02f7, B:103:0x031f, B:151:0x0557, B:152:0x056a, B:154:0x0579, B:157:0x0580, B:158:0x058d, B:160:0x059b, B:162:0x05a1, B:164:0x05ae, B:166:0x05d5, B:174:0x060a, B:178:0x0614, B:167:0x05e0, B:169:0x05f1, B:171:0x05f7, B:173:0x05ff, B:44:0x00bf, B:46:0x00db, B:48:0x00e1, B:52:0x00ef, B:54:0x0100, B:55:0x0148, B:56:0x0172, B:57:0x017a, B:208:0x0747, B:229:0x07fa, B:231:0x083a, B:232:0x0854, B:234:0x085a, B:236:0x086e, B:243:0x087b, B:246:0x0887, B:254:0x090e, B:255:0x0915, B:257:0x091b, B:259:0x092b, B:263:0x0934, B:265:0x0942, B:272:0x0953, B:287:0x0986, B:286:0x0983, B:290:0x098f, B:283:0x097e, B:247:0x08ac, B:253:0x090b, B:280:0x097b, B:279:0x0978), top: B:313:0x01b4, inners: #1, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x071b A[Catch: all -> 0x0998, TryCatch #5 {all -> 0x0998, blocks: (B:71:0x01b4, B:210:0x078d, B:213:0x079d, B:215:0x07a3, B:219:0x07cd, B:221:0x07d7, B:226:0x07ee, B:228:0x07f4, B:216:0x07ab, B:72:0x01f5, B:39:0x00a7, B:41:0x00b7, B:60:0x018a, B:62:0x0198, B:64:0x019e, B:73:0x0229, B:83:0x024b, B:85:0x0253, B:87:0x0259, B:89:0x025f, B:91:0x0271, B:92:0x0286, B:94:0x02cb, B:114:0x0373, B:120:0x038c, B:124:0x044a, B:131:0x0475, B:139:0x04ae, B:141:0x04df, B:142:0x04f4, B:144:0x04fa, B:145:0x0510, B:147:0x0535, B:179:0x061c, B:181:0x0623, B:183:0x062d, B:184:0x0631, B:186:0x0635, B:187:0x063d, B:191:0x064a, B:193:0x0658, B:195:0x065e, B:197:0x0665, B:199:0x0671, B:201:0x0678, B:203:0x0715, B:205:0x071b, B:206:0x073c, B:200:0x0675, B:202:0x06d6, B:136:0x04a2, B:137:0x04ab, B:128:0x046a, B:129:0x0473, B:123:0x0446, B:111:0x0367, B:112:0x0370, B:97:0x02d5, B:101:0x02f7, B:103:0x031f, B:151:0x0557, B:152:0x056a, B:154:0x0579, B:157:0x0580, B:158:0x058d, B:160:0x059b, B:162:0x05a1, B:164:0x05ae, B:166:0x05d5, B:174:0x060a, B:178:0x0614, B:167:0x05e0, B:169:0x05f1, B:171:0x05f7, B:173:0x05ff, B:44:0x00bf, B:46:0x00db, B:48:0x00e1, B:52:0x00ef, B:54:0x0100, B:55:0x0148, B:56:0x0172, B:57:0x017a, B:208:0x0747, B:229:0x07fa, B:231:0x083a, B:232:0x0854, B:234:0x085a, B:236:0x086e, B:243:0x087b, B:246:0x0887, B:254:0x090e, B:255:0x0915, B:257:0x091b, B:259:0x092b, B:263:0x0934, B:265:0x0942, B:272:0x0953, B:287:0x0986, B:286:0x0983, B:290:0x098f, B:283:0x097e, B:247:0x08ac, B:253:0x090b, B:280:0x097b, B:279:0x0978), top: B:313:0x01b4, inners: #1, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x073c A[Catch: all -> 0x0998, TryCatch #5 {all -> 0x0998, blocks: (B:71:0x01b4, B:210:0x078d, B:213:0x079d, B:215:0x07a3, B:219:0x07cd, B:221:0x07d7, B:226:0x07ee, B:228:0x07f4, B:216:0x07ab, B:72:0x01f5, B:39:0x00a7, B:41:0x00b7, B:60:0x018a, B:62:0x0198, B:64:0x019e, B:73:0x0229, B:83:0x024b, B:85:0x0253, B:87:0x0259, B:89:0x025f, B:91:0x0271, B:92:0x0286, B:94:0x02cb, B:114:0x0373, B:120:0x038c, B:124:0x044a, B:131:0x0475, B:139:0x04ae, B:141:0x04df, B:142:0x04f4, B:144:0x04fa, B:145:0x0510, B:147:0x0535, B:179:0x061c, B:181:0x0623, B:183:0x062d, B:184:0x0631, B:186:0x0635, B:187:0x063d, B:191:0x064a, B:193:0x0658, B:195:0x065e, B:197:0x0665, B:199:0x0671, B:201:0x0678, B:203:0x0715, B:205:0x071b, B:206:0x073c, B:200:0x0675, B:202:0x06d6, B:136:0x04a2, B:137:0x04ab, B:128:0x046a, B:129:0x0473, B:123:0x0446, B:111:0x0367, B:112:0x0370, B:97:0x02d5, B:101:0x02f7, B:103:0x031f, B:151:0x0557, B:152:0x056a, B:154:0x0579, B:157:0x0580, B:158:0x058d, B:160:0x059b, B:162:0x05a1, B:164:0x05ae, B:166:0x05d5, B:174:0x060a, B:178:0x0614, B:167:0x05e0, B:169:0x05f1, B:171:0x05f7, B:173:0x05ff, B:44:0x00bf, B:46:0x00db, B:48:0x00e1, B:52:0x00ef, B:54:0x0100, B:55:0x0148, B:56:0x0172, B:57:0x017a, B:208:0x0747, B:229:0x07fa, B:231:0x083a, B:232:0x0854, B:234:0x085a, B:236:0x086e, B:243:0x087b, B:246:0x0887, B:254:0x090e, B:255:0x0915, B:257:0x091b, B:259:0x092b, B:263:0x0934, B:265:0x0942, B:272:0x0953, B:287:0x0986, B:286:0x0983, B:290:0x098f, B:283:0x097e, B:247:0x08ac, B:253:0x090b, B:280:0x097b, B:279:0x0978), top: B:313:0x01b4, inners: #1, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x079b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x07ea  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x07f4 A[Catch: all -> 0x0998, TryCatch #5 {all -> 0x0998, blocks: (B:71:0x01b4, B:210:0x078d, B:213:0x079d, B:215:0x07a3, B:219:0x07cd, B:221:0x07d7, B:226:0x07ee, B:228:0x07f4, B:216:0x07ab, B:72:0x01f5, B:39:0x00a7, B:41:0x00b7, B:60:0x018a, B:62:0x0198, B:64:0x019e, B:73:0x0229, B:83:0x024b, B:85:0x0253, B:87:0x0259, B:89:0x025f, B:91:0x0271, B:92:0x0286, B:94:0x02cb, B:114:0x0373, B:120:0x038c, B:124:0x044a, B:131:0x0475, B:139:0x04ae, B:141:0x04df, B:142:0x04f4, B:144:0x04fa, B:145:0x0510, B:147:0x0535, B:179:0x061c, B:181:0x0623, B:183:0x062d, B:184:0x0631, B:186:0x0635, B:187:0x063d, B:191:0x064a, B:193:0x0658, B:195:0x065e, B:197:0x0665, B:199:0x0671, B:201:0x0678, B:203:0x0715, B:205:0x071b, B:206:0x073c, B:200:0x0675, B:202:0x06d6, B:136:0x04a2, B:137:0x04ab, B:128:0x046a, B:129:0x0473, B:123:0x0446, B:111:0x0367, B:112:0x0370, B:97:0x02d5, B:101:0x02f7, B:103:0x031f, B:151:0x0557, B:152:0x056a, B:154:0x0579, B:157:0x0580, B:158:0x058d, B:160:0x059b, B:162:0x05a1, B:164:0x05ae, B:166:0x05d5, B:174:0x060a, B:178:0x0614, B:167:0x05e0, B:169:0x05f1, B:171:0x05f7, B:173:0x05ff, B:44:0x00bf, B:46:0x00db, B:48:0x00e1, B:52:0x00ef, B:54:0x0100, B:55:0x0148, B:56:0x0172, B:57:0x017a, B:208:0x0747, B:229:0x07fa, B:231:0x083a, B:232:0x0854, B:234:0x085a, B:236:0x086e, B:243:0x087b, B:246:0x0887, B:254:0x090e, B:255:0x0915, B:257:0x091b, B:259:0x092b, B:263:0x0934, B:265:0x0942, B:272:0x0953, B:287:0x0986, B:286:0x0983, B:290:0x098f, B:283:0x097e, B:247:0x08ac, B:253:0x090b, B:280:0x097b, B:279:0x0978), top: B:313:0x01b4, inners: #1, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0068 A[Catch: all -> 0x099a, TRY_LEAVE, TryCatch #6 {all -> 0x099a, blocks: (B:3:0x0008, B:4:0x000c, B:13:0x002d, B:14:0x0031, B:16:0x0038, B:25:0x0068, B:28:0x0078, B:35:0x0099, B:37:0x009f, B:22:0x005c), top: B:314:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0835 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x023d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void g(List list, final long j, cldb cldbVar) throws Throwable {
        eieu eieuVar;
        Throwable th;
        Iterator it;
        int i;
        final MessageCoreData messageCoreData;
        int i2;
        String str;
        String str2;
        boolean z;
        String str3;
        String str4;
        boolean z2;
        int i3;
        String str5;
        int i4;
        boolean zJ;
        int size;
        int i5;
        int i6;
        boolean z3;
        int i7;
        int iK;
        boolean z4;
        Optional map;
        eieu eieuVarK = eiiy.k("PendingMessagesProcessor::processEarliestUnfinishedMessages");
        try {
            it = list.iterator();
        } catch (Throwable th2) {
            th = th2;
            eieuVar = eieuVarK;
        }
        while (true) {
            i = -1;
            if (!it.hasNext()) {
                break;
            }
            try {
                int iD = this.o.d((MessageCoreData) it.next(), cldbVar);
                if (iD != -1) {
                    n(iD);
                }
            } catch (Throwable th3) {
                th = th3;
                eieuVar = eieuVarK;
            }
            th = th3;
            eieuVar = eieuVarK;
            try {
                eieuVar.close();
                throw th;
            } catch (Throwable th4) {
                th.addSuppressed(th4);
                throw th;
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            MessageCoreData messageCoreData2 = (MessageCoreData) it2.next();
            ayqx ayqxVar = this.o;
            cldb cldbVar2 = this.R;
            int iE = ayqxVar.e(messageCoreData2, cldbVar2);
            if (!messageCoreData2.dd()) {
                if (messageCoreData2.cW()) {
                    if (iE == i || this.af[iE].booleanValue()) {
                        eieuVar = eieuVarK;
                        ekrw ekrwVarH = a.h();
                        ekrwVarH.X(eksq.a, "BugleDataModel");
                        ekrd ekrdVar = (ekrd) ekrwVarH;
                        ekrdVar.X(cqnc.b, messageCoreData2.C());
                        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "tryExecutingPendingMessages", 966, "PendingMessagesProcessor.java")).I("PendingMessagesProcess: not executing. status=%s, channel=%s, failedInChannel=%s", avbn.a(messageCoreData2.k()), aypw.d(iE), this.af[iE]);
                    } else {
                        int iC = ayqxVar.c(messageCoreData2, cldbVar2);
                        boolean z5 = true;
                        long j2 = 0;
                        if (iC != i) {
                            long jA = axxy.a(iC);
                            cqaz.d(iC, 0, 7);
                            boolean z6 = this.ad[iC];
                            if (jA == 0 || (!z6 && j >= jA)) {
                                if (messageCoreData2.cW()) {
                                    fcsu fcsuVar = this.k;
                                    eieuVar = eieuVarK;
                                    z = z6;
                                    axcy axcyVarE = ((bbdl) fcsuVar.b()).e(messageCoreData2.v());
                                    if (axcyVarE == null || !axcyVarE.h()) {
                                        axcy axcyVarD = ((bbdl) fcsuVar.b()).d();
                                        SelfIdentityId selfIdentityIdF = axcyVarD.f();
                                        if (((aqry) this.G.b()).a() && messageCoreData2.cX()) {
                                            m(2);
                                            int iE2 = axcyVarD.e();
                                            ejwl.a(iE2 >= 0);
                                            aubq aubqVarA = ((chtk) this.H.b()).a(iE2);
                                            if (aubqVarA != null) {
                                                messageCoreData2.bP(((alrj) this.I.b()).b(aubqVarA));
                                                messageCoreData2.aQ(selfIdentityIdF);
                                                messageCoreData2.aP(selfIdentityIdF);
                                                baxe baxeVar = (baxe) this.v.b();
                                                ConversationIdType conversationIdTypeA = messageCoreData2.A();
                                                MessageIdType messageIdTypeC = messageCoreData2.C();
                                                String[] strArr = MessagesTable.a;
                                                str4 = "com/google/android/apps/messaging/shared/datamodel/action/ProcessPendingMessagesTimers";
                                                brdu brduVar = new brdu();
                                                str3 = "ProcessPendingMessagesTimers.java";
                                                brduVar.ap("updateMessageSelfId");
                                                String str6 = ((SelfIdentityIdImpl) selfIdentityIdF).a;
                                                brduVar.K(str6);
                                                brduVar.M(str6);
                                                brduVar.N(aubqVarA.d);
                                                baxeVar.V(conversationIdTypeA, messageIdTypeC, brduVar);
                                            } else {
                                                str4 = "com/google/android/apps/messaging/shared/datamodel/action/ProcessPendingMessagesTimers";
                                                str3 = "ProcessPendingMessagesTimers.java";
                                                ekrw ekrwVarJ = a.j();
                                                ekrwVarJ.X(eksq.a, "BugleDataModel");
                                                ekrd ekrdVar2 = (ekrd) ekrwVarJ;
                                                ekrdVar2.X(cqnc.b, messageCoreData2.C());
                                                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "updateRcsMessageSelfId", 1391, "PendingMessagesProcessor.java")).q("Failed to update RCS message sender self. There is no RCS id mapping");
                                            }
                                        } else {
                                            str4 = "com/google/android/apps/messaging/shared/datamodel/action/ProcessPendingMessagesTimers";
                                            str3 = "ProcessPendingMessagesTimers.java";
                                            i(messageCoreData2, selfIdentityIdF);
                                        }
                                        if (((aqry) this.G.b()).a() || !messageCoreData2.cX() || this.b.l(messageCoreData2.w())) {
                                            boolean zDl = messageCoreData2.dl();
                                            ArrayList arrayList = new ArrayList(3);
                                            cqaz.d(iC, 0, 7);
                                            if (iC == 0) {
                                                if (iC != 1 && iC != 3) {
                                                    if (iC != 4) {
                                                        if (iC == 5) {
                                                            z2 = zDl;
                                                            messageCoreData = messageCoreData2;
                                                            i3 = iC;
                                                            str5 = "PendingMessagesProcessor.java";
                                                            zJ = j(arrayList, ayqh.a(this.g, messageCoreData));
                                                        } else if (iC != 6) {
                                                            axsj axsjVar = this.p;
                                                            if (messageCoreData2.cg() && (messageCoreData2.cO() || messageCoreData2.cw())) {
                                                                SelfIdentityId selfIdentityIdV = messageCoreData2.v();
                                                                axcy axcyVarE2 = ((bbdl) axsjVar.e.b()).e(selfIdentityIdV);
                                                                if (axcyVarE2 == null) {
                                                                    cqbd cqbdVarE = axsj.a.e();
                                                                    cqbdVarE.I("Unable to find subscription for message");
                                                                    cqbdVarE.A("selfId", selfIdentityIdV);
                                                                    cqbdVarE.r();
                                                                    z2 = zDl;
                                                                    messageCoreData = messageCoreData2;
                                                                    i3 = iC;
                                                                    str5 = "PendingMessagesProcessor.java";
                                                                    zJ = false;
                                                                } else {
                                                                    ((ajhd) axsjVar.f.b()).Q(emxt.UMA_MESSAGE_DOWNLOADING_START, messageCoreData2, axcyVarE2.e());
                                                                    MessageIdType messageIdTypeC2 = messageCoreData2.C();
                                                                    Uri uriU = messageCoreData2.u();
                                                                    ConversationIdType conversationIdTypeA2 = messageCoreData2.A();
                                                                    int iK2 = messageCoreData2.k();
                                                                    long jT = messageCoreData2.t();
                                                                    int iE3 = axcyVarE2.e();
                                                                    z2 = zDl;
                                                                    i3 = iC;
                                                                    long epochMilli = axsjVar.c.f().toEpochMilli();
                                                                    if (messageCoreData2.cw()) {
                                                                        messageCoreData = messageCoreData2;
                                                                    } else {
                                                                        messageCoreData = messageCoreData2;
                                                                        if (!messageCoreData.cG(epochMilli)) {
                                                                            cqbd cqbdVarE2 = axsj.a.e();
                                                                            cqbdVarE2.I("Download MMS failed (outside download window).");
                                                                            cqbdVarE2.o(messageIdTypeC2, conversationIdTypeA2);
                                                                            cqbdVarE2.r();
                                                                            ((axsh) axsjVar.d.b()).a(uriU, messageIdTypeC2, conversationIdTypeA2, 106, 0, uriU != null, true);
                                                                            ayqc ayqcVar = new ayqc((ayqd) axsjVar.i.b());
                                                                            ayqcVar.b();
                                                                            arrayList.add(ayqcVar.a());
                                                                            if (iK2 == 104) {
                                                                                axut axutVar = (axut) axsjVar.h.b();
                                                                                String strAw = messageCoreData.aw();
                                                                                String strAu = messageCoreData.au();
                                                                                messageIdTypeC2.getClass();
                                                                                strAw.getClass();
                                                                                strAu.getClass();
                                                                                arrayList.add(new ProcessDownloadedMmsAction(axutVar.f, axutVar.b, messageIdTypeC2, strAw, strAu, iE3));
                                                                            }
                                                                            str5 = "PendingMessagesProcessor.java";
                                                                            zJ = false;
                                                                        }
                                                                    }
                                                                    if (iK2 == 102) {
                                                                        i6 = 103;
                                                                    } else {
                                                                        if (iK2 != 104) {
                                                                            throw new IllegalStateException(defpackage.a.g(iK2, "isAutoDownload: invalid input status "));
                                                                        }
                                                                        i6 = 105;
                                                                    }
                                                                    axsh axshVar = (axsh) axsjVar.d.b();
                                                                    if (messageCoreData.cw()) {
                                                                        z3 = false;
                                                                        axshVar.a(uriU, messageIdTypeC2, conversationIdTypeA2, i6, 0, z3, false);
                                                                        i7 = i6;
                                                                        cqbd cqbdVarA = axsj.a.a();
                                                                        str5 = "PendingMessagesProcessor.java";
                                                                        cqbdVarA.I("Queued download of MMS");
                                                                        cqbdVarA.o(messageIdTypeC2, conversationIdTypeA2);
                                                                        cqbdVarA.r();
                                                                        Uri uriU2 = messageCoreData.u();
                                                                        caun caunVar = (caun) cauo.a.createBuilder();
                                                                        caunVar.copyOnWrite();
                                                                        cauo cauoVar = (cauo) caunVar.instance;
                                                                        cauoVar.b |= 64;
                                                                        cauoVar.i = iE3;
                                                                        String strB = messageCoreData.C().b();
                                                                        caunVar.copyOnWrite();
                                                                        cauo cauoVar2 = (cauo) caunVar.instance;
                                                                        strB.getClass();
                                                                        cauoVar2.b |= 1;
                                                                        cauoVar2.c = strB;
                                                                        String strA = messageCoreData.A().a();
                                                                        caunVar.copyOnWrite();
                                                                        cauo cauoVar3 = (cauo) caunVar.instance;
                                                                        strA.getClass();
                                                                        cauoVar3.b |= 2;
                                                                        cauoVar3.d = strA;
                                                                        String strAB = messageCoreData.aB();
                                                                        strAB.getClass();
                                                                        caunVar.copyOnWrite();
                                                                        cauo cauoVar4 = (cauo) caunVar.instance;
                                                                        cauoVar4.b |= 4;
                                                                        cauoVar4.e = strAB;
                                                                        String strAu2 = messageCoreData.au();
                                                                        caunVar.copyOnWrite();
                                                                        cauo cauoVar5 = (cauo) caunVar.instance;
                                                                        strAu2.getClass();
                                                                        cauoVar5.b |= 8;
                                                                        cauoVar5.f = strAu2;
                                                                        String strAw2 = messageCoreData.aw();
                                                                        caunVar.copyOnWrite();
                                                                        cauo cauoVar6 = (cauo) caunVar.instance;
                                                                        strAw2.getClass();
                                                                        cauoVar6.b |= 16;
                                                                        cauoVar6.g = strAw2;
                                                                        String string = uriU2 == null ? "" : uriU2.toString();
                                                                        caunVar.copyOnWrite();
                                                                        cauo cauoVar7 = (cauo) caunVar.instance;
                                                                        string.getClass();
                                                                        cauoVar7.b |= 32;
                                                                        cauoVar7.h = string;
                                                                        iK = messageCoreData.k();
                                                                        int i8 = 104;
                                                                        if (iK == 102) {
                                                                            z4 = false;
                                                                        } else {
                                                                            if (iK != 104) {
                                                                                throw new IllegalStateException(defpackage.a.g(iK, "isAutoDownload: invalid input status "));
                                                                            }
                                                                            z4 = true;
                                                                        }
                                                                        caunVar.copyOnWrite();
                                                                        cauo cauoVar8 = (cauo) caunVar.instance;
                                                                        cauoVar8.b |= 256;
                                                                        cauoVar8.k = z4;
                                                                        int iD2 = messageCoreData.d();
                                                                        caunVar.copyOnWrite();
                                                                        cauo cauoVar9 = (cauo) caunVar.instance;
                                                                        cauoVar9.b |= 1024;
                                                                        cauoVar9.m = iD2;
                                                                        if (i7 == 103) {
                                                                            i8 = 102;
                                                                        } else if (i7 != 105) {
                                                                            throw new IllegalStateException(defpackage.a.g(i7, "isAutoDownload: invalid input status "));
                                                                        }
                                                                        caunVar.copyOnWrite();
                                                                        cauo cauoVar10 = (cauo) caunVar.instance;
                                                                        cauoVar10.b |= 512;
                                                                        cauoVar10.l = i8;
                                                                        caunVar.copyOnWrite();
                                                                        cauo cauoVar11 = (cauo) caunVar.instance;
                                                                        cauoVar11.b |= 4096;
                                                                        cauoVar11.o = jT;
                                                                        map = axcyVarE2.b().map(new Function() { // from class: axsi
                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            @Override // java.util.function.Function
                                                                            /* renamed from: andThen */
                                                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                                                return Function$CC.$default$andThen(this, function);
                                                                            }

                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            @Override // java.util.function.Function
                                                                            public final Object apply(Object obj) {
                                                                                return ((alqm) obj).p(((Boolean) alvx.d.e()).booleanValue());
                                                                            }

                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            public final /* synthetic */ Function compose(Function function) {
                                                                                return Function$CC.$default$compose(this, function);
                                                                            }
                                                                        });
                                                                        if (map.isPresent()) {
                                                                            String str7 = (String) map.get();
                                                                            caunVar.copyOnWrite();
                                                                            cauo cauoVar12 = (cauo) caunVar.instance;
                                                                            cauoVar12.b |= 128;
                                                                            cauoVar12.j = str7;
                                                                        }
                                                                        if (messageCoreData.aj() != null) {
                                                                            String strAj = messageCoreData.aj();
                                                                            caunVar.copyOnWrite();
                                                                            cauo cauoVar13 = (cauo) caunVar.instance;
                                                                            strAj.getClass();
                                                                            cauoVar13.b |= 2048;
                                                                            cauoVar13.n = strAj;
                                                                        }
                                                                        ((cazj) ((caup) axsjVar.b.b()).a.b()).g(cbcu.f("download_mms", (cauo) caunVar.build()));
                                                                        if (crtr.e()) {
                                                                            ((csme) axsjVar.g.b()).a();
                                                                        }
                                                                        zJ = true;
                                                                    } else if (uriU != null) {
                                                                        z3 = true;
                                                                        axshVar.a(uriU, messageIdTypeC2, conversationIdTypeA2, i6, 0, z3, false);
                                                                        i7 = i6;
                                                                        cqbd cqbdVarA2 = axsj.a.a();
                                                                        str5 = "PendingMessagesProcessor.java";
                                                                        cqbdVarA2.I("Queued download of MMS");
                                                                        cqbdVarA2.o(messageIdTypeC2, conversationIdTypeA2);
                                                                        cqbdVarA2.r();
                                                                        Uri uriU22 = messageCoreData.u();
                                                                        caun caunVar2 = (caun) cauo.a.createBuilder();
                                                                        caunVar2.copyOnWrite();
                                                                        cauo cauoVar14 = (cauo) caunVar2.instance;
                                                                        cauoVar14.b |= 64;
                                                                        cauoVar14.i = iE3;
                                                                        String strB2 = messageCoreData.C().b();
                                                                        caunVar2.copyOnWrite();
                                                                        cauo cauoVar22 = (cauo) caunVar2.instance;
                                                                        strB2.getClass();
                                                                        cauoVar22.b |= 1;
                                                                        cauoVar22.c = strB2;
                                                                        String strA2 = messageCoreData.A().a();
                                                                        caunVar2.copyOnWrite();
                                                                        cauo cauoVar32 = (cauo) caunVar2.instance;
                                                                        strA2.getClass();
                                                                        cauoVar32.b |= 2;
                                                                        cauoVar32.d = strA2;
                                                                        String strAB2 = messageCoreData.aB();
                                                                        strAB2.getClass();
                                                                        caunVar2.copyOnWrite();
                                                                        cauo cauoVar42 = (cauo) caunVar2.instance;
                                                                        cauoVar42.b |= 4;
                                                                        cauoVar42.e = strAB2;
                                                                        String strAu22 = messageCoreData.au();
                                                                        caunVar2.copyOnWrite();
                                                                        cauo cauoVar52 = (cauo) caunVar2.instance;
                                                                        strAu22.getClass();
                                                                        cauoVar52.b |= 8;
                                                                        cauoVar52.f = strAu22;
                                                                        String strAw22 = messageCoreData.aw();
                                                                        caunVar2.copyOnWrite();
                                                                        cauo cauoVar62 = (cauo) caunVar2.instance;
                                                                        strAw22.getClass();
                                                                        cauoVar62.b |= 16;
                                                                        cauoVar62.g = strAw22;
                                                                        if (uriU22 == null) {
                                                                        }
                                                                        caunVar2.copyOnWrite();
                                                                        cauo cauoVar72 = (cauo) caunVar2.instance;
                                                                        string.getClass();
                                                                        cauoVar72.b |= 32;
                                                                        cauoVar72.h = string;
                                                                        iK = messageCoreData.k();
                                                                        int i82 = 104;
                                                                        if (iK == 102) {
                                                                        }
                                                                        caunVar2.copyOnWrite();
                                                                        cauo cauoVar82 = (cauo) caunVar2.instance;
                                                                        cauoVar82.b |= 256;
                                                                        cauoVar82.k = z4;
                                                                        int iD22 = messageCoreData.d();
                                                                        caunVar2.copyOnWrite();
                                                                        cauo cauoVar92 = (cauo) caunVar2.instance;
                                                                        cauoVar92.b |= 1024;
                                                                        cauoVar92.m = iD22;
                                                                        if (i7 == 103) {
                                                                        }
                                                                        caunVar2.copyOnWrite();
                                                                        cauo cauoVar102 = (cauo) caunVar2.instance;
                                                                        cauoVar102.b |= 512;
                                                                        cauoVar102.l = i82;
                                                                        caunVar2.copyOnWrite();
                                                                        cauo cauoVar112 = (cauo) caunVar2.instance;
                                                                        cauoVar112.b |= 4096;
                                                                        cauoVar112.o = jT;
                                                                        map = axcyVarE2.b().map(new Function() { // from class: axsi
                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            @Override // java.util.function.Function
                                                                            /* renamed from: andThen */
                                                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                                                return Function$CC.$default$andThen(this, function);
                                                                            }

                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            @Override // java.util.function.Function
                                                                            public final Object apply(Object obj) {
                                                                                return ((alqm) obj).p(((Boolean) alvx.d.e()).booleanValue());
                                                                            }

                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            public final /* synthetic */ Function compose(Function function) {
                                                                                return Function$CC.$default$compose(this, function);
                                                                            }
                                                                        });
                                                                        if (map.isPresent()) {
                                                                        }
                                                                        if (messageCoreData.aj() != null) {
                                                                        }
                                                                        ((cazj) ((caup) axsjVar.b.b()).a.b()).g(cbcu.f("download_mms", (cauo) caunVar2.build()));
                                                                        if (crtr.e()) {
                                                                        }
                                                                        zJ = true;
                                                                    } else {
                                                                        uriU = null;
                                                                        z3 = false;
                                                                        axshVar.a(uriU, messageIdTypeC2, conversationIdTypeA2, i6, 0, z3, false);
                                                                        i7 = i6;
                                                                        cqbd cqbdVarA22 = axsj.a.a();
                                                                        str5 = "PendingMessagesProcessor.java";
                                                                        cqbdVarA22.I("Queued download of MMS");
                                                                        cqbdVarA22.o(messageIdTypeC2, conversationIdTypeA2);
                                                                        cqbdVarA22.r();
                                                                        Uri uriU222 = messageCoreData.u();
                                                                        caun caunVar22 = (caun) cauo.a.createBuilder();
                                                                        caunVar22.copyOnWrite();
                                                                        cauo cauoVar142 = (cauo) caunVar22.instance;
                                                                        cauoVar142.b |= 64;
                                                                        cauoVar142.i = iE3;
                                                                        String strB22 = messageCoreData.C().b();
                                                                        caunVar22.copyOnWrite();
                                                                        cauo cauoVar222 = (cauo) caunVar22.instance;
                                                                        strB22.getClass();
                                                                        cauoVar222.b |= 1;
                                                                        cauoVar222.c = strB22;
                                                                        String strA22 = messageCoreData.A().a();
                                                                        caunVar22.copyOnWrite();
                                                                        cauo cauoVar322 = (cauo) caunVar22.instance;
                                                                        strA22.getClass();
                                                                        cauoVar322.b |= 2;
                                                                        cauoVar322.d = strA22;
                                                                        String strAB22 = messageCoreData.aB();
                                                                        strAB22.getClass();
                                                                        caunVar22.copyOnWrite();
                                                                        cauo cauoVar422 = (cauo) caunVar22.instance;
                                                                        cauoVar422.b |= 4;
                                                                        cauoVar422.e = strAB22;
                                                                        String strAu222 = messageCoreData.au();
                                                                        caunVar22.copyOnWrite();
                                                                        cauo cauoVar522 = (cauo) caunVar22.instance;
                                                                        strAu222.getClass();
                                                                        cauoVar522.b |= 8;
                                                                        cauoVar522.f = strAu222;
                                                                        String strAw222 = messageCoreData.aw();
                                                                        caunVar22.copyOnWrite();
                                                                        cauo cauoVar622 = (cauo) caunVar22.instance;
                                                                        strAw222.getClass();
                                                                        cauoVar622.b |= 16;
                                                                        cauoVar622.g = strAw222;
                                                                        if (uriU222 == null) {
                                                                        }
                                                                        caunVar22.copyOnWrite();
                                                                        cauo cauoVar722 = (cauo) caunVar22.instance;
                                                                        string.getClass();
                                                                        cauoVar722.b |= 32;
                                                                        cauoVar722.h = string;
                                                                        iK = messageCoreData.k();
                                                                        int i822 = 104;
                                                                        if (iK == 102) {
                                                                        }
                                                                        caunVar22.copyOnWrite();
                                                                        cauo cauoVar822 = (cauo) caunVar22.instance;
                                                                        cauoVar822.b |= 256;
                                                                        cauoVar822.k = z4;
                                                                        int iD222 = messageCoreData.d();
                                                                        caunVar22.copyOnWrite();
                                                                        cauo cauoVar922 = (cauo) caunVar22.instance;
                                                                        cauoVar922.b |= 1024;
                                                                        cauoVar922.m = iD222;
                                                                        if (i7 == 103) {
                                                                        }
                                                                        caunVar22.copyOnWrite();
                                                                        cauo cauoVar1022 = (cauo) caunVar22.instance;
                                                                        cauoVar1022.b |= 512;
                                                                        cauoVar1022.l = i822;
                                                                        caunVar22.copyOnWrite();
                                                                        cauo cauoVar1122 = (cauo) caunVar22.instance;
                                                                        cauoVar1122.b |= 4096;
                                                                        cauoVar1122.o = jT;
                                                                        map = axcyVarE2.b().map(new Function() { // from class: axsi
                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            @Override // java.util.function.Function
                                                                            /* renamed from: andThen */
                                                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                                                return Function$CC.$default$andThen(this, function);
                                                                            }

                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            @Override // java.util.function.Function
                                                                            public final Object apply(Object obj) {
                                                                                return ((alqm) obj).p(((Boolean) alvx.d.e()).booleanValue());
                                                                            }

                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            public final /* synthetic */ Function compose(Function function) {
                                                                                return Function$CC.$default$compose(this, function);
                                                                            }
                                                                        });
                                                                        if (map.isPresent()) {
                                                                        }
                                                                        if (messageCoreData.aj() != null) {
                                                                        }
                                                                        ((cazj) ((caup) axsjVar.b.b()).a.b()).g(cbcu.f("download_mms", (cauo) caunVar22.build()));
                                                                        if (crtr.e()) {
                                                                        }
                                                                        zJ = true;
                                                                    }
                                                                }
                                                            } else {
                                                                z2 = zDl;
                                                                messageCoreData = messageCoreData2;
                                                                i3 = iC;
                                                                str5 = "PendingMessagesProcessor.java";
                                                                zJ = false;
                                                            }
                                                        }
                                                        size = arrayList.size();
                                                        for (i5 = 0; i5 < size; i5++) {
                                                            Action action = (Action) arrayList.get(i5);
                                                            Action action2 = this.Q;
                                                            if (action2 != null) {
                                                                action.B(action2);
                                                            } else if (this.S != null) {
                                                                auvh.h(action.p());
                                                            } else {
                                                                cldbVar2.getClass();
                                                                action.q(cldbVar2);
                                                            }
                                                        }
                                                        if (zJ) {
                                                            i2 = i3;
                                                            ekrw ekrwVarH2 = a.h();
                                                            ekrwVarH2.X(eksq.a, "BugleDataModel");
                                                            ekrd ekrdVar3 = (ekrd) ekrwVarH2;
                                                            ekrdVar3.X(cqnc.b, messageCoreData.C());
                                                            ekrdVar3.X(cqnc.f, messageCoreData.F());
                                                            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "executeNow", 1322, str5)).q("PendingMessagesProcessor: failed to start - most likely out of the retry window");
                                                            axxy.b(i2, false);
                                                            this.ag = true;
                                                            this.af[i2] = true;
                                                        } else {
                                                            if (((apoa) this.y.b()).a() && (messageCoreData.d() == 0 || messageCoreData.d() == 1)) {
                                                                this.s.ifPresent(new Consumer() { // from class: axsy
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Consumer
                                                                    /* renamed from: accept */
                                                                    public final void z(Object obj) {
                                                                        final MessageCoreData messageCoreData3 = messageCoreData;
                                                                        eiju eijuVarA = ((cmxq) obj).a(messageCoreData3.C());
                                                                        final axtl axtlVar = this.a;
                                                                        eijuVarA.k(auvh.c(new Consumer() { // from class: axte
                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            @Override // java.util.function.Consumer
                                                                            /* renamed from: accept */
                                                                            public final void z(Object obj2) {
                                                                                if (((Boolean) obj2).booleanValue()) {
                                                                                    MessageCoreData messageCoreData4 = messageCoreData3;
                                                                                    axtl axtlVar2 = axtlVar;
                                                                                    cmxr cmxrVar = axtlVar2.c;
                                                                                    Map map2 = cmxrVar.b;
                                                                                    MessageIdType messageIdTypeC3 = messageCoreData4.C();
                                                                                    int iA = axtlVar2.a(messageCoreData4);
                                                                                    int iK3 = messageCoreData4.k();
                                                                                    if (!map2.containsKey(messageIdTypeC3)) {
                                                                                        map2.put(messageIdTypeC3, Long.valueOf(cmxrVar.d.f().toEpochMilli()));
                                                                                    }
                                                                                    String str8 = axtlVar2.e;
                                                                                    emho emhoVar = (emho) emhp.a.createBuilder();
                                                                                    long epochMilli2 = cmxrVar.d.f().toEpochMilli() - ((Long) map2.get(messageIdTypeC3)).longValue();
                                                                                    emhoVar.copyOnWrite();
                                                                                    emhp emhpVar = (emhp) emhoVar.instance;
                                                                                    emhpVar.b |= 1;
                                                                                    emhpVar.c = epochMilli2;
                                                                                    elho elhoVarB = ((aixn) cmxrVar.e.b()).b(iA);
                                                                                    emhoVar.copyOnWrite();
                                                                                    emhp emhpVar2 = (emhp) emhoVar.instance;
                                                                                    elhoVarB.getClass();
                                                                                    emhpVar2.d = elhoVarB;
                                                                                    emhpVar2.b |= 2;
                                                                                    emhoVar.copyOnWrite();
                                                                                    emhp emhpVar3 = (emhp) emhoVar.instance;
                                                                                    str8.getClass();
                                                                                    emhpVar3.b |= 4;
                                                                                    emhpVar3.e = str8;
                                                                                    emhoVar.copyOnWrite();
                                                                                    emhp emhpVar4 = (emhp) emhoVar.instance;
                                                                                    emhpVar4.b |= 8;
                                                                                    emhpVar4.f = iK3;
                                                                                    emhp emhpVar5 = (emhp) emhoVar.build();
                                                                                    Map map3 = cmxrVar.c;
                                                                                    emiu emiuVar = (emiu) Map.EL.getOrDefault(map3, messageIdTypeC3, (emiu) emiv.a.createBuilder());
                                                                                    emiuVar.copyOnWrite();
                                                                                    emiv emivVar = (emiv) emiuVar.instance;
                                                                                    emhpVar5.getClass();
                                                                                    evtg evtgVar = emivVar.c;
                                                                                    if (!evtgVar.c()) {
                                                                                        emivVar.c = evsn.mutableCopy(evtgVar);
                                                                                    }
                                                                                    emivVar.c.add(emhpVar5);
                                                                                    cqbd cqbdVarA3 = cmxr.a.a();
                                                                                    cqbdVarA3.I("the sending queue state size is");
                                                                                    cqbdVarA3.G(((emiv) emiuVar.instance).c.size());
                                                                                    cqbdVarA3.I("for messageId:");
                                                                                    cqbdVarA3.H(messageIdTypeC3.a);
                                                                                    cqbdVarA3.r();
                                                                                    map3.put(messageIdTypeC3, emiuVar);
                                                                                }
                                                                            }

                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                                                return Consumer$CC.$default$andThen(this, consumer);
                                                                            }
                                                                        }), axtlVar.d);
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                                        return Consumer$CC.$default$andThen(this, consumer);
                                                                    }
                                                                });
                                                            }
                                                            if (z2) {
                                                                messageCoreData.bn();
                                                            } else {
                                                                messageCoreData.aT();
                                                            }
                                                            baxe baxeVar2 = (baxe) this.v.b();
                                                            ConversationIdType conversationIdTypeA3 = messageCoreData.A();
                                                            MessageIdType messageIdTypeC3 = messageCoreData.C();
                                                            String[] strArr2 = MessagesTable.a;
                                                            brdu brduVar2 = new brdu();
                                                            brduVar2.ap("updateAutoRetryCounter");
                                                            brduVar2.f(messageCoreData.a());
                                                            baxeVar2.V(conversationIdTypeA3, messageIdTypeC3, brduVar2);
                                                            ekrw ekrwVarH3 = a.h();
                                                            ekrwVarH3.X(eksq.a, "BugleDataModel");
                                                            ekrd ekrdVar4 = (ekrd) ekrwVarH3;
                                                            ekrdVar4.X(cqnc.b, messageCoreData.C());
                                                            ekrdVar4.X(cqnc.f, messageCoreData.F());
                                                            ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "executeNow", 1311, str5)).r("PendingMessagesProcessor: started retryCounter: %s", messageCoreData.a());
                                                            i2 = i3;
                                                            n(i2);
                                                        }
                                                        if (ayqx.f(i2)) {
                                                            ekrw ekrwVarI = axxy.a.i();
                                                            ekrwVarI.X(eksq.a, "BugleDataModel");
                                                            str = str4;
                                                            str2 = str3;
                                                            ((ekrd) ((ekrd) ekrwVarI).h(str, "resetForcedNextRetryTimestamp", 317, str2)).r("Invalid channel: %s", i2);
                                                        } else {
                                                            str = str4;
                                                            str2 = str3;
                                                            axxy.h[i2] = 0;
                                                        }
                                                        z5 = true;
                                                    } else {
                                                        z2 = zDl;
                                                        messageCoreData = messageCoreData2;
                                                        i3 = iC;
                                                        str5 = "PendingMessagesProcessor.java";
                                                        if (messageCoreData.n() != -1 || k(messageCoreData)) {
                                                            if (((aqyx) this.L.b()).a() && messageCoreData.H() != null) {
                                                                MessagePartCoreData messagePartCoreDataH = messageCoreData.H();
                                                                messagePartCoreDataH.getClass();
                                                                if (messagePartCoreDataH.z() != null) {
                                                                    atgy atgyVar = (atgy) this.M.b();
                                                                    MessagePartCoreData messagePartCoreDataH2 = messageCoreData.H();
                                                                    messagePartCoreDataH2.getClass();
                                                                    athh athhVarZ = messagePartCoreDataH2.z();
                                                                    athhVarZ.getClass();
                                                                    auvh.h(atgyVar.e(athhVarZ, messageCoreData.a() + 1, messageCoreData));
                                                                    zJ = true;
                                                                }
                                                            }
                                                            zJ = j(arrayList, ayqh.a(this.g, messageCoreData));
                                                        } else {
                                                            zJ = j(arrayList, this.N.e(messageCoreData, 1));
                                                        }
                                                        size = arrayList.size();
                                                        while (i5 < size) {
                                                        }
                                                        if (zJ) {
                                                        }
                                                        if (ayqx.f(i2)) {
                                                        }
                                                        z5 = true;
                                                    }
                                                }
                                                z2 = zDl;
                                                messageCoreData = messageCoreData2;
                                                i3 = iC;
                                                str5 = "PendingMessagesProcessor.java";
                                                i4 = 2;
                                                size = arrayList.size();
                                                while (i5 < size) {
                                                }
                                                if (zJ) {
                                                }
                                                if (ayqx.f(i2)) {
                                                }
                                                z5 = true;
                                            } else {
                                                z2 = zDl;
                                                messageCoreData = messageCoreData2;
                                                i3 = iC;
                                                str5 = "PendingMessagesProcessor.java";
                                                i4 = 2;
                                                zJ = ((messageCoreData.n() != -1 || k(messageCoreData)) && messageCoreData.l() <= 0) ? j(arrayList, ayqh.a(this.g, messageCoreData)) : j(arrayList, this.N.e(messageCoreData, this.O != 6 ? i4 : 1));
                                                size = arrayList.size();
                                                while (i5 < size) {
                                                }
                                                if (zJ) {
                                                }
                                                if (ayqx.f(i2)) {
                                                }
                                                z5 = true;
                                            }
                                        }
                                        if (((Boolean) clgw.b.e()).booleanValue()) {
                                            if (z5) {
                                                if (ayqx.f(i2)) {
                                                    j2 = axxy.g[i2];
                                                } else {
                                                    ekrw ekrwVarI2 = axxy.a.i();
                                                    ekrwVarI2.X(eksq.a, "BugleDataModel");
                                                    ((ekrd) ((ekrd) ekrwVarI2).h(str, "getRetryCounter", 244, str2)).r("Invalid channel at getRetryCounter: %s", i2);
                                                }
                                                if (j2 >= 1 && baui.n(messageCoreData.k())) {
                                                    this.s.ifPresent(new Consumer() { // from class: axtf
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.util.function.Consumer
                                                        /* renamed from: accept */
                                                        public final void z(Object obj) {
                                                            ((cmxq) obj).c(messageCoreData.C(), Instant.ofEpochMilli(j));
                                                        }

                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                            return Consumer$CC.$default$andThen(this, consumer);
                                                        }
                                                    });
                                                }
                                                if (!messageCoreData.cX()) {
                                                    this.z.d(messageCoreData);
                                                }
                                            }
                                        } else if (z5) {
                                            if (!messageCoreData.cX()) {
                                            }
                                        }
                                    }
                                } else {
                                    eieuVar = eieuVarK;
                                    z = z6;
                                }
                                str4 = "com/google/android/apps/messaging/shared/datamodel/action/ProcessPendingMessagesTimers";
                                str3 = "ProcessPendingMessagesTimers.java";
                                if (((aqry) this.G.b()).a()) {
                                }
                                boolean zDl2 = messageCoreData2.dl();
                                ArrayList arrayList2 = new ArrayList(3);
                                cqaz.d(iC, 0, 7);
                                if (iC == 0) {
                                }
                            } else {
                                eieuVar = eieuVarK;
                                z = z6;
                                str4 = "com/google/android/apps/messaging/shared/datamodel/action/ProcessPendingMessagesTimers";
                                str3 = "ProcessPendingMessagesTimers.java";
                            }
                            if (jA <= 0 || z || j >= jA) {
                                ekrw ekrwVarH4 = a.h();
                                ekrwVarH4.X(eksq.a, "BugleDataModel");
                                ekrd ekrdVar5 = (ekrd) ekrwVarH4;
                                ekrdVar5.X(cqnc.b, messageCoreData2.C());
                                ekrdVar5.X(cqnc.f, messageCoreData2.F());
                                ((ekrd) ekrdVar5.h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "tryExecutingMessage", 1221, "PendingMessagesProcessor.java")).q("PendingMessagesProcessor: will wait for the channel to be unblocked by prior message");
                                messageCoreData = messageCoreData2;
                                i2 = iC;
                                str = str4;
                                str2 = str3;
                            } else {
                                try {
                                    ekrw ekrwVarH5 = a.h();
                                    ekrwVarH5.X(eksq.a, "BugleDataModel");
                                    ekrd ekrdVar6 = (ekrd) ekrwVarH5;
                                    ekrdVar6.X(cqnc.b, messageCoreData2.C());
                                    ekrdVar6.X(cqnc.f, messageCoreData2.F());
                                    ((ekrd) ekrdVar6.h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "waitChannelForBackoff", 1288, "PendingMessagesProcessor.java")).s("PendingMessagesProcessor: will wait for channel backoff timer set by prior message. %dms remaining.", jA - j);
                                    cqaz.d(iC, 0, 7);
                                    this.ae[iC] = true;
                                    messageCoreData = messageCoreData2;
                                    i2 = iC;
                                    str = str4;
                                    str2 = str3;
                                    if (((Boolean) clgw.b.e()).booleanValue()) {
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    th = th;
                                    eieuVar.close();
                                    throw th;
                                }
                            }
                        } else {
                            eieuVar = eieuVarK;
                            messageCoreData = messageCoreData2;
                            i2 = iC;
                            str = "com/google/android/apps/messaging/shared/datamodel/action/ProcessPendingMessagesTimers";
                            str2 = "ProcessPendingMessagesTimers.java";
                            ekrw ekrwVarH6 = a.h();
                            ekrwVarH6.X(eksq.a, "BugleDataModel");
                            ekrd ekrdVar7 = (ekrd) ekrwVarH6;
                            ekrdVar7.X(cqnc.f, messageCoreData.F());
                            ekrdVar7.X(cqnc.b, messageCoreData.C());
                            ekrdVar7.X(cqnc.s, messageCoreData.A());
                            ((ekrd) ekrdVar7.h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "tryExecutingMessage", 1234, "PendingMessagesProcessor.java")).t("PendingMessagesProcessor: message already sent or downloaded, and therefore not in any channel. status: %s", avbn.a(messageCoreData.k()));
                        }
                        z5 = false;
                        if (((Boolean) clgw.b.e()).booleanValue()) {
                        }
                    }
                }
            }
            eieuVarK = eieuVar;
            i = -1;
        }
        eieuVar = eieuVarK;
        String[] strArr3 = MessagesTable.a;
        brdu brduVar3 = new brdu();
        brduVar3.ap("processEarliestUnfinishedMessagesInTrace");
        brduVar3.U(8);
        Iterator it3 = list.iterator();
        boolean z7 = false;
        while (it3.hasNext()) {
            MessageCoreData messageCoreData3 = (MessageCoreData) it3.next();
            ayqx ayqxVar2 = this.o;
            cldb cldbVar3 = this.R;
            int iE4 = ayqxVar2.e(messageCoreData3, cldbVar3);
            boolean z8 = messageCoreData3.dd() || messageCoreData3.cW();
            if (iE4 != -1 && this.af[iE4].booleanValue() && z8) {
                brduVar3.v(((bwwe) this.i.b()).f(messageCoreData3.A()));
                baxe baxeVar3 = (baxe) this.v.b();
                final ConversationIdType conversationIdTypeA4 = messageCoreData3.A();
                eieu eieuVarK2 = eiiy.k("MessageDatabaseOperations#getAllMessagesFromConversation");
                try {
                    cqaz.h();
                    ArrayList<MessageCoreData> arrayList3 = new ArrayList();
                    brdr brdrVarD = MessagesTable.d();
                    brdrVarD.A("getAllMessagesFromConversation");
                    brdrVarD.h(new Function() { // from class: bauw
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
                            cqce cqceVar = baxe.a;
                            brecVar.m(conversationIdTypeA4);
                            return brecVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    brdrVarD.d(new brdo(MessagesTable.c.i, true));
                    brap brapVar = (brap) brdrVarD.b().p();
                    while (brapVar.moveToNext()) {
                        try {
                            MessageCoreData messageCoreDataA = ((bveg) baxeVar3.e.b()).a();
                            messageCoreDataA.aO(brapVar);
                            ((bbae) baxeVar3.f.b()).c(messageCoreDataA, false);
                            baxeVar3.O(messageCoreDataA);
                            arrayList3.add(messageCoreDataA);
                        } catch (Throwable th6) {
                            try {
                                brapVar.close();
                                throw th6;
                            } catch (Throwable th7) {
                                th6.addSuppressed(th7);
                                throw th6;
                            }
                        }
                    }
                    brapVar.close();
                    eieuVarK2.close();
                    for (MessageCoreData messageCoreData4 : arrayList3) {
                        boolean z9 = !byed.g(messageCoreData4.k()) && iE4 == ayqxVar2.e(messageCoreData4, cldbVar3);
                        boolean z10 = messageCoreData4.C().equals(messageCoreData3.C()) && messageCoreData4.k() == 8;
                        if (z9 || z10) {
                            this.u.n(messageCoreData4, brduVar3, Optional.of(new ajqo(408, Optional.empty(), 1, 0, Optional.empty())));
                            z7 = true;
                        }
                    }
                } finally {
                }
            }
        }
        if (z7) {
            this.n.f();
        }
        eieuVar.close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h() {
        cqey cqeyVar = (cqey) this.j.a();
        cqer cqerVar = (cqer) cqeu.a.createBuilder();
        cqet cqetVar = cqet.ALL_ACTIVE_SUBSCRIPTIONS;
        cqerVar.copyOnWrite();
        cqeu cqeuVar = (cqeu) cqerVar.instance;
        cqeuVar.c = cqetVar.e;
        cqeuVar.b |= 1;
        cqeyVar.m(this.x.a, (cqeu) cqerVar.build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void i(MessageCoreData messageCoreData, SelfIdentityId selfIdentityId) {
        m(1);
        messageCoreData.aP(selfIdentityId);
        baxe baxeVar = (baxe) this.v.b();
        ConversationIdType conversationIdTypeA = messageCoreData.A();
        MessageIdType messageIdTypeC = messageCoreData.C();
        String[] strArr = MessagesTable.a;
        brdu brduVar = new brdu();
        brduVar.ap("updateMessageSelfId");
        brduVar.K(((SelfIdentityIdImpl) selfIdentityId).a);
        baxeVar.V(conversationIdTypeA, messageIdTypeC, brduVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean j(List list, Object obj) {
        if (obj == null) {
            return false;
        }
        list.add(obj);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean k(MessageCoreData messageCoreData) {
        if (((aptx) this.F.b()).a() && messageCoreData.H() != null) {
            MessagePartCoreData messagePartCoreDataH = messageCoreData.H();
            messagePartCoreDataH.getClass();
            athh athhVarZ = messagePartCoreDataH.z();
            if (athhVarZ != null) {
                return ((atjz) this.J.b()).s(athhVarZ);
            }
        }
        return ((Boolean) cokd.e(messageCoreData.C()).map(new Function() { // from class: cojm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                eksp ekspVar = cokd.a;
                return Boolean.valueOf(((cokk) obj).n() == null);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse(false)).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean l(MessageCoreData messageCoreData) {
        return !((cqey) this.j.a()).o(a(messageCoreData));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void m(int i) {
        if (((aqry) this.G.b()).a()) {
            ((ains) this.r.b()).e("Bugle.PendingMessagesProcessor.UpdateMessageSelf.Count", i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void n(int i) {
        cqaz.d(i, 0, 7);
        this.ad[i] = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a(MessageCoreData messageCoreData) {
        fcsu fcsuVar = this.k;
        axcy axcyVarE = ((bbdl) fcsuVar.b()).e(messageCoreData.v());
        if (axcyVarE == null) {
            axcyVarE = ((bbdl) fcsuVar.b()).b();
        }
        if (axcyVarE != null) {
            return axcyVarE.e();
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:230:0x07f3  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() throws Throwable {
        eieu eieuVar;
        Throwable th;
        eieu eieuVar2;
        Object obj;
        eieu eieuVar3;
        Throwable th2;
        boolean z;
        brap brapVar;
        Throwable th3;
        String strConcat;
        long j;
        char c;
        final MessageCoreData messageCoreDataA;
        long j2;
        long jP;
        eieu eieuVarK = eiiy.k("PendingMessagesProcessor::process");
        try {
            try {
                eieu eieuVarK2 = eiiy.k("processPendingMessageProcessor::lockEnabled");
                try {
                    Object obj2 = f;
                    try {
                        synchronized (obj2) {
                            try {
                                eieu eieuVarK3 = eiiy.k("PendingMessagesProcessor::removeDelayedAction");
                                try {
                                    cqey cqeyVar = (cqey) this.j.a();
                                    cqew cqewVar = this.x.a;
                                    cqer cqerVar = (cqer) cqeu.a.createBuilder();
                                    cqet cqetVar = cqet.ALL_ACTIVE_SUBSCRIPTIONS;
                                    cqerVar.copyOnWrite();
                                    cqeu cqeuVar = (cqeu) cqerVar.instance;
                                    cqeuVar.c = cqetVar.e;
                                    cqeuVar.b |= 1;
                                    cqeyVar.n(cqewVar, (cqeu) cqerVar.build());
                                    this.t.a().u(100);
                                    eieuVarK3.close();
                                    long epochMilli = this.h.f().toEpochMilli();
                                    eieu eieuVarK4 = eiiy.k("PendingMessagesProcessor::getEarliestUnfinishedMessagePerConversation");
                                    try {
                                        Set set = this.Y;
                                        set.clear();
                                        Set set2 = this.Z;
                                        set2.clear();
                                        Set set3 = this.aa;
                                        set3.clear();
                                        Set set4 = this.ab;
                                        set4.clear();
                                        Set set5 = this.ac;
                                        set5.clear();
                                        brdr brdrVarB = b();
                                        cczv cczvVar = cgwx.a;
                                        if (((Boolean) cczvVar.e()).booleanValue()) {
                                            try {
                                                String[] strArr = bqik.a;
                                                z = false;
                                                bqie bqieVarB = new bqif(bqik.a).b();
                                                bqhw bqhwVar = bqik.b.a;
                                                eieuVar = eieuVarK;
                                                try {
                                                    brao braoVar = MessagesTable.c.a;
                                                    dqtr dqtrVarI = dqts.i(bqieVarB, bqhwVar, braoVar);
                                                    ((dqos) dqtrVarI).e = "photos_sharing_state";
                                                    brdrVarB.H(dqtrVarI.g());
                                                    brdrVarB.w(braoVar);
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    th2 = th;
                                                    eieuVar2 = eieuVarK2;
                                                    obj = obj2;
                                                    eieuVar3 = eieuVarK4;
                                                    try {
                                                        eieuVar3.close();
                                                        throw th2;
                                                    } catch (Throwable th5) {
                                                        th2.addSuppressed(th5);
                                                        throw th2;
                                                    }
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                eieuVar = eieuVarK;
                                            }
                                        } else {
                                            eieuVar = eieuVarK;
                                            z = false;
                                        }
                                        try {
                                            brap brapVar2 = (brap) brdrVarB.b().p();
                                            while (brapVar2.moveToNext()) {
                                                try {
                                                    try {
                                                        MessagesTable.BindData bindData = (MessagesTable.BindData) brapVar2.cQ();
                                                        messageCoreDataA = this.q.a();
                                                        messageCoreDataA.aN(bindData);
                                                        if (((Boolean) cczvVar.e()).booleanValue()) {
                                                            brapVar = brapVar2;
                                                            try {
                                                                bqhm bqhmVar = (bqhm) bindData.ax("photos_sharing_state", bqhm.class);
                                                                if (bqhmVar != null) {
                                                                    bqhmVar.aA(1, "sharing_state");
                                                                    ((MessageData) messageCoreDataA).q = bqhmVar.b;
                                                                }
                                                            } catch (Throwable th7) {
                                                                th3 = th7;
                                                                eieuVar2 = eieuVarK2;
                                                                obj = obj2;
                                                                eieuVar3 = eieuVarK4;
                                                                try {
                                                                    brapVar.close();
                                                                    throw th3;
                                                                } catch (Throwable th8) {
                                                                    th3.addSuppressed(th8);
                                                                    throw th3;
                                                                }
                                                            }
                                                        } else {
                                                            brapVar = brapVar2;
                                                        }
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                        brapVar = brapVar2;
                                                    }
                                                    try {
                                                        axtm axtmVar = new axtm(messageCoreDataA);
                                                        if (messageCoreDataA.cW() || messageCoreDataA.dd()) {
                                                            eieuVar2 = eieuVarK2;
                                                            obj = obj2;
                                                            eieuVar3 = eieuVarK4;
                                                            j2 = epochMilli;
                                                            ejxr ejxrVar = new ejxr() { // from class: axsz
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // defpackage.ejxr
                                                                public final Object get() {
                                                                    Optional optionalFlatMap = messageCoreDataA.ah().flatMap(new Function() { // from class: axtc
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // java.util.function.Function
                                                                        /* renamed from: andThen */
                                                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                                                            return Function$CC.$default$andThen(this, function);
                                                                        }

                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // java.util.function.Function
                                                                        public final Object apply(Object obj3) {
                                                                            return ((alqm) obj3).e();
                                                                        }

                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        public final /* synthetic */ Function compose(Function function) {
                                                                            return Function$CC.$default$compose(this, function);
                                                                        }
                                                                    });
                                                                    final cjpo cjpoVar = this.a.b;
                                                                    Boolean bool = (Boolean) optionalFlatMap.map(new Function() { // from class: axtd
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // java.util.function.Function
                                                                        /* renamed from: andThen */
                                                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                                                            return Function$CC.$default$andThen(this, function);
                                                                        }

                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // java.util.function.Function
                                                                        public final Object apply(Object obj3) {
                                                                            return Boolean.valueOf(cjpoVar.l((aubq) obj3));
                                                                        }

                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        public final /* synthetic */ Function compose(Function function) {
                                                                            return Function$CC.$default$compose(this, function);
                                                                        }
                                                                    }).orElse(false);
                                                                    bool.booleanValue();
                                                                    return bool;
                                                                }
                                                            };
                                                            boolean zEquals = TextUtils.equals("split_rcs", messageCoreDataA.ai());
                                                            if (messageCoreDataA.dg() || messageCoreDataA.cw()) {
                                                                if (!set.contains(axtmVar)) {
                                                                    set.add(axtmVar);
                                                                    f(messageCoreDataA, this.T);
                                                                }
                                                            } else if (messageCoreDataA.cO()) {
                                                                if (!set2.contains(axtmVar)) {
                                                                    aprr aprrVar = this.C.a;
                                                                    if (!aprrVar.a()) {
                                                                        set2.add(axtmVar);
                                                                        f(messageCoreDataA, this.U);
                                                                    } else if (aprrVar.a()) {
                                                                        ejwl.b(messageCoreDataA.cO(), "message should be MMS");
                                                                        ejwl.b(messageCoreDataA.cS(), "message should be outgoing");
                                                                        boolean zL = l(messageCoreDataA);
                                                                        if (zL && messageCoreDataA.f() == 10006) {
                                                                            ekrw ekrwVarH = a.h();
                                                                            ekrwVarH.X(eksq.a, "BugleDataModel");
                                                                            ekrd ekrdVar = (ekrd) ekrwVarH;
                                                                            ekrdVar.X(cqnc.b, messageCoreDataA.C());
                                                                            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "addOutgoingMmsIfConditionsMet", 1818, "PendingMessagesProcessor.java")).q("hold off sending due to oversize");
                                                                        } else {
                                                                            ((bbae) this.w.b()).c(messageCoreDataA, z);
                                                                            if (zL && messageCoreDataA.cl()) {
                                                                                ekrw ekrwVarH2 = a.h();
                                                                                ekrwVarH2.X(eksq.a, "BugleDataModel");
                                                                                ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                                                                                ekrdVar2.X(cqnc.b, messageCoreDataA.C());
                                                                                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "addOutgoingMmsIfConditionsMet", 1827, "PendingMessagesProcessor.java")).q("hold off sending due to MMS attachment");
                                                                            } else {
                                                                                set2.add(axtmVar);
                                                                                this.U.add(messageCoreDataA);
                                                                            }
                                                                        }
                                                                    }
                                                                    brapVar2 = brapVar;
                                                                    eieuVarK2 = eieuVar2;
                                                                    obj2 = obj;
                                                                    eieuVarK4 = eieuVar3;
                                                                    epochMilli = j2;
                                                                }
                                                            } else if (messageCoreDataA.cX() && !((Boolean) ejxrVar.get()).booleanValue()) {
                                                                ejwl.a(messageCoreDataA.cX());
                                                                if (messageCoreDataA.ag().isEmpty()) {
                                                                    ((cidb) this.D.b()).a(1);
                                                                }
                                                                Optional optionalAg = messageCoreDataA.ag();
                                                                final cjpo cjpoVar = this.b;
                                                                elrz elrzVar = (elrz) optionalAg.map(new Function() { // from class: axta
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    /* renamed from: andThen */
                                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                                        return Function$CC.$default$andThen(this, function);
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Function
                                                                    public final Object apply(Object obj3) {
                                                                        return cjpoVar.f((aubq) obj3);
                                                                    }

                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    public final /* synthetic */ Function compose(Function function) {
                                                                        return Function$CC.$default$compose(this, function);
                                                                    }
                                                                }).orElseGet(new Supplier() { // from class: axtb
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.util.function.Supplier
                                                                    public final Object get() {
                                                                        ekrw ekrwVarJ = axtl.a.j();
                                                                        ekrwVarJ.X(eksq.a, "BugleDataModel");
                                                                        ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "handleNotReadyToSendRcsMessageDeprecated", 1709, "PendingMessagesProcessor.java")).q("SelfIdentityChatEndpoint not present on MessageCoreData");
                                                                        return this.a.b.d();
                                                                    }
                                                                });
                                                                String strH = cjpoVar.h(elrzVar);
                                                                enwr enwrVarB = enwr.b(elrzVar.c);
                                                                if (enwrVarB == null) {
                                                                    enwrVarB = enwr.INVALID_PRE_KOTO;
                                                                }
                                                                if (enwrVarB == enwr.AVAILABLE) {
                                                                    if (this.B.a()) {
                                                                        enmr enmrVarB = enmr.b(elrzVar.o);
                                                                        if (enmrVarB == null) {
                                                                            enmrVarB = enmr.TRANSPORT_UNKNOWN;
                                                                        }
                                                                        cjqi cjqiVar = (cjqi) this.A.get(enmrVarB);
                                                                        cjqiVar.getClass();
                                                                        if (cjqiVar.a()) {
                                                                            ajhd ajhdVar = this.l;
                                                                            int iA = a(messageCoreDataA);
                                                                            elof elofVar = (elof) elpg.b.createBuilder();
                                                                            elofVar.copyOnWrite();
                                                                            elpg elpgVar = (elpg) elofVar.instance;
                                                                            elpgVar.i = 16;
                                                                            elpgVar.c |= 2;
                                                                            ajhdVar.H(messageCoreDataA, iA, elofVar);
                                                                            ekrw ekrwVarH3 = a.h();
                                                                            ekrwVarH3.X(eksq.a, "BugleDataModel");
                                                                            ekrd ekrdVar3 = (ekrd) ekrwVarH3;
                                                                            ekrdVar3.X(cqnc.b, messageCoreDataA.C());
                                                                            ekrdVar3.X(cqnc.f, messageCoreDataA.F());
                                                                            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "processWakeLogs", 1754, "PendingMessagesProcessor.java")).t("PendingMessagesProcessor: Queued message since RCS is not ready to send. Tickled Rcs engine. Readiness=%s", strH);
                                                                        } else {
                                                                            ekrw ekrwVarH4 = a.h();
                                                                            ekrwVarH4.X(eksq.a, "BugleDataModel");
                                                                            ekrd ekrdVar4 = (ekrd) ekrwVarH4;
                                                                            ekrdVar4.X(cqnc.b, messageCoreDataA.C());
                                                                            ekrdVar4.X(cqnc.f, messageCoreDataA.F());
                                                                            ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "processWakeLogs", 1763, "PendingMessagesProcessor.java")).t("PendingMessagesProcessor: Queued message since RCS is not ready to send, and a prior message already ticked the engine. Readiness=%s", strH);
                                                                        }
                                                                    } else {
                                                                        ekrw ekrwVarH5 = a.h();
                                                                        ekrwVarH5.X(eksq.a, "BugleDataModel");
                                                                        ekrd ekrdVar5 = (ekrd) ekrwVarH5;
                                                                        ekrdVar5.X(cqnc.b, messageCoreDataA.C());
                                                                        ekrdVar5.X(cqnc.f, messageCoreDataA.F());
                                                                        ((ekrd) ekrdVar5.h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "processWakeEvent", 1733, "PendingMessagesProcessor.java")).t("PendingMessagesProcessor: Queued message since RCS is not ready to send, but engine doesn't support tickles. Readiness=%s", strH);
                                                                    }
                                                                }
                                                                ckfo ckfoVar = this.z;
                                                                if (ckfoVar.e(messageCoreDataA)) {
                                                                    eksl ekslVar = (eksl) ckfo.a.h();
                                                                    ekslVar.X(cqnc.b, messageCoreDataA.C());
                                                                    ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/rcsmessagetracking/RcsFallbackTrackerManager", "startRcsMessageTrackerOnRcsNotReady", 106, "RcsFallbackTrackerManager.java")).q("RcsStillSendingMessageTracker starts tracking in case of RCS not ready");
                                                                    if (ckfoVar.f.a()) {
                                                                        ((ckgi) ckfoVar.b.b()).c(messageCoreDataA.C(), ckfoVar.c.f(), ckfoVar.c(messageCoreDataA.A()));
                                                                    } else {
                                                                        ((ckgi) ckfoVar.b.b()).a(messageCoreDataA.C(), ckfoVar.c.f());
                                                                    }
                                                                }
                                                            } else if (messageCoreDataA.cX()) {
                                                                MessageCoreData messageCoreDataW = ((baxe) this.v.b()).w(messageCoreDataA.C());
                                                                if (messageCoreDataW == null) {
                                                                    ekrw ekrwVarJ = a.j();
                                                                    ekrwVarJ.X(eksq.a, "BugleDataModel");
                                                                    ekrd ekrdVar6 = (ekrd) ekrwVarJ;
                                                                    ekrdVar6.X(cqnc.b, messageCoreDataA.C());
                                                                    ((ekrd) ekrdVar6.h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "potentiallyAddMessageToSendQueue", 1620, "PendingMessagesProcessor.java")).q("failed to read message");
                                                                } else if (messageCoreDataW.cY() || zEquals) {
                                                                    if (!set4.contains(axtmVar)) {
                                                                        set4.add(axtmVar);
                                                                        this.W.add(messageCoreDataW);
                                                                    }
                                                                } else if (!set3.contains(axtmVar)) {
                                                                    set3.add(axtmVar);
                                                                    this.V.add(messageCoreDataW);
                                                                }
                                                            }
                                                            brapVar2 = brapVar;
                                                            eieuVarK2 = eieuVar2;
                                                            obj2 = obj;
                                                            eieuVarK4 = eieuVar3;
                                                            epochMilli = j2;
                                                            z = false;
                                                        } else {
                                                            if (messageCoreDataA.cV() || messageCoreDataA.cz()) {
                                                                eieuVar2 = eieuVarK2;
                                                                obj = obj2;
                                                                eieuVar3 = eieuVarK4;
                                                                j2 = epochMilli;
                                                            } else if (messageCoreDataA.ct() && messageCoreDataA.cX()) {
                                                                eieuVar2 = eieuVarK2;
                                                                try {
                                                                    MessageCoreData messageCoreDataW2 = ((baxe) this.v.b()).w(messageCoreDataA.C());
                                                                    messageCoreDataW2.getClass();
                                                                    String strAm = messageCoreDataW2.am();
                                                                    strAm.getClass();
                                                                    MessagePartCoreData messagePartCoreDataH = messageCoreDataW2.H();
                                                                    if (messagePartCoreDataH == null) {
                                                                        try {
                                                                            ekrw ekrwVarJ2 = a.j();
                                                                            ekrwVarJ2.X(eksq.a, "BugleDataModel");
                                                                            ekrd ekrdVar7 = (ekrd) ekrwVarJ2;
                                                                            ekrdVar7.X(cqnc.b, messageCoreDataA.C());
                                                                            ekrdVar7.X(cqnc.f, messageCoreDataA.F());
                                                                            ((ekrd) ekrdVar7.h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "shouldRetryAutoDownloadOnNetworkConditionsMet", 1853, "PendingMessagesProcessor.java")).q("Failed to read first attachment for auto download retry.");
                                                                            brapVar2 = brapVar;
                                                                            eieuVarK2 = eieuVar2;
                                                                        } catch (Throwable th10) {
                                                                            th3 = th10;
                                                                            obj = obj2;
                                                                            eieuVar3 = eieuVarK4;
                                                                            brapVar.close();
                                                                            throw th3;
                                                                        }
                                                                    } else {
                                                                        obj = obj2;
                                                                        try {
                                                                            jP = messagePartCoreDataH.p();
                                                                            eieuVar3 = eieuVarK4;
                                                                        } catch (Throwable th11) {
                                                                            th = th11;
                                                                            eieuVar3 = eieuVarK4;
                                                                            th3 = th;
                                                                            brapVar.close();
                                                                            throw th3;
                                                                        }
                                                                        try {
                                                                            cqmi cqmiVarB = ((cqmj) this.E.b()).b(ContentType.e(strAm), jP);
                                                                            boolean zC = cqmiVarB.c();
                                                                            ekrw ekrwVarH6 = a.h();
                                                                            ekrwVarH6.X(eksq.a, "BugleDataModel");
                                                                            ekrd ekrdVar8 = (ekrd) ekrwVarH6;
                                                                            ekrdVar8.X(cqnc.b, messageCoreDataA.C());
                                                                            j2 = epochMilli;
                                                                            ((ekrd) ekrdVar8.h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "shouldRetryAutoDownloadOnNetworkConditionsMet", 1863, "PendingMessagesProcessor.java")).I("Checking whether conditions to auto download are now met. File size: %d.Auto downloadable file size: %d. Auto downloading %b.", Long.valueOf(jP), Long.valueOf(((cqme) cqmiVarB).a), Boolean.valueOf(zC));
                                                                            if (!zC) {
                                                                                h();
                                                                            }
                                                                            brapVar2 = brapVar;
                                                                            eieuVarK2 = eieuVar2;
                                                                            obj2 = obj;
                                                                            eieuVarK4 = eieuVar3;
                                                                            epochMilli = j2;
                                                                        } catch (Throwable th12) {
                                                                            th = th12;
                                                                            th3 = th;
                                                                            brapVar.close();
                                                                            throw th3;
                                                                        }
                                                                    }
                                                                } catch (Throwable th13) {
                                                                    th = th13;
                                                                    obj = obj2;
                                                                    eieuVar3 = eieuVarK4;
                                                                    th3 = th;
                                                                    brapVar.close();
                                                                    throw th3;
                                                                }
                                                            } else {
                                                                brapVar2 = brapVar;
                                                            }
                                                            if (this.C.a.a() && messageCoreDataA.cO() && messageCoreDataA.cI() && messageCoreDataA.f() == 10006 && l(messageCoreDataA)) {
                                                                ekrw ekrwVarH7 = a.h();
                                                                ekrwVarH7.X(eksq.a, "BugleDataModel");
                                                                ekrd ekrdVar9 = (ekrd) ekrwVarH7;
                                                                ekrdVar9.X(cqnc.b, messageCoreDataA.C());
                                                                ((ekrd) ekrdVar9.h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "isDownloadingOversizeMmsViaSatellite", 1655, "PendingMessagesProcessor.java")).q("hold off incoming MMS over satellite");
                                                            } else if (!set5.contains(axtmVar)) {
                                                                set5.add(axtmVar);
                                                                f(messageCoreDataA, this.X);
                                                            }
                                                            brapVar2 = brapVar;
                                                            eieuVarK2 = eieuVar2;
                                                            obj2 = obj;
                                                            eieuVarK4 = eieuVar3;
                                                            epochMilli = j2;
                                                        }
                                                    } catch (Throwable th14) {
                                                        th = th14;
                                                        eieuVar2 = eieuVarK2;
                                                        obj = obj2;
                                                        eieuVar3 = eieuVarK4;
                                                        th3 = th;
                                                        brapVar.close();
                                                        throw th3;
                                                    }
                                                } catch (Throwable th15) {
                                                    th = th15;
                                                    th2 = th;
                                                    eieuVar3.close();
                                                    throw th2;
                                                }
                                            }
                                            eieu eieuVar4 = eieuVarK2;
                                            Object obj3 = obj2;
                                            eieu eieuVar5 = eieuVarK4;
                                            long j3 = epochMilli;
                                            brapVar2.close();
                                            eieuVar5.close();
                                            ekrg ekrgVar = a;
                                            ekrw ekrwVarH8 = ekrgVar.h();
                                            ekrz ekrzVar = eksq.a;
                                            ekrwVarH8.X(ekrzVar, "BugleDataModel");
                                            ekrd ekrdVar10 = (ekrd) ((ekrd) ekrwVarH8).h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "processWithinSpan", 854, "PendingMessagesProcessor.java");
                                            String str = this.e;
                                            int i = this.O;
                                            switch (i) {
                                                case 0:
                                                    strConcat = "scheduled processing";
                                                    break;
                                                case 1:
                                                    strConcat = "process restarts throttled";
                                                    break;
                                                case 2:
                                                    strConcat = "sms received";
                                                    break;
                                                case 3:
                                                    strConcat = "rcs received";
                                                    break;
                                                case 4:
                                                    strConcat = "cloud sync received";
                                                    break;
                                                case 5:
                                                default:
                                                    if (i >= 31) {
                                                        strConcat = aypw.d(aypw.a(i)).concat(" failure");
                                                        break;
                                                    } else if (i >= 11) {
                                                        strConcat = aypw.d(aypw.b(i)).concat(" success");
                                                        break;
                                                    } else {
                                                        cqaz.c("ProcessPendingMessagesAction: unknown reason");
                                                        strConcat = "unknown";
                                                        break;
                                                    }
                                                case 6:
                                                    strConcat = "message inserted";
                                                    break;
                                                case 7:
                                                    strConcat = "rcs client side fallback";
                                                    break;
                                                case 8:
                                                    strConcat = "signal strength changed";
                                                    break;
                                                case 9:
                                                    strConcat = "connectivity state changed";
                                                    break;
                                                case 10:
                                                    strConcat = "process restarts";
                                                    break;
                                            }
                                            Duration duration = this.P;
                                            Long lValueOf = Long.valueOf(duration.toSeconds());
                                            List list = this.T;
                                            Integer numValueOf = Integer.valueOf(list.size());
                                            List list2 = this.U;
                                            Integer numValueOf2 = Integer.valueOf(list2.size());
                                            List list3 = this.V;
                                            Integer numValueOf3 = Integer.valueOf(list3.size());
                                            List list4 = this.W;
                                            Integer numValueOf4 = Integer.valueOf(list4.size());
                                            List list5 = this.X;
                                            ekrdVar10.N("PendingMessagesProcessor process from %s due to %s  with delay %ss with queues smsMessagesToSend:%d mmsMessagesToSend:%d rcsMessagesToSend:%d rcsFTMessagesToSend:%d messagesToDownload:%d", str, strConcat, lValueOf, numValueOf, numValueOf2, numValueOf3, numValueOf4, Integer.valueOf(list5.size()));
                                            long jC = this.m.i.c("bugle_max_resend_delay_in_millis", cqqf.a);
                                            if (i == 1) {
                                                j = 0;
                                                boolean z2 = false;
                                                int i2 = 0;
                                                while (i2 < 8) {
                                                    axxy.b(i2, z2);
                                                    i2++;
                                                    z2 = false;
                                                }
                                            } else if (i == 2) {
                                                j = 0;
                                                axxy.b(0, true);
                                            } else if (i == 3) {
                                                j = 0;
                                                axxy.b(3, true);
                                            } else if (i == 4) {
                                                j = 0;
                                                axxy.b(6, true);
                                                axxy.b(7, true);
                                            } else if (i != 9) {
                                                if (i != 12 && i != 13) {
                                                    switch (i) {
                                                        case 15:
                                                        case 16:
                                                            j = 0;
                                                            axxy.b(4, true);
                                                            axxy.b(5, true);
                                                            break;
                                                        case 17:
                                                        case 18:
                                                            j = 0;
                                                            axxy.b(6, true);
                                                            axxy.b(7, true);
                                                            break;
                                                        default:
                                                            if (i >= 31) {
                                                                if (duration.isZero() || duration.isNegative()) {
                                                                    int iA2 = aypw.a(i);
                                                                    long jMax = axxy.b;
                                                                    if (ayqx.f(iA2)) {
                                                                        int[] iArr = axxy.g;
                                                                        int i3 = iArr[iA2];
                                                                        long j4 = jMax << i3;
                                                                        if (j4 > jC) {
                                                                            c = 1;
                                                                        } else {
                                                                            c = 1;
                                                                            iArr[iA2] = i3 + 1;
                                                                            jC = j4;
                                                                        }
                                                                        long[] jArr = axxy.f;
                                                                        if (jC <= 0) {
                                                                            j = 0;
                                                                        } else {
                                                                            j = 0;
                                                                            jMax = Math.max((jC >> c) + axxy.e.nextInt((int) r4), jMax);
                                                                        }
                                                                        jArr[iA2] = j3 + jMax;
                                                                        ekrw ekrwVarH9 = axxy.a.h();
                                                                        ekrwVarH9.X(ekrzVar, "BugleDataModel");
                                                                        ((ekrd) ((ekrd) ekrwVarH9).h("com/google/android/apps/messaging/shared/datamodel/action/ProcessPendingMessagesTimers", "setNextRetryTimestamp", 352, "ProcessPendingMessagesTimers.java")).I("set next retry time for channel: %s (time: %s, count: %s)", aypw.d(iA2), Long.valueOf(jArr[iA2]), Integer.valueOf(iArr[iA2]));
                                                                        break;
                                                                    } else {
                                                                        ekrw ekrwVarI = axxy.a.i();
                                                                        ekrwVarI.X(ekrzVar, "BugleDataModel");
                                                                        ((ekrd) ((ekrd) ekrwVarI).h("com/google/android/apps/messaging/shared/datamodel/action/ProcessPendingMessagesTimers", "setNextRetryTimestamp", 338, "ProcessPendingMessagesTimers.java")).r("Invalid channel at setNextRetryTimestamp: %s", iA2);
                                                                    }
                                                                } else {
                                                                    int iA3 = aypw.a(i);
                                                                    if (ayqx.f(iA3)) {
                                                                        long[] jArr2 = axxy.h;
                                                                        jArr2[iA3] = j3 + duration.toMillis();
                                                                        ekrw ekrwVarH10 = axxy.a.h();
                                                                        ekrwVarH10.X(ekrzVar, "BugleDataModel");
                                                                        ((ekrd) ((ekrd) ekrwVarH10).h("com/google/android/apps/messaging/shared/datamodel/action/ProcessPendingMessagesTimers", "setForcedNextRetryTimestamp", 376, "ProcessPendingMessagesTimers.java")).C("Set forced next retry time for channel: %s (time: %s)", aypw.d(iA3), jArr2[iA3]);
                                                                    } else {
                                                                        ekrw ekrwVarI2 = axxy.a.i();
                                                                        ekrwVarI2.X(ekrzVar, "BugleDataModel");
                                                                        ((ekrd) ((ekrd) ekrwVarI2).h("com/google/android/apps/messaging/shared/datamodel/action/ProcessPendingMessagesTimers", "setForcedNextRetryTimestamp", 369, "ProcessPendingMessagesTimers.java")).r("Invalid channel: %s", iA3);
                                                                    }
                                                                }
                                                                j = 0;
                                                                break;
                                                            } else {
                                                                j = 0;
                                                                if (i >= 11) {
                                                                    axxy.b(aypw.b(i), true);
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    j = 0;
                                                    axxy.b(1, true);
                                                    axxy.b(2, true);
                                                }
                                            }
                                            cldb cldbVar = this.R;
                                            g(list, j3, cldbVar);
                                            g(list2, j3, cldbVar);
                                            g(list3, j3, cldbVar);
                                            g(list4, j3, cldbVar);
                                            g(list5, j3, cldbVar);
                                            if (this.ag) {
                                                this.t.a().z();
                                            } else {
                                                long jMin = Long.MAX_VALUE;
                                                for (int i4 = 0; i4 < 8; i4++) {
                                                    cqaz.d(i4, 0, 7);
                                                    if (this.ae[i4]) {
                                                        jMin = Math.min(jMin, axxy.a(i4));
                                                    }
                                                }
                                                if (jMin != Long.MAX_VALUE) {
                                                    h();
                                                    long j5 = jMin - j3;
                                                    if (j5 < j) {
                                                        cqaz.c("Delay for scheduled action is negative");
                                                        j5 = 1;
                                                    }
                                                    this.t.a().x(100, j5);
                                                    ekrw ekrwVarH11 = ekrgVar.h();
                                                    ekrwVarH11.X(ekrzVar, "BugleDataModel");
                                                    ((ekrd) ((ekrd) ekrwVarH11).h("com/google/android/apps/messaging/shared/datamodel/action/PendingMessagesProcessor", "maybeRegisterDelayedAction", 1034, "PendingMessagesProcessor.java")).s("PendingMessagesProcessor: scheduled next action after %d seconds, due to prior failed message", j5 / 1000);
                                                }
                                            }
                                            eieuVar4.close();
                                            eieuVar.close();
                                        } catch (Throwable th16) {
                                            th = th16;
                                            eieuVar2 = eieuVarK2;
                                            obj = obj2;
                                            eieuVar3 = eieuVarK4;
                                            th2 = th;
                                            eieuVar3.close();
                                            throw th2;
                                        }
                                    } catch (Throwable th17) {
                                        th = th17;
                                        eieuVar = eieuVarK;
                                    }
                                } finally {
                                }
                            } catch (Throwable th18) {
                                th = th18;
                                eieuVar = eieuVarK;
                                eieuVar2 = eieuVarK2;
                                obj = obj2;
                                try {
                                    throw th;
                                } catch (Throwable th19) {
                                    th = th19;
                                    Throwable th20 = th;
                                    try {
                                        eieuVar2.close();
                                        throw th20;
                                    } catch (Throwable th21) {
                                        th20.addSuppressed(th21);
                                        throw th20;
                                    }
                                }
                            }
                        }
                    } catch (Throwable th22) {
                        th = th22;
                        throw th;
                    }
                } catch (Throwable th23) {
                    th = th23;
                    eieuVar = eieuVarK;
                    eieuVar2 = eieuVarK2;
                }
            } catch (Throwable th24) {
                th = th24;
                th = th;
                try {
                    eieuVar.close();
                    throw th;
                } catch (Throwable th25) {
                    th.addSuppressed(th25);
                    throw th;
                }
            }
        } catch (Throwable th26) {
            th = th26;
            eieuVar = eieuVarK;
            th = th;
            eieuVar.close();
            throw th;
        }
    }
}
