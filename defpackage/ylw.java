package defpackage;

import android.content.Context;
import android.text.format.DateFormat;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.format.DateTimeFormatter;
import j$.util.Optional;
import java.io.IOException;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ylw implements ykx {
    private final fcsu A;
    private final aqkb B;
    private final arvu C;
    private final ashd D;
    private final xux E;
    public final fdjx a;
    public final Optional b;
    public final zqm c;
    public final Optional d;
    public final ynm e;
    public final zvz f;
    public final fcsu g;
    public final yvs h;
    public final Context i;
    private final yya j;
    private final yyr k;
    private final yql l;
    private final yly m;
    private final zcj n;
    private final ynk o;
    private final zea p;
    private final ysa q;
    private final cogw r;
    private final Optional s;
    private final zce t;
    private final aqke u;
    private final fcsu v;
    private final fcsu w;
    private final aprc x;
    private final apql y;
    private final fcsu z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ylw(fdjx fdjxVar, yya yyaVar, yyr yyrVar, yql yqlVar, yly ylyVar, zcj zcjVar, Optional optional, zqm zqmVar, ynk ynkVar, Optional optional2, ynm ynmVar, zvz zvzVar, zea zeaVar, fcsu fcsuVar, yvs yvsVar, ysa ysaVar, cogw cogwVar, Optional optional3, zce zceVar, xux xuxVar, aqke aqkeVar, Context context, fcsu fcsuVar2, fcsu fcsuVar3, aprc aprcVar, apql apqlVar, fcsu fcsuVar4, fcsu fcsuVar5, aqkb aqkbVar, arvu arvuVar, zql zqlVar, ashd ashdVar) {
        fdjxVar.getClass();
        yyaVar.getClass();
        zqmVar.getClass();
        ynkVar.getClass();
        ynmVar.getClass();
        zvzVar.getClass();
        cogwVar.getClass();
        xuxVar.getClass();
        context.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        aprcVar.getClass();
        apqlVar.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        arvuVar.getClass();
        zqlVar.getClass();
        this.a = fdjxVar;
        this.j = yyaVar;
        this.k = yyrVar;
        this.l = yqlVar;
        this.m = ylyVar;
        this.n = zcjVar;
        this.b = optional;
        this.c = zqmVar;
        this.o = ynkVar;
        this.d = optional2;
        this.e = ynmVar;
        this.f = zvzVar;
        this.p = zeaVar;
        this.g = fcsuVar;
        this.h = yvsVar;
        this.q = ysaVar;
        this.r = cogwVar;
        this.s = optional3;
        this.t = zceVar;
        this.E = xuxVar;
        this.u = aqkeVar;
        this.i = context;
        this.v = fcsuVar2;
        this.w = fcsuVar3;
        this.x = aprcVar;
        this.y = apqlVar;
        this.z = fcsuVar4;
        this.A = fcsuVar5;
        this.B = aqkbVar;
        this.C = arvuVar;
        this.D = ashdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final List c(final ajlt ajltVar, final anlb anlbVar) {
        fcww fcwwVar = new fcww((byte[]) null);
        if (ykm.i(anlbVar)) {
            String string = this.i.getString(R.string.message_bubble_message_options_action);
            string.getClass();
            fcwwVar.add(new dkgp(string, new fdae() { // from class: ykz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    this.a.h.a(ajltVar, anlbVar);
                    return true;
                }
            }));
        }
        return fcva.a(fcwwVar);
    }

    /* JADX DEBUG: Class process forced to load method for inline: yql.a(yql, ajlt, dirz, java.lang.Float, int):dirx */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't wrap try/catch for region: R(10:31|32|(34:392|34|(0)|61|(1:66)(1:65)|67|68|(1:70)(7:71|(1:77)(1:75)|78|(1:126)(5:82|(1:84)(4:86|(4:113|(1:(1:121)(1:120))(1:(1:116)(2:117|(1:121)(0)))|388|380)(2:89|(3:91|(1:93)(1:94)|95)(9:96|(1:98)(1:99)|100|(1:102)(1:103)|104|(1:106)(1:107)|108|(1:110)(1:111)|112))|122|(1:124))|85|122|(0))|127|(3:129|(1:131)(1:132)|133)(2:135|(1:137))|138)|(1:144)|145|146|(1:148)(1:150)|151|(1:156)(1:155)|157|(2:159|160)(1:161)|162|(5:168|(1:174)(1:173)|(15:182|(0)(1:187)|188|(3:190|(1:192)(1:193)|194)(1:196)|197|(1:199)(2:201|202)|203|(1:205)(1:206)|207|(2:209|210)(1:211)|212|(1:214)(2:216|(1:218)(1:220))|215|221|(28:229|230|(1:238)(1:237)|239|(2:245|(1:247)(1:248))(1:241)|249|(1:251)(1:252)|253|(2:255|256)(1:257)|258|(1:260)(1:261)|(2:263|264)(1:265)|266|(1:268)(1:270)|269|271|(1:273)(1:275)|276|(1:282)(1:281)|(1:288)(2:286|287)|289|(2:291|292)(1:293)|294|(1:296)(2:(1:308)(3:299|(1:301)(2:302|(1:304)(1:305))|306)|309)|(1:317)(1:319)|312|320|(6:336|337|338|(1:(1:400)(3:340|(1:401)|370))|373|374)(7:323|(0)(2:334|335)|337|338|(2:(0)(0)|370)|373|374))(4:225|(2:227|228)(0)|230|(5:232|234|238|239|(0)(17:242|245|(0)(0)|249|(0)(0)|253|(0)(0)|258|(0)(0)|(0)(0)|266|(0)(0)|269|271|(0)(0)|276|(2:282|(10:284|288|289|(0)(0)|294|(0)(0)|(1:311)(2:314|317)|312|320|(6:336|337|338|(2:(0)(0)|370)|373|374)(0))(0))(0)))(0)))(15:178|(1:180)(0)|188|(0)(0)|197|(0)(0)|203|(0)(0)|207|(0)(0)|212|(0)(0)|215|221|(4:223|229|230|(0)(0))(0))|388|380)(1:166)|167|188|(0)(0)|197|(0)(0)|203|(0)(0)|207|(0)(0)|212|(0)(0)|215|221|(0)(0)|388|380)|59|398|60|61|(6:64|66|67|68|(0)(0)|(8:140|142|144|145|146|(0)(0)|151|(6:153|156|157|(0)(0)|162|(3:164|168|(4:170|172|174|(2:182|(14:167|188|(0)(0)|197|(0)(0)|203|(0)(0)|207|(0)(0)|212|(0)(0)|215|221|(0)(0))(14:167|188|(0)(0)|197|(0)(0)|203|(0)(0)|207|(0)(0)|212|(0)(0)|215|221|(0)(0)))(0))(0))(0))(0))(7:142|144|145|146|(0)(0)|151|(0)(0)))(0)|388|380) */
    /* JADX WARN: Can't wrap try/catch for region: R(21:0|2|384|3|(2:396|5)(1:9)|10|11|(1:24)(3:18|(1:20)(1:21)|22)|25|(4:(10:31|32|(34:392|34|(0)|61|(1:66)(1:65)|67|68|(1:70)(7:71|(1:77)(1:75)|78|(1:126)(5:82|(1:84)(4:86|(4:113|(1:(1:121)(1:120))(1:(1:116)(2:117|(1:121)(0)))|388|380)(2:89|(3:91|(1:93)(1:94)|95)(9:96|(1:98)(1:99)|100|(1:102)(1:103)|104|(1:106)(1:107)|108|(1:110)(1:111)|112))|122|(1:124))|85|122|(0))|127|(3:129|(1:131)(1:132)|133)(2:135|(1:137))|138)|(1:144)|145|146|(1:148)(1:150)|151|(1:156)(1:155)|157|(2:159|160)(1:161)|162|(5:168|(1:174)(1:173)|(15:182|(0)(1:187)|188|(3:190|(1:192)(1:193)|194)(1:196)|197|(1:199)(2:201|202)|203|(1:205)(1:206)|207|(2:209|210)(1:211)|212|(1:214)(2:216|(1:218)(1:220))|215|221|(28:229|230|(1:238)(1:237)|239|(2:245|(1:247)(1:248))(1:241)|249|(1:251)(1:252)|253|(2:255|256)(1:257)|258|(1:260)(1:261)|(2:263|264)(1:265)|266|(1:268)(1:270)|269|271|(1:273)(1:275)|276|(1:282)(1:281)|(1:288)(2:286|287)|289|(2:291|292)(1:293)|294|(1:296)(2:(1:308)(3:299|(1:301)(2:302|(1:304)(1:305))|306)|309)|(1:317)(1:319)|312|320|(6:336|337|338|(1:(1:400)(3:340|(1:401)|370))|373|374)(7:323|(0)(2:334|335)|337|338|(2:(0)(0)|370)|373|374))(4:225|(2:227|228)(0)|230|(5:232|234|238|239|(0)(17:242|245|(0)(0)|249|(0)(0)|253|(0)(0)|258|(0)(0)|(0)(0)|266|(0)(0)|269|271|(0)(0)|276|(2:282|(10:284|288|289|(0)(0)|294|(0)(0)|(1:311)(2:314|317)|312|320|(6:336|337|338|(2:(0)(0)|370)|373|374)(0))(0))(0)))(0)))(15:178|(1:180)(0)|188|(0)(0)|197|(0)(0)|203|(0)(0)|207|(0)(0)|212|(0)(0)|215|221|(4:223|229|230|(0)(0))(0))|388|380)(1:166)|167|188|(0)(0)|197|(0)(0)|203|(0)(0)|207|(0)(0)|212|(0)(0)|215|221|(0)(0)|388|380)|59|398|60|61|(6:64|66|67|68|(0)(0)|(8:140|142|144|145|146|(0)(0)|151|(6:153|156|157|(0)(0)|162|(3:164|168|(4:170|172|174|(2:182|(14:167|188|(0)(0)|197|(0)(0)|203|(0)(0)|207|(0)(0)|212|(0)(0)|215|221|(0)(0))(14:167|188|(0)(0)|197|(0)(0)|203|(0)(0)|207|(0)(0)|212|(0)(0)|215|221|(0)(0)))(0))(0))(0))(0))(7:142|144|145|146|(0)(0)|151|(0)(0)))(0)|388|380)(1:30)|388|380|(2:(0)|(1:389)))|36|(2:38|39)(1:40)|41|(1:43)(1:44)|(1:46)(2:48|49)|50|51|386|52|61|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x0827, code lost:
    
        r0 = (defpackage.auyl[]) defpackage.fcur.K(r2).toArray(new defpackage.auyl[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x083e, code lost:
    
        r15 = r63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x0843, code lost:
    
        r0 = new defpackage.ylv((defpackage.fdpl[]) java.util.Arrays.copyOf(r0, r0.length), r2, r66, r64, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x0847, code lost:
    
        r1 = new java.util.ArrayList(12);
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x084d, code lost:
    
        if (r3 >= 12) goto L404;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x084f, code lost:
    
        r4 = r2[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x0851, code lost:
    
        if (r4 == null) goto L356;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x0853, code lost:
    
        r11 = r4.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x0858, code lost:
    
        r11 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x0859, code lost:
    
        r1.add(r11);
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x085f, code lost:
    
        r1 = r1.toArray(new java.lang.Object[0]);
        r2 = r1[0];
        r2.getClass();
        r3 = (defpackage.dkgq) r2;
        r4 = (defpackage.dkny) r1[1];
        r5 = (defpackage.dknh) r1[2];
        r2 = (defpackage.dkzl) r1[3];
        r7 = (defpackage.dkol) r1[4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x0884, code lost:
    
        if (r8 == false) goto L361;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x0886, code lost:
    
        r11 = (defpackage.dkly) r1[5];
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x088b, code lost:
    
        r11 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x088c, code lost:
    
        r12 = (defpackage.evxl) r1[6];
        r13 = (defpackage.zap) r1[7];
        r14 = (defpackage.evxl) r1[8];
        r8 = r1[9];
        r8.getClass();
        r8 = ((java.lang.Boolean) r8).booleanValue();
        r9 = (defpackage.anlb) r1[10];
        r1 = r1[11];
        defpackage.fdcm.e(r1, 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x08bb, code lost:
    
        r0 = defpackage.auyp.b(r0, b(r6, r3, r4, r5, r2, r7, r11, r12, r13, r14, r8, r9, (defpackage.fdap) r1));
        r15 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x08c4, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x08c8, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x08da, code lost:
    
        r15 = r63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x08dc, code lost:
    
        r0 = new defpackage.auxq(new defpackage.yls(r2, r66, r64, r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x08ec, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x08ed, code lost:
    
        r2 = r47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x08f2, code lost:
    
        r3 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0182, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0381 A[Catch: all -> 0x0182, TRY_LEAVE, TryCatch #1 {all -> 0x0182, blocks: (B:52:0x0157, B:140:0x03ea, B:148:0x0414, B:153:0x0444, B:159:0x0475, B:164:0x048c, B:190:0x0519, B:194:0x0522, B:199:0x052c, B:209:0x0576, B:214:0x05a6, B:223:0x05cb, B:225:0x05d1, B:227:0x05e4, B:232:0x060a, B:234:0x0612, B:255:0x064d, B:263:0x0682, B:268:0x069b, B:273:0x06af, B:279:0x06c2, B:281:0x06cc, B:284:0x06d5, B:286:0x06df, B:291:0x06ef, B:296:0x0723, B:311:0x074d, B:323:0x0772, B:325:0x077a, B:327:0x077e, B:329:0x0782, B:331:0x0786, B:334:0x078b, B:340:0x081d, B:342:0x0821, B:345:0x0827, B:364:0x08bb, B:314:0x0754, B:317:0x075c, B:299:0x072d, B:301:0x0733, B:306:0x0741, B:302:0x0736, B:304:0x073c, B:305:0x073f, B:218:0x05b1, B:170:0x04c3, B:178:0x04d1, B:180:0x04d7, B:187:0x0500, B:144:0x03f8, B:73:0x021f, B:75:0x0225, B:80:0x0249, B:82:0x0251, B:84:0x026a, B:122:0x0378, B:124:0x0381, B:129:0x039b, B:131:0x03a1, B:133:0x03bc, B:132:0x03af, B:137:0x03cd, B:86:0x0281, B:89:0x0299, B:95:0x02ba, B:100:0x02d2, B:102:0x02ec, B:104:0x02f7, B:106:0x0302, B:108:0x030d, B:110:0x0316, B:112:0x0324, B:113:0x0349, B:116:0x0355, B:120:0x0368), top: B:386:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0414 A[Catch: all -> 0x0182, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0182, blocks: (B:52:0x0157, B:140:0x03ea, B:148:0x0414, B:153:0x0444, B:159:0x0475, B:164:0x048c, B:190:0x0519, B:194:0x0522, B:199:0x052c, B:209:0x0576, B:214:0x05a6, B:223:0x05cb, B:225:0x05d1, B:227:0x05e4, B:232:0x060a, B:234:0x0612, B:255:0x064d, B:263:0x0682, B:268:0x069b, B:273:0x06af, B:279:0x06c2, B:281:0x06cc, B:284:0x06d5, B:286:0x06df, B:291:0x06ef, B:296:0x0723, B:311:0x074d, B:323:0x0772, B:325:0x077a, B:327:0x077e, B:329:0x0782, B:331:0x0786, B:334:0x078b, B:340:0x081d, B:342:0x0821, B:345:0x0827, B:364:0x08bb, B:314:0x0754, B:317:0x075c, B:299:0x072d, B:301:0x0733, B:306:0x0741, B:302:0x0736, B:304:0x073c, B:305:0x073f, B:218:0x05b1, B:170:0x04c3, B:178:0x04d1, B:180:0x04d7, B:187:0x0500, B:144:0x03f8, B:73:0x021f, B:75:0x0225, B:80:0x0249, B:82:0x0251, B:84:0x026a, B:122:0x0378, B:124:0x0381, B:129:0x039b, B:131:0x03a1, B:133:0x03bc, B:132:0x03af, B:137:0x03cd, B:86:0x0281, B:89:0x0299, B:95:0x02ba, B:100:0x02d2, B:102:0x02ec, B:104:0x02f7, B:106:0x0302, B:108:0x030d, B:110:0x0316, B:112:0x0324, B:113:0x0349, B:116:0x0355, B:120:0x0368), top: B:386:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0417 A[Catch: all -> 0x08ec, TRY_ENTER, TryCatch #7 {all -> 0x08ec, blocks: (B:61:0x01c4, B:67:0x01e7, B:146:0x03fe, B:151:0x041b, B:157:0x044d, B:162:0x047e, B:188:0x0515, B:197:0x0528, B:203:0x054a, B:207:0x056c, B:212:0x057f, B:221:0x05b7, B:230:0x05f1, B:239:0x0620, B:249:0x0639, B:253:0x0643, B:258:0x0658, B:266:0x068d, B:271:0x06a9, B:289:0x06e6, B:294:0x06f9, B:320:0x0768, B:337:0x0796, B:372:0x08dc, B:319:0x0765, B:308:0x0746, B:275:0x06b7, B:270:0x06a3, B:242:0x062b, B:245:0x0630, B:216:0x05ab, B:220:0x05b4, B:206:0x0557, B:202:0x0540, B:168:0x049a, B:182:0x04e8, B:150:0x0417, B:142:0x03f2, B:71:0x020c, B:78:0x0243, B:127:0x0393, B:138:0x03e4, B:135:0x03c7, B:60:0x0195), top: B:398:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0444 A[Catch: all -> 0x0182, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0182, blocks: (B:52:0x0157, B:140:0x03ea, B:148:0x0414, B:153:0x0444, B:159:0x0475, B:164:0x048c, B:190:0x0519, B:194:0x0522, B:199:0x052c, B:209:0x0576, B:214:0x05a6, B:223:0x05cb, B:225:0x05d1, B:227:0x05e4, B:232:0x060a, B:234:0x0612, B:255:0x064d, B:263:0x0682, B:268:0x069b, B:273:0x06af, B:279:0x06c2, B:281:0x06cc, B:284:0x06d5, B:286:0x06df, B:291:0x06ef, B:296:0x0723, B:311:0x074d, B:323:0x0772, B:325:0x077a, B:327:0x077e, B:329:0x0782, B:331:0x0786, B:334:0x078b, B:340:0x081d, B:342:0x0821, B:345:0x0827, B:364:0x08bb, B:314:0x0754, B:317:0x075c, B:299:0x072d, B:301:0x0733, B:306:0x0741, B:302:0x0736, B:304:0x073c, B:305:0x073f, B:218:0x05b1, B:170:0x04c3, B:178:0x04d1, B:180:0x04d7, B:187:0x0500, B:144:0x03f8, B:73:0x021f, B:75:0x0225, B:80:0x0249, B:82:0x0251, B:84:0x026a, B:122:0x0378, B:124:0x0381, B:129:0x039b, B:131:0x03a1, B:133:0x03bc, B:132:0x03af, B:137:0x03cd, B:86:0x0281, B:89:0x0299, B:95:0x02ba, B:100:0x02d2, B:102:0x02ec, B:104:0x02f7, B:106:0x0302, B:108:0x030d, B:110:0x0316, B:112:0x0324, B:113:0x0349, B:116:0x0355, B:120:0x0368), top: B:386:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0475 A[Catch: all -> 0x0182, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0182, blocks: (B:52:0x0157, B:140:0x03ea, B:148:0x0414, B:153:0x0444, B:159:0x0475, B:164:0x048c, B:190:0x0519, B:194:0x0522, B:199:0x052c, B:209:0x0576, B:214:0x05a6, B:223:0x05cb, B:225:0x05d1, B:227:0x05e4, B:232:0x060a, B:234:0x0612, B:255:0x064d, B:263:0x0682, B:268:0x069b, B:273:0x06af, B:279:0x06c2, B:281:0x06cc, B:284:0x06d5, B:286:0x06df, B:291:0x06ef, B:296:0x0723, B:311:0x074d, B:323:0x0772, B:325:0x077a, B:327:0x077e, B:329:0x0782, B:331:0x0786, B:334:0x078b, B:340:0x081d, B:342:0x0821, B:345:0x0827, B:364:0x08bb, B:314:0x0754, B:317:0x075c, B:299:0x072d, B:301:0x0733, B:306:0x0741, B:302:0x0736, B:304:0x073c, B:305:0x073f, B:218:0x05b1, B:170:0x04c3, B:178:0x04d1, B:180:0x04d7, B:187:0x0500, B:144:0x03f8, B:73:0x021f, B:75:0x0225, B:80:0x0249, B:82:0x0251, B:84:0x026a, B:122:0x0378, B:124:0x0381, B:129:0x039b, B:131:0x03a1, B:133:0x03bc, B:132:0x03af, B:137:0x03cd, B:86:0x0281, B:89:0x0299, B:95:0x02ba, B:100:0x02d2, B:102:0x02ec, B:104:0x02f7, B:106:0x0302, B:108:0x030d, B:110:0x0316, B:112:0x0324, B:113:0x0349, B:116:0x0355, B:120:0x0368), top: B:386:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x049a A[Catch: all -> 0x08ec, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x08ec, blocks: (B:61:0x01c4, B:67:0x01e7, B:146:0x03fe, B:151:0x041b, B:157:0x044d, B:162:0x047e, B:188:0x0515, B:197:0x0528, B:203:0x054a, B:207:0x056c, B:212:0x057f, B:221:0x05b7, B:230:0x05f1, B:239:0x0620, B:249:0x0639, B:253:0x0643, B:258:0x0658, B:266:0x068d, B:271:0x06a9, B:289:0x06e6, B:294:0x06f9, B:320:0x0768, B:337:0x0796, B:372:0x08dc, B:319:0x0765, B:308:0x0746, B:275:0x06b7, B:270:0x06a3, B:242:0x062b, B:245:0x0630, B:216:0x05ab, B:220:0x05b4, B:206:0x0557, B:202:0x0540, B:168:0x049a, B:182:0x04e8, B:150:0x0417, B:142:0x03f2, B:71:0x020c, B:78:0x0243, B:127:0x0393, B:138:0x03e4, B:135:0x03c7, B:60:0x0195), top: B:398:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04e8 A[Catch: all -> 0x08ec, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x08ec, blocks: (B:61:0x01c4, B:67:0x01e7, B:146:0x03fe, B:151:0x041b, B:157:0x044d, B:162:0x047e, B:188:0x0515, B:197:0x0528, B:203:0x054a, B:207:0x056c, B:212:0x057f, B:221:0x05b7, B:230:0x05f1, B:239:0x0620, B:249:0x0639, B:253:0x0643, B:258:0x0658, B:266:0x068d, B:271:0x06a9, B:289:0x06e6, B:294:0x06f9, B:320:0x0768, B:337:0x0796, B:372:0x08dc, B:319:0x0765, B:308:0x0746, B:275:0x06b7, B:270:0x06a3, B:242:0x062b, B:245:0x0630, B:216:0x05ab, B:220:0x05b4, B:206:0x0557, B:202:0x0540, B:168:0x049a, B:182:0x04e8, B:150:0x0417, B:142:0x03f2, B:71:0x020c, B:78:0x0243, B:127:0x0393, B:138:0x03e4, B:135:0x03c7, B:60:0x0195), top: B:398:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0519 A[Catch: all -> 0x0182, TRY_ENTER, TryCatch #1 {all -> 0x0182, blocks: (B:52:0x0157, B:140:0x03ea, B:148:0x0414, B:153:0x0444, B:159:0x0475, B:164:0x048c, B:190:0x0519, B:194:0x0522, B:199:0x052c, B:209:0x0576, B:214:0x05a6, B:223:0x05cb, B:225:0x05d1, B:227:0x05e4, B:232:0x060a, B:234:0x0612, B:255:0x064d, B:263:0x0682, B:268:0x069b, B:273:0x06af, B:279:0x06c2, B:281:0x06cc, B:284:0x06d5, B:286:0x06df, B:291:0x06ef, B:296:0x0723, B:311:0x074d, B:323:0x0772, B:325:0x077a, B:327:0x077e, B:329:0x0782, B:331:0x0786, B:334:0x078b, B:340:0x081d, B:342:0x0821, B:345:0x0827, B:364:0x08bb, B:314:0x0754, B:317:0x075c, B:299:0x072d, B:301:0x0733, B:306:0x0741, B:302:0x0736, B:304:0x073c, B:305:0x073f, B:218:0x05b1, B:170:0x04c3, B:178:0x04d1, B:180:0x04d7, B:187:0x0500, B:144:0x03f8, B:73:0x021f, B:75:0x0225, B:80:0x0249, B:82:0x0251, B:84:0x026a, B:122:0x0378, B:124:0x0381, B:129:0x039b, B:131:0x03a1, B:133:0x03bc, B:132:0x03af, B:137:0x03cd, B:86:0x0281, B:89:0x0299, B:95:0x02ba, B:100:0x02d2, B:102:0x02ec, B:104:0x02f7, B:106:0x0302, B:108:0x030d, B:110:0x0316, B:112:0x0324, B:113:0x0349, B:116:0x0355, B:120:0x0368), top: B:386:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x052c A[Catch: all -> 0x0182, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0182, blocks: (B:52:0x0157, B:140:0x03ea, B:148:0x0414, B:153:0x0444, B:159:0x0475, B:164:0x048c, B:190:0x0519, B:194:0x0522, B:199:0x052c, B:209:0x0576, B:214:0x05a6, B:223:0x05cb, B:225:0x05d1, B:227:0x05e4, B:232:0x060a, B:234:0x0612, B:255:0x064d, B:263:0x0682, B:268:0x069b, B:273:0x06af, B:279:0x06c2, B:281:0x06cc, B:284:0x06d5, B:286:0x06df, B:291:0x06ef, B:296:0x0723, B:311:0x074d, B:323:0x0772, B:325:0x077a, B:327:0x077e, B:329:0x0782, B:331:0x0786, B:334:0x078b, B:340:0x081d, B:342:0x0821, B:345:0x0827, B:364:0x08bb, B:314:0x0754, B:317:0x075c, B:299:0x072d, B:301:0x0733, B:306:0x0741, B:302:0x0736, B:304:0x073c, B:305:0x073f, B:218:0x05b1, B:170:0x04c3, B:178:0x04d1, B:180:0x04d7, B:187:0x0500, B:144:0x03f8, B:73:0x021f, B:75:0x0225, B:80:0x0249, B:82:0x0251, B:84:0x026a, B:122:0x0378, B:124:0x0381, B:129:0x039b, B:131:0x03a1, B:133:0x03bc, B:132:0x03af, B:137:0x03cd, B:86:0x0281, B:89:0x0299, B:95:0x02ba, B:100:0x02d2, B:102:0x02ec, B:104:0x02f7, B:106:0x0302, B:108:0x030d, B:110:0x0316, B:112:0x0324, B:113:0x0349, B:116:0x0355, B:120:0x0368), top: B:386:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0557 A[Catch: all -> 0x08ec, TryCatch #7 {all -> 0x08ec, blocks: (B:61:0x01c4, B:67:0x01e7, B:146:0x03fe, B:151:0x041b, B:157:0x044d, B:162:0x047e, B:188:0x0515, B:197:0x0528, B:203:0x054a, B:207:0x056c, B:212:0x057f, B:221:0x05b7, B:230:0x05f1, B:239:0x0620, B:249:0x0639, B:253:0x0643, B:258:0x0658, B:266:0x068d, B:271:0x06a9, B:289:0x06e6, B:294:0x06f9, B:320:0x0768, B:337:0x0796, B:372:0x08dc, B:319:0x0765, B:308:0x0746, B:275:0x06b7, B:270:0x06a3, B:242:0x062b, B:245:0x0630, B:216:0x05ab, B:220:0x05b4, B:206:0x0557, B:202:0x0540, B:168:0x049a, B:182:0x04e8, B:150:0x0417, B:142:0x03f2, B:71:0x020c, B:78:0x0243, B:127:0x0393, B:138:0x03e4, B:135:0x03c7, B:60:0x0195), top: B:398:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0576 A[Catch: all -> 0x0182, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0182, blocks: (B:52:0x0157, B:140:0x03ea, B:148:0x0414, B:153:0x0444, B:159:0x0475, B:164:0x048c, B:190:0x0519, B:194:0x0522, B:199:0x052c, B:209:0x0576, B:214:0x05a6, B:223:0x05cb, B:225:0x05d1, B:227:0x05e4, B:232:0x060a, B:234:0x0612, B:255:0x064d, B:263:0x0682, B:268:0x069b, B:273:0x06af, B:279:0x06c2, B:281:0x06cc, B:284:0x06d5, B:286:0x06df, B:291:0x06ef, B:296:0x0723, B:311:0x074d, B:323:0x0772, B:325:0x077a, B:327:0x077e, B:329:0x0782, B:331:0x0786, B:334:0x078b, B:340:0x081d, B:342:0x0821, B:345:0x0827, B:364:0x08bb, B:314:0x0754, B:317:0x075c, B:299:0x072d, B:301:0x0733, B:306:0x0741, B:302:0x0736, B:304:0x073c, B:305:0x073f, B:218:0x05b1, B:170:0x04c3, B:178:0x04d1, B:180:0x04d7, B:187:0x0500, B:144:0x03f8, B:73:0x021f, B:75:0x0225, B:80:0x0249, B:82:0x0251, B:84:0x026a, B:122:0x0378, B:124:0x0381, B:129:0x039b, B:131:0x03a1, B:133:0x03bc, B:132:0x03af, B:137:0x03cd, B:86:0x0281, B:89:0x0299, B:95:0x02ba, B:100:0x02d2, B:102:0x02ec, B:104:0x02f7, B:106:0x0302, B:108:0x030d, B:110:0x0316, B:112:0x0324, B:113:0x0349, B:116:0x0355, B:120:0x0368), top: B:386:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x05a6 A[Catch: all -> 0x0182, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0182, blocks: (B:52:0x0157, B:140:0x03ea, B:148:0x0414, B:153:0x0444, B:159:0x0475, B:164:0x048c, B:190:0x0519, B:194:0x0522, B:199:0x052c, B:209:0x0576, B:214:0x05a6, B:223:0x05cb, B:225:0x05d1, B:227:0x05e4, B:232:0x060a, B:234:0x0612, B:255:0x064d, B:263:0x0682, B:268:0x069b, B:273:0x06af, B:279:0x06c2, B:281:0x06cc, B:284:0x06d5, B:286:0x06df, B:291:0x06ef, B:296:0x0723, B:311:0x074d, B:323:0x0772, B:325:0x077a, B:327:0x077e, B:329:0x0782, B:331:0x0786, B:334:0x078b, B:340:0x081d, B:342:0x0821, B:345:0x0827, B:364:0x08bb, B:314:0x0754, B:317:0x075c, B:299:0x072d, B:301:0x0733, B:306:0x0741, B:302:0x0736, B:304:0x073c, B:305:0x073f, B:218:0x05b1, B:170:0x04c3, B:178:0x04d1, B:180:0x04d7, B:187:0x0500, B:144:0x03f8, B:73:0x021f, B:75:0x0225, B:80:0x0249, B:82:0x0251, B:84:0x026a, B:122:0x0378, B:124:0x0381, B:129:0x039b, B:131:0x03a1, B:133:0x03bc, B:132:0x03af, B:137:0x03cd, B:86:0x0281, B:89:0x0299, B:95:0x02ba, B:100:0x02d2, B:102:0x02ec, B:104:0x02f7, B:106:0x0302, B:108:0x030d, B:110:0x0316, B:112:0x0324, B:113:0x0349, B:116:0x0355, B:120:0x0368), top: B:386:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x05ab A[Catch: all -> 0x08ec, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x08ec, blocks: (B:61:0x01c4, B:67:0x01e7, B:146:0x03fe, B:151:0x041b, B:157:0x044d, B:162:0x047e, B:188:0x0515, B:197:0x0528, B:203:0x054a, B:207:0x056c, B:212:0x057f, B:221:0x05b7, B:230:0x05f1, B:239:0x0620, B:249:0x0639, B:253:0x0643, B:258:0x0658, B:266:0x068d, B:271:0x06a9, B:289:0x06e6, B:294:0x06f9, B:320:0x0768, B:337:0x0796, B:372:0x08dc, B:319:0x0765, B:308:0x0746, B:275:0x06b7, B:270:0x06a3, B:242:0x062b, B:245:0x0630, B:216:0x05ab, B:220:0x05b4, B:206:0x0557, B:202:0x0540, B:168:0x049a, B:182:0x04e8, B:150:0x0417, B:142:0x03f2, B:71:0x020c, B:78:0x0243, B:127:0x0393, B:138:0x03e4, B:135:0x03c7, B:60:0x0195), top: B:398:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x05cb A[Catch: all -> 0x0182, TRY_ENTER, TryCatch #1 {all -> 0x0182, blocks: (B:52:0x0157, B:140:0x03ea, B:148:0x0414, B:153:0x0444, B:159:0x0475, B:164:0x048c, B:190:0x0519, B:194:0x0522, B:199:0x052c, B:209:0x0576, B:214:0x05a6, B:223:0x05cb, B:225:0x05d1, B:227:0x05e4, B:232:0x060a, B:234:0x0612, B:255:0x064d, B:263:0x0682, B:268:0x069b, B:273:0x06af, B:279:0x06c2, B:281:0x06cc, B:284:0x06d5, B:286:0x06df, B:291:0x06ef, B:296:0x0723, B:311:0x074d, B:323:0x0772, B:325:0x077a, B:327:0x077e, B:329:0x0782, B:331:0x0786, B:334:0x078b, B:340:0x081d, B:342:0x0821, B:345:0x0827, B:364:0x08bb, B:314:0x0754, B:317:0x075c, B:299:0x072d, B:301:0x0733, B:306:0x0741, B:302:0x0736, B:304:0x073c, B:305:0x073f, B:218:0x05b1, B:170:0x04c3, B:178:0x04d1, B:180:0x04d7, B:187:0x0500, B:144:0x03f8, B:73:0x021f, B:75:0x0225, B:80:0x0249, B:82:0x0251, B:84:0x026a, B:122:0x0378, B:124:0x0381, B:129:0x039b, B:131:0x03a1, B:133:0x03bc, B:132:0x03af, B:137:0x03cd, B:86:0x0281, B:89:0x0299, B:95:0x02ba, B:100:0x02d2, B:102:0x02ec, B:104:0x02f7, B:106:0x0302, B:108:0x030d, B:110:0x0316, B:112:0x0324, B:113:0x0349, B:116:0x0355, B:120:0x0368), top: B:386:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x060a A[Catch: all -> 0x0182, TRY_ENTER, TryCatch #1 {all -> 0x0182, blocks: (B:52:0x0157, B:140:0x03ea, B:148:0x0414, B:153:0x0444, B:159:0x0475, B:164:0x048c, B:190:0x0519, B:194:0x0522, B:199:0x052c, B:209:0x0576, B:214:0x05a6, B:223:0x05cb, B:225:0x05d1, B:227:0x05e4, B:232:0x060a, B:234:0x0612, B:255:0x064d, B:263:0x0682, B:268:0x069b, B:273:0x06af, B:279:0x06c2, B:281:0x06cc, B:284:0x06d5, B:286:0x06df, B:291:0x06ef, B:296:0x0723, B:311:0x074d, B:323:0x0772, B:325:0x077a, B:327:0x077e, B:329:0x0782, B:331:0x0786, B:334:0x078b, B:340:0x081d, B:342:0x0821, B:345:0x0827, B:364:0x08bb, B:314:0x0754, B:317:0x075c, B:299:0x072d, B:301:0x0733, B:306:0x0741, B:302:0x0736, B:304:0x073c, B:305:0x073f, B:218:0x05b1, B:170:0x04c3, B:178:0x04d1, B:180:0x04d7, B:187:0x0500, B:144:0x03f8, B:73:0x021f, B:75:0x0225, B:80:0x0249, B:82:0x0251, B:84:0x026a, B:122:0x0378, B:124:0x0381, B:129:0x039b, B:131:0x03a1, B:133:0x03bc, B:132:0x03af, B:137:0x03cd, B:86:0x0281, B:89:0x0299, B:95:0x02ba, B:100:0x02d2, B:102:0x02ec, B:104:0x02f7, B:106:0x0302, B:108:0x030d, B:110:0x0316, B:112:0x0324, B:113:0x0349, B:116:0x0355, B:120:0x0368), top: B:386:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x064d A[Catch: all -> 0x0182, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0182, blocks: (B:52:0x0157, B:140:0x03ea, B:148:0x0414, B:153:0x0444, B:159:0x0475, B:164:0x048c, B:190:0x0519, B:194:0x0522, B:199:0x052c, B:209:0x0576, B:214:0x05a6, B:223:0x05cb, B:225:0x05d1, B:227:0x05e4, B:232:0x060a, B:234:0x0612, B:255:0x064d, B:263:0x0682, B:268:0x069b, B:273:0x06af, B:279:0x06c2, B:281:0x06cc, B:284:0x06d5, B:286:0x06df, B:291:0x06ef, B:296:0x0723, B:311:0x074d, B:323:0x0772, B:325:0x077a, B:327:0x077e, B:329:0x0782, B:331:0x0786, B:334:0x078b, B:340:0x081d, B:342:0x0821, B:345:0x0827, B:364:0x08bb, B:314:0x0754, B:317:0x075c, B:299:0x072d, B:301:0x0733, B:306:0x0741, B:302:0x0736, B:304:0x073c, B:305:0x073f, B:218:0x05b1, B:170:0x04c3, B:178:0x04d1, B:180:0x04d7, B:187:0x0500, B:144:0x03f8, B:73:0x021f, B:75:0x0225, B:80:0x0249, B:82:0x0251, B:84:0x026a, B:122:0x0378, B:124:0x0381, B:129:0x039b, B:131:0x03a1, B:133:0x03bc, B:132:0x03af, B:137:0x03cd, B:86:0x0281, B:89:0x0299, B:95:0x02ba, B:100:0x02d2, B:102:0x02ec, B:104:0x02f7, B:106:0x0302, B:108:0x030d, B:110:0x0316, B:112:0x0324, B:113:0x0349, B:116:0x0355, B:120:0x0368), top: B:386:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x067e  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0682 A[Catch: all -> 0x0182, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0182, blocks: (B:52:0x0157, B:140:0x03ea, B:148:0x0414, B:153:0x0444, B:159:0x0475, B:164:0x048c, B:190:0x0519, B:194:0x0522, B:199:0x052c, B:209:0x0576, B:214:0x05a6, B:223:0x05cb, B:225:0x05d1, B:227:0x05e4, B:232:0x060a, B:234:0x0612, B:255:0x064d, B:263:0x0682, B:268:0x069b, B:273:0x06af, B:279:0x06c2, B:281:0x06cc, B:284:0x06d5, B:286:0x06df, B:291:0x06ef, B:296:0x0723, B:311:0x074d, B:323:0x0772, B:325:0x077a, B:327:0x077e, B:329:0x0782, B:331:0x0786, B:334:0x078b, B:340:0x081d, B:342:0x0821, B:345:0x0827, B:364:0x08bb, B:314:0x0754, B:317:0x075c, B:299:0x072d, B:301:0x0733, B:306:0x0741, B:302:0x0736, B:304:0x073c, B:305:0x073f, B:218:0x05b1, B:170:0x04c3, B:178:0x04d1, B:180:0x04d7, B:187:0x0500, B:144:0x03f8, B:73:0x021f, B:75:0x0225, B:80:0x0249, B:82:0x0251, B:84:0x026a, B:122:0x0378, B:124:0x0381, B:129:0x039b, B:131:0x03a1, B:133:0x03bc, B:132:0x03af, B:137:0x03cd, B:86:0x0281, B:89:0x0299, B:95:0x02ba, B:100:0x02d2, B:102:0x02ec, B:104:0x02f7, B:106:0x0302, B:108:0x030d, B:110:0x0316, B:112:0x0324, B:113:0x0349, B:116:0x0355, B:120:0x0368), top: B:386:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x068b  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x069b A[Catch: all -> 0x0182, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0182, blocks: (B:52:0x0157, B:140:0x03ea, B:148:0x0414, B:153:0x0444, B:159:0x0475, B:164:0x048c, B:190:0x0519, B:194:0x0522, B:199:0x052c, B:209:0x0576, B:214:0x05a6, B:223:0x05cb, B:225:0x05d1, B:227:0x05e4, B:232:0x060a, B:234:0x0612, B:255:0x064d, B:263:0x0682, B:268:0x069b, B:273:0x06af, B:279:0x06c2, B:281:0x06cc, B:284:0x06d5, B:286:0x06df, B:291:0x06ef, B:296:0x0723, B:311:0x074d, B:323:0x0772, B:325:0x077a, B:327:0x077e, B:329:0x0782, B:331:0x0786, B:334:0x078b, B:340:0x081d, B:342:0x0821, B:345:0x0827, B:364:0x08bb, B:314:0x0754, B:317:0x075c, B:299:0x072d, B:301:0x0733, B:306:0x0741, B:302:0x0736, B:304:0x073c, B:305:0x073f, B:218:0x05b1, B:170:0x04c3, B:178:0x04d1, B:180:0x04d7, B:187:0x0500, B:144:0x03f8, B:73:0x021f, B:75:0x0225, B:80:0x0249, B:82:0x0251, B:84:0x026a, B:122:0x0378, B:124:0x0381, B:129:0x039b, B:131:0x03a1, B:133:0x03bc, B:132:0x03af, B:137:0x03cd, B:86:0x0281, B:89:0x0299, B:95:0x02ba, B:100:0x02d2, B:102:0x02ec, B:104:0x02f7, B:106:0x0302, B:108:0x030d, B:110:0x0316, B:112:0x0324, B:113:0x0349, B:116:0x0355, B:120:0x0368), top: B:386:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x06a3 A[Catch: all -> 0x08ec, TRY_ENTER, TryCatch #7 {all -> 0x08ec, blocks: (B:61:0x01c4, B:67:0x01e7, B:146:0x03fe, B:151:0x041b, B:157:0x044d, B:162:0x047e, B:188:0x0515, B:197:0x0528, B:203:0x054a, B:207:0x056c, B:212:0x057f, B:221:0x05b7, B:230:0x05f1, B:239:0x0620, B:249:0x0639, B:253:0x0643, B:258:0x0658, B:266:0x068d, B:271:0x06a9, B:289:0x06e6, B:294:0x06f9, B:320:0x0768, B:337:0x0796, B:372:0x08dc, B:319:0x0765, B:308:0x0746, B:275:0x06b7, B:270:0x06a3, B:242:0x062b, B:245:0x0630, B:216:0x05ab, B:220:0x05b4, B:206:0x0557, B:202:0x0540, B:168:0x049a, B:182:0x04e8, B:150:0x0417, B:142:0x03f2, B:71:0x020c, B:78:0x0243, B:127:0x0393, B:138:0x03e4, B:135:0x03c7, B:60:0x0195), top: B:398:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x06af A[Catch: all -> 0x0182, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0182, blocks: (B:52:0x0157, B:140:0x03ea, B:148:0x0414, B:153:0x0444, B:159:0x0475, B:164:0x048c, B:190:0x0519, B:194:0x0522, B:199:0x052c, B:209:0x0576, B:214:0x05a6, B:223:0x05cb, B:225:0x05d1, B:227:0x05e4, B:232:0x060a, B:234:0x0612, B:255:0x064d, B:263:0x0682, B:268:0x069b, B:273:0x06af, B:279:0x06c2, B:281:0x06cc, B:284:0x06d5, B:286:0x06df, B:291:0x06ef, B:296:0x0723, B:311:0x074d, B:323:0x0772, B:325:0x077a, B:327:0x077e, B:329:0x0782, B:331:0x0786, B:334:0x078b, B:340:0x081d, B:342:0x0821, B:345:0x0827, B:364:0x08bb, B:314:0x0754, B:317:0x075c, B:299:0x072d, B:301:0x0733, B:306:0x0741, B:302:0x0736, B:304:0x073c, B:305:0x073f, B:218:0x05b1, B:170:0x04c3, B:178:0x04d1, B:180:0x04d7, B:187:0x0500, B:144:0x03f8, B:73:0x021f, B:75:0x0225, B:80:0x0249, B:82:0x0251, B:84:0x026a, B:122:0x0378, B:124:0x0381, B:129:0x039b, B:131:0x03a1, B:133:0x03bc, B:132:0x03af, B:137:0x03cd, B:86:0x0281, B:89:0x0299, B:95:0x02ba, B:100:0x02d2, B:102:0x02ec, B:104:0x02f7, B:106:0x0302, B:108:0x030d, B:110:0x0316, B:112:0x0324, B:113:0x0349, B:116:0x0355, B:120:0x0368), top: B:386:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x06b7 A[Catch: all -> 0x08ec, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x08ec, blocks: (B:61:0x01c4, B:67:0x01e7, B:146:0x03fe, B:151:0x041b, B:157:0x044d, B:162:0x047e, B:188:0x0515, B:197:0x0528, B:203:0x054a, B:207:0x056c, B:212:0x057f, B:221:0x05b7, B:230:0x05f1, B:239:0x0620, B:249:0x0639, B:253:0x0643, B:258:0x0658, B:266:0x068d, B:271:0x06a9, B:289:0x06e6, B:294:0x06f9, B:320:0x0768, B:337:0x0796, B:372:0x08dc, B:319:0x0765, B:308:0x0746, B:275:0x06b7, B:270:0x06a3, B:242:0x062b, B:245:0x0630, B:216:0x05ab, B:220:0x05b4, B:206:0x0557, B:202:0x0540, B:168:0x049a, B:182:0x04e8, B:150:0x0417, B:142:0x03f2, B:71:0x020c, B:78:0x0243, B:127:0x0393, B:138:0x03e4, B:135:0x03c7, B:60:0x0195), top: B:398:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x06e4  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x06ef A[Catch: all -> 0x0182, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0182, blocks: (B:52:0x0157, B:140:0x03ea, B:148:0x0414, B:153:0x0444, B:159:0x0475, B:164:0x048c, B:190:0x0519, B:194:0x0522, B:199:0x052c, B:209:0x0576, B:214:0x05a6, B:223:0x05cb, B:225:0x05d1, B:227:0x05e4, B:232:0x060a, B:234:0x0612, B:255:0x064d, B:263:0x0682, B:268:0x069b, B:273:0x06af, B:279:0x06c2, B:281:0x06cc, B:284:0x06d5, B:286:0x06df, B:291:0x06ef, B:296:0x0723, B:311:0x074d, B:323:0x0772, B:325:0x077a, B:327:0x077e, B:329:0x0782, B:331:0x0786, B:334:0x078b, B:340:0x081d, B:342:0x0821, B:345:0x0827, B:364:0x08bb, B:314:0x0754, B:317:0x075c, B:299:0x072d, B:301:0x0733, B:306:0x0741, B:302:0x0736, B:304:0x073c, B:305:0x073f, B:218:0x05b1, B:170:0x04c3, B:178:0x04d1, B:180:0x04d7, B:187:0x0500, B:144:0x03f8, B:73:0x021f, B:75:0x0225, B:80:0x0249, B:82:0x0251, B:84:0x026a, B:122:0x0378, B:124:0x0381, B:129:0x039b, B:131:0x03a1, B:133:0x03bc, B:132:0x03af, B:137:0x03cd, B:86:0x0281, B:89:0x0299, B:95:0x02ba, B:100:0x02d2, B:102:0x02ec, B:104:0x02f7, B:106:0x0302, B:108:0x030d, B:110:0x0316, B:112:0x0324, B:113:0x0349, B:116:0x0355, B:120:0x0368), top: B:386:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x06f7  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0723 A[Catch: all -> 0x0182, TRY_ENTER, TryCatch #1 {all -> 0x0182, blocks: (B:52:0x0157, B:140:0x03ea, B:148:0x0414, B:153:0x0444, B:159:0x0475, B:164:0x048c, B:190:0x0519, B:194:0x0522, B:199:0x052c, B:209:0x0576, B:214:0x05a6, B:223:0x05cb, B:225:0x05d1, B:227:0x05e4, B:232:0x060a, B:234:0x0612, B:255:0x064d, B:263:0x0682, B:268:0x069b, B:273:0x06af, B:279:0x06c2, B:281:0x06cc, B:284:0x06d5, B:286:0x06df, B:291:0x06ef, B:296:0x0723, B:311:0x074d, B:323:0x0772, B:325:0x077a, B:327:0x077e, B:329:0x0782, B:331:0x0786, B:334:0x078b, B:340:0x081d, B:342:0x0821, B:345:0x0827, B:364:0x08bb, B:314:0x0754, B:317:0x075c, B:299:0x072d, B:301:0x0733, B:306:0x0741, B:302:0x0736, B:304:0x073c, B:305:0x073f, B:218:0x05b1, B:170:0x04c3, B:178:0x04d1, B:180:0x04d7, B:187:0x0500, B:144:0x03f8, B:73:0x021f, B:75:0x0225, B:80:0x0249, B:82:0x0251, B:84:0x026a, B:122:0x0378, B:124:0x0381, B:129:0x039b, B:131:0x03a1, B:133:0x03bc, B:132:0x03af, B:137:0x03cd, B:86:0x0281, B:89:0x0299, B:95:0x02ba, B:100:0x02d2, B:102:0x02ec, B:104:0x02f7, B:106:0x0302, B:108:0x030d, B:110:0x0316, B:112:0x0324, B:113:0x0349, B:116:0x0355, B:120:0x0368), top: B:386:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x081d A[Catch: all -> 0x0182, TRY_ENTER, TryCatch #1 {all -> 0x0182, blocks: (B:52:0x0157, B:140:0x03ea, B:148:0x0414, B:153:0x0444, B:159:0x0475, B:164:0x048c, B:190:0x0519, B:194:0x0522, B:199:0x052c, B:209:0x0576, B:214:0x05a6, B:223:0x05cb, B:225:0x05d1, B:227:0x05e4, B:232:0x060a, B:234:0x0612, B:255:0x064d, B:263:0x0682, B:268:0x069b, B:273:0x06af, B:279:0x06c2, B:281:0x06cc, B:284:0x06d5, B:286:0x06df, B:291:0x06ef, B:296:0x0723, B:311:0x074d, B:323:0x0772, B:325:0x077a, B:327:0x077e, B:329:0x0782, B:331:0x0786, B:334:0x078b, B:340:0x081d, B:342:0x0821, B:345:0x0827, B:364:0x08bb, B:314:0x0754, B:317:0x075c, B:299:0x072d, B:301:0x0733, B:306:0x0741, B:302:0x0736, B:304:0x073c, B:305:0x073f, B:218:0x05b1, B:170:0x04c3, B:178:0x04d1, B:180:0x04d7, B:187:0x0500, B:144:0x03f8, B:73:0x021f, B:75:0x0225, B:80:0x0249, B:82:0x0251, B:84:0x026a, B:122:0x0378, B:124:0x0381, B:129:0x039b, B:131:0x03a1, B:133:0x03bc, B:132:0x03af, B:137:0x03cd, B:86:0x0281, B:89:0x0299, B:95:0x02ba, B:100:0x02d2, B:102:0x02ec, B:104:0x02f7, B:106:0x0302, B:108:0x030d, B:110:0x0316, B:112:0x0324, B:113:0x0349, B:116:0x0355, B:120:0x0368), top: B:386:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x08da A[EDGE_INSN: B:400:0x08da->B:371:0x08da BREAK  A[LOOP:0: B:339:0x081b->B:370:0x08cd], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x020c A[Catch: all -> 0x08ec, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x08ec, blocks: (B:61:0x01c4, B:67:0x01e7, B:146:0x03fe, B:151:0x041b, B:157:0x044d, B:162:0x047e, B:188:0x0515, B:197:0x0528, B:203:0x054a, B:207:0x056c, B:212:0x057f, B:221:0x05b7, B:230:0x05f1, B:239:0x0620, B:249:0x0639, B:253:0x0643, B:258:0x0658, B:266:0x068d, B:271:0x06a9, B:289:0x06e6, B:294:0x06f9, B:320:0x0768, B:337:0x0796, B:372:0x08dc, B:319:0x0765, B:308:0x0746, B:275:0x06b7, B:270:0x06a3, B:242:0x062b, B:245:0x0630, B:216:0x05ab, B:220:0x05b4, B:206:0x0557, B:202:0x0540, B:168:0x049a, B:182:0x04e8, B:150:0x0417, B:142:0x03f2, B:71:0x020c, B:78:0x0243, B:127:0x0393, B:138:0x03e4, B:135:0x03c7, B:60:0x0195), top: B:398:0x0195 }] */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r63v0 */
    /* JADX WARN: Type inference failed for: r63v1 */
    /* JADX WARN: Type inference failed for: r63v2 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [dirz, java.lang.Float, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v54 */
    @Override // defpackage.ykx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final auyl a(fdjx fdjxVar, yko ykoVar) throws IOException {
        eieu eieuVar;
        Throwable th;
        ymx ymxVar;
        ajlt ajltVarA;
        boolean z;
        dkgv dkgvVarB;
        dkgv dkgvVar;
        dkkh dkkhVarB;
        boolean zF;
        yly ylyVar;
        boolean z2;
        dkku dkkuVar;
        dkku dkkuVar2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        final ajmc ajmcVarD;
        boolean z7;
        ajlt ajltVar;
        boolean z8;
        eieu eieuVar2;
        ymx ymxVar2;
        boolean z9;
        boolean z10;
        auyl auylVarB;
        dkly dklyVar;
        ajlt ajltVarA2;
        ynk ynkVar;
        String strA;
        boolean z11;
        String strConcat;
        auyl auylVar;
        dkly dklyVar2;
        boolean z12;
        boolean z13;
        ajlt ajltVar2;
        String string;
        String string2;
        String strX;
        String str;
        String strX2;
        String strX3;
        char c;
        final ajlt ajltVar3;
        boolean zE;
        final ymx ymxVar3;
        ykf ykfVar;
        auyl auylVarB2;
        ?? r9;
        auyl auxqVar;
        dkkt dkktVarA;
        String string3;
        dkgu dkguVar;
        boolean zK;
        dkly dklyVar3;
        dkol dkolVar;
        fdae fdaeVarB;
        boolean z14;
        fdae ykyVar;
        List listC;
        fdat fdatVar;
        fdat fdatVar2;
        fdap fdapVar;
        String str2;
        fdae fdaeVar;
        dkkp dkkpVar;
        List listB;
        List list;
        final ykf ykfVar2;
        List listB2;
        List list2;
        dkpc dkpcVarA;
        Object obj;
        int i;
        ?? r15;
        auyl auxqVar2;
        zap zapVar;
        zap zapVar2;
        amwc amwcVarH;
        auyl auxqVar3;
        yly ylyVar2;
        fdpl fdplVar;
        fdpl auxqVar4;
        eieu eieuVarH = eiiy.h("MessageBubbleUiAdapterImpl#createUiDataFlow");
        try {
            ymxVar = ykoVar.a;
            ajltVarA = ymxVar.a();
            z = ykoVar.s;
            if (z) {
                try {
                    dkgvVarB = dkgv.b;
                } catch (Throwable th2) {
                    th = th2;
                    eieuVar = eieuVarH;
                }
            } else {
                dkgvVarB = ykm.b(ajltVarA);
            }
            dkgvVar = dkgvVarB;
            dkkhVarB = ymxVar.b();
            zF = ymxVar.f();
            ylyVar = this.m;
            z2 = ykoVar.b;
            ajltVarA.getClass();
            dkkhVarB.getClass();
            ajmc ajmcVarD2 = ajltVarA.d();
            if ((ajmcVarD2 instanceof ajlr) && z2 && (dkkhVarB == dkkh.b || dkkhVarB == dkkh.a)) {
                final boolean z15 = ((cwde) fdct.b(((ymr) ylyVar).g)) != null;
                final ResolvedRecipient resolvedRecipientA = ((ajlr) ajmcVarD2).a();
                fcww fcwwVar = new fcww((byte[]) null);
                fcwwVar.add(((ymr) ylyVar).a(resolvedRecipientA));
                fcwwVar.addAll(((ymr) ylyVar).f(resolvedRecipientA));
                List listA = fcva.a(fcwwVar);
                dklx dklxVar = new dklx(false, z15, true, 1);
                final ymr ymrVar = (ymr) ylyVar;
                fdap fdapVar2 = new fdap() { // from class: ylz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        boolean z16 = z15;
                        ymr ymrVar2 = ymrVar;
                        ResolvedRecipient resolvedRecipient = resolvedRecipientA;
                        kjb kjbVar = (kjb) obj2;
                        if (!z16 || kjbVar == null) {
                            ymrVar2.c.h(new agfu(resolvedRecipient));
                        } else {
                            cwdc cwdcVar = (cwdc) fdct.b(ymrVar2.h);
                            if (cwdcVar != null) {
                                cwdcVar.a(resolvedRecipient, kjbVar.a, 3);
                            }
                        }
                        return fctx.a;
                    }
                };
                final ymr ymrVar2 = (ymr) ylyVar;
                dkkuVar = new dkku(listA, 1, dklxVar, fdapVar2, new fdap() { // from class: ymb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        cwdc cwdcVar;
                        kjb kjbVar = (kjb) obj2;
                        if (z15 && kjbVar != null && (cwdcVar = (cwdc) fdct.b(ymrVar2.h)) != null) {
                            cwdcVar.d.f(kjbVar);
                        }
                        return fctx.a;
                    }
                }, 32);
            } else {
                dkkuVar = new dkku(null, 0, null, null, null, 63);
            }
            dkkuVar2 = dkkuVar;
            z3 = ykoVar.h;
            z4 = ykoVar.n;
            z5 = ykoVar.i;
            z6 = ykoVar.v;
            ajmcVarD = ymxVar.a().d();
            z7 = ajmcVarD instanceof amec;
        } catch (Throwable th3) {
            th = th3;
            eieuVar = eieuVarH;
        }
        try {
            if (!z7 || ((amec) ajmcVarD).a().b()) {
                ajltVar = ajltVarA;
                Optional optional = ((ymr) ylyVar).e;
                if (optional.isPresent()) {
                    try {
                        if (((ywx) optional.get()).b(ymxVar)) {
                        }
                        dklyVar = (dkly) ((auyn) auylVarB).a;
                        int iC = dklyVar.c();
                        ajltVarA2 = ymxVar2.a();
                        ynkVar = this.o;
                        strA = ynkVar.a(ymxVar2.a());
                        z11 = iC == 1 || iC == 2;
                        ajltVarA2.getClass();
                        strConcat = "";
                    } catch (Throwable th4) {
                        th = th4;
                        eieuVar2 = eieuVarH;
                        th = th;
                        eieuVar = eieuVar2;
                        throw th;
                    }
                    if (ajltVarA2 instanceof ajmy) {
                        StringBuilder sb = new StringBuilder();
                        if (((Boolean) ynkVar.c.b()).booleanValue() && ykm.p(ajltVarA2)) {
                            auylVar = auylVarB;
                            String string4 = ynkVar.a.getResources().getString(R.string.message_edited_talkback_announcement);
                            string4.getClass();
                            sb.append(string4.concat(" "));
                        } else {
                            auylVar = auylVarB;
                        }
                        if (ynk.b(ajltVarA2) && (ajltVarA2.d() instanceof ajmq)) {
                            ajmc ajmcVarD3 = ajltVarA2.d();
                            ajmcVarD3.getClass();
                            ajlq ajlqVarA = ((ajmq) ajmcVarD3).a();
                            boolean z16 = ajltVarA2.g() instanceof amwf;
                            dklyVar2 = dklyVar;
                            if (ajlqVarA == ajlq.DELIVERED) {
                                string2 = ynkVar.a.getResources().getString(R.string.message_status_conv2_delivered);
                                z12 = z9;
                            } else {
                                z12 = z9;
                                if (!((eoth) ((arar) ynkVar.d).a.b()).a("bugle.enable_a11y_content_description_read_by_list") || !z12) {
                                    z13 = z11;
                                    ajltVar2 = ajltVarA2;
                                    ajlq ajlqVar = ajlq.SEEN;
                                    if (ajlqVarA != ajlqVar) {
                                        string2 = (ajlqVarA == ajlqVar || z16) ? "" : ynkVar.a.getResources().getString(R.string.message_status_conv2_seen);
                                    } else if (z16) {
                                        string2 = ynkVar.a.getResources().getString(R.string.message_status_conv2_read);
                                    } else {
                                        z16 = false;
                                        if (ajlqVarA == ajlqVar) {
                                        }
                                    }
                                    throw th;
                                }
                                ajmc ajmcVarD4 = ajltVarA2.d();
                                ajmcVarD4.getClass();
                                ajmw ajmwVarB = ((ajmq) ajmcVarD4).b();
                                ekgb ekgbVarA = ajmwVarB.a();
                                if (ajmwVarB.b()) {
                                    string2 = ynkVar.a.getResources().getString(true != z16 ? R.string.message_status_conv2_seen_by_all : R.string.message_status_conv2_read_by_all);
                                    string2.getClass();
                                } else {
                                    int i2 = true != z16 ? R.string.message_status_conv2_seen_by_list : R.string.message_status_conv2_read_by_list;
                                    Context context = ynkVar.a;
                                    Integer numValueOf = Integer.valueOf(ekgbVarA.size());
                                    ekgbVarA.getClass();
                                    z13 = z11;
                                    ResolvedRecipient resolvedRecipient = (ResolvedRecipient) fcva.Q(ekgbVarA, 0);
                                    if (resolvedRecipient != null) {
                                        ajltVar2 = ajltVarA2;
                                        strX = resolvedRecipient.x(false);
                                    } else {
                                        ajltVar2 = ajltVarA2;
                                        strX = null;
                                    }
                                    ResolvedRecipient resolvedRecipient2 = (ResolvedRecipient) fcva.Q(ekgbVarA, 1);
                                    if (resolvedRecipient2 != null) {
                                        str = strX;
                                        strX2 = resolvedRecipient2.x(false);
                                    } else {
                                        str = strX;
                                        strX2 = null;
                                    }
                                    ResolvedRecipient resolvedRecipient3 = (ResolvedRecipient) fcva.Q(ekgbVarA, 2);
                                    if (resolvedRecipient3 != null) {
                                        strX3 = resolvedRecipient3.x(false);
                                        c = 0;
                                    } else {
                                        strX3 = null;
                                        c = 0;
                                    }
                                    Object[] objArr = new Object[8];
                                    objArr[c] = "count";
                                    objArr[1] = numValueOf;
                                    objArr[2] = "name_one";
                                    objArr[3] = str;
                                    objArr[4] = "name_two";
                                    objArr[5] = strX2;
                                    objArr[6] = "name_three";
                                    objArr[7] = strX3;
                                    string2 = qxq.b(context, i2, objArr);
                                }
                                string2.getClass();
                                if (string2.length() > 0) {
                                    sb.append(", ".concat(string2));
                                }
                            }
                            z13 = z11;
                            ajltVar2 = ajltVarA2;
                            string2.getClass();
                            if (string2.length() > 0) {
                            }
                        } else {
                            dklyVar2 = dklyVar;
                            z12 = z9;
                            z13 = z11;
                            ajltVar2 = ajltVarA2;
                        }
                        if (ynkVar.b.a()) {
                            String string5 = ajltVar2.w() ? ynkVar.a.getResources().getString(R.string.message_status_conv2_encrypted) : ynkVar.a.getResources().getString(R.string.message_status_conv2_unencrypted);
                            string5.getClass();
                            sb.append(", ".concat(string5));
                        } else if (ajltVar2.w()) {
                            String string6 = ynkVar.a.getResources().getString(R.string.metadata_encryption_status_conv2);
                            string6.getClass();
                            sb.append(", ".concat(string6));
                        }
                        string = sb.toString();
                    } else {
                        auylVar = auylVarB;
                        dklyVar2 = dklyVar;
                        z12 = z9;
                        z13 = z11;
                        ajltVar2 = ajltVarA2;
                        string = "";
                    }
                    if ((z13 || this.x.a()) && string.length() > 0) {
                        strConcat = ", ".concat(string);
                    }
                    String strConcat2 = strA.concat(strConcat);
                    ysa ysaVar = this.q;
                    amvr amvrVarG = ajltVar2.g();
                    zqk zqkVar = ykoVar.d;
                    boolean z17 = zqkVar.a;
                    ynj ynjVar = ykoVar.e;
                    bvdk bvdkVar = ykoVar.c;
                    dkgv dkgvVarB2 = z8 ? dkgv.b : ykm.b(ajltVar2);
                    boolean z18 = ykoVar.r;
                    boolean z19 = ykoVar.t;
                    boolean z20 = z10;
                    boolean z21 = z12;
                    auyl auylVarA = ysaVar.a(fdjxVar, new yrz(ajltVar2, amvrVarG, z17, ynjVar, z12, bvdkVar, dkgvVarB2, strConcat2, z18, z19, ykoVar.u, z20));
                    ajltVar3 = ajltVar;
                    auyl auylVarA2 = this.k.a(new yyq(ajltVar3, dkgvVar, zqkVar, ajltVar.i(), ymxVar2.e() && ykm.q(ajltVar)));
                    auyl auylVarB3 = this.j.b(fdjxVar, new yxg(ajltVar3));
                    fdap fdapVar3 = ykoVar.l;
                    ajmx ajmxVarE = ajltVar3.e();
                    auyl auylVarA3 = ajmxVarE == null ? this.n.a(fdjxVar, ajmxVarE, fdapVar3) : null;
                    if (((Boolean) this.w.b()).booleanValue() || !ykm.p(ymxVar2.a())) {
                        zE = ymxVar2.e();
                        boolean zR = ykm.r(ymxVar2.a());
                        ymxVar3 = ymxVar2;
                        boolean zIsAfter = ymxVar2.a().o().isAfter(this.r.f().minusSeconds(10L));
                        boolean z22 = dkkhVarB != dkkh.c || dkkhVarB == dkkh.d;
                        if (!zE && zR && zIsAfter) {
                            ynm ynmVar = this.e;
                            if (ynmVar.a) {
                                ynmVar.d();
                                ykfVar = new ykf(!z20, z22, false, new fdae() { // from class: yla
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        this.a.e.b();
                                        return fctx.a;
                                    }
                                });
                            }
                            if (ykoVar.j) {
                            }
                            if (ykoVar.o) {
                            }
                            auyl auylVar2 = auxqVar;
                            Optional optional2 = this.s;
                            if (optional2.isEmpty()) {
                            }
                            zby zbyVar = (zby) fdct.b(this.b);
                            if (zbyVar != null) {
                            }
                            zqm zqmVar = this.c;
                            auyl auylVarB4 = auyp.b(fdqq.a(new ylr(zqmVar.a())), true);
                            auyl auylVarB5 = auyp.b(anov.a(ajltVar3.m()), r9);
                            dkkq dkkqVar = z17 ? dkkq.a : zqmVar.e() ? dkkq.b : dkkq.c;
                            if (((Boolean) ((cczi) crbf.bE.get()).e()).booleanValue()) {
                                dkktVarA = r9;
                                ajltVar3.getClass();
                                string3 = ajltVar3.b().a().toString();
                                if (ajltVar3.g() instanceof amwf) {
                                }
                            }
                        } else {
                            boolean zQ = ykm.q(ymxVar3.a());
                            boolean zY = ymxVar3.a().y();
                            if (zE && zQ && !zY && zIsAfter) {
                                ynm ynmVar2 = this.e;
                                ynmVar2.c();
                                ynmVar2.d();
                                ykfVar = new ykf(!z20, z22, true, new fdae() { // from class: ylb
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        this.a.e.b();
                                        return fctx.a;
                                    }
                                });
                            }
                            if (ykoVar.j) {
                                auylVarB2 = this.p.b(ymxVar3, ykoVar.k, ykfVar != null);
                            } else {
                                auylVarB2 = null;
                            }
                            if (ykoVar.o) {
                                r9 = 0;
                                auxqVar = auyp.b(fdsn.b(this.E.a, new yln(null)), null);
                            } else {
                                r9 = 0;
                                auxqVar = new auxq(new fdae() { // from class: ylc
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        return null;
                                    }
                                });
                            }
                            auyl auylVar22 = auxqVar;
                            Optional optional22 = this.s;
                            auyl auylVarB6 = optional22.isEmpty() ? r9 : auyp.b(new yll(((yst) optional22.get()).a(ajltVar3), this), r9);
                            zby zbyVar2 = (zby) fdct.b(this.b);
                            auyl auylVarA4 = zbyVar2 != null ? zbyVar2.a(ajltVar3) : r9;
                            zqm zqmVar2 = this.c;
                            auyl auylVarB42 = auyp.b(fdqq.a(new ylr(zqmVar2.a())), true);
                            auyl auylVarB52 = auyp.b(anov.a(ajltVar3.m()), r9);
                            dkkq dkkqVar2 = z17 ? dkkq.a : zqmVar2.e() ? dkkq.b : dkkq.c;
                            if (!((Boolean) ((cczi) crbf.bE.get()).e()).booleanValue() || (amwcVarH = ajltVar3.h()) == null) {
                                dkktVarA = r9;
                                ajltVar3.getClass();
                                string3 = ajltVar3.b().a().toString();
                                boolean z23 = (ajltVar3.g() instanceof amwf) || (this.C.a() && (ajltVar3.g() instanceof amtr));
                                amvr amvrVarG2 = ajltVar3.g();
                                int i3 = ((amvrVarG2 instanceof amwf) || (amvrVarG2 instanceof amtr)) ? 1 : !(amvrVarG2 instanceof amva) ? 3 : 2;
                                boolean z24 = ykoVar.p;
                                dkguVar = new dkgu(dkktVarA, dkgvVar, dkkhVarB, zF, z23, i3, true == z24 ? r9 : dkkuVar2, yql.a(this.l, ajltVar3, r9, r9, 30), auylVarA3 == null ? (dkzl) auylVarA3.b() : r9, null, new dkgt(true, z20, crtr.f()));
                                anlb anlbVar = (anlb) ((auyn) auylVarB52).a;
                                zK = ykm.k(anlbVar);
                                dklyVar3 = !z24 ? dklyVar2 : null;
                                dkolVar = auylVarB2 == null ? (dkol) auylVarB2.b() : null;
                                fdaeVarB = ((dkgq) auylVarA.b()).b();
                                z14 = ykoVar.q;
                                ykyVar = !z14 ? new yky(this, ajltVar3, anlbVar) : new fdae() { // from class: yle
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        return false;
                                    }
                                };
                                listC = c(ajltVar3, anlbVar);
                                if (z14) {
                                    fdatVar = new fdat() { // from class: ylf
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdat
                                        public final Object a(Object obj2, Object obj3) {
                                            ((Integer) obj2).intValue();
                                            ((Integer) obj3).intValue();
                                            return false;
                                        }
                                    };
                                } else {
                                    final boolean z25 = ykoVar.g;
                                    fdatVar = new fdat() { // from class: yld
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdat
                                        public final Object a(Object obj2, Object obj3) {
                                            boolean z26;
                                            int iIntValue = ((Integer) obj2).intValue();
                                            int iIntValue2 = ((Integer) obj3).intValue();
                                            if (z25) {
                                                ymx ymxVar4 = ymxVar3;
                                                ylw ylwVar = this;
                                                ajlt ajltVarA3 = ymxVar4.a();
                                                zqy zqyVar = new zqy(iIntValue, iIntValue2);
                                                z26 = true;
                                                ylwVar.c.d(ajltVarA3, true, zqyVar);
                                            } else {
                                                z26 = false;
                                            }
                                            return Boolean.valueOf(z26);
                                        }
                                    };
                                }
                                fdatVar2 = fdatVar;
                                fdapVar = (z14 || auylVarB6 == null || (zapVar2 = (zap) ((auyn) auylVarB6).a) == null) ? null : zapVar2.a;
                                str2 = (auylVarB6 != null || (zapVar = (zap) ((auyn) auylVarB6).a) == null) ? null : zapVar.b;
                                boolean z26 = ykoVar.f;
                                this.d.isPresent();
                                fdaeVar = !z26 ? new fdae() { // from class: yli
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        ylw ylwVar = this.a;
                                        auvw.k(ylwVar.a, null, null, new ylo(ylwVar, ajltVar3, null), 3);
                                        return true;
                                    }
                                } : null;
                                Object objB = this.z.b();
                                objB.getClass();
                                dkkpVar = new dkkp(true, ((Number) objB).longValue(), this.u.a(), this.B.a(), this.D.a());
                                if (ykfVar == null) {
                                    ykfVar2 = ykfVar;
                                    list = fcvo.a;
                                } else {
                                    if (z20 && z14) {
                                        listB = fcva.b(ajltVar3.x() ? djrr.br : ajltVar3.w() ? djrr.cj : djrr.ck);
                                    } else {
                                        listB = fcvo.a;
                                    }
                                    list = listB;
                                    ykfVar2 = null;
                                }
                                listB2 = (ykfVar2 != null && z20 && !ykm.s(ajltVar3) && z14) ? fcva.b(ajltVar3.s()) : fcvo.a;
                                list2 = listB2;
                                if (this.y.a() || !z19) {
                                    dkpcVarA = null;
                                    Boolean bool = (Boolean) ((auyn) auylVarB42).a;
                                    obj = null;
                                    yki ykiVar = new yki(new dkkr(string3, list, list2, new fdae() { // from class: ylg
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdae
                                        public final Object invoke() {
                                            if (ykfVar2 != null) {
                                                return "";
                                            }
                                            String str3 = Instant.ofEpochMilli(ykm.a(ajltVar3)).atZone(ZoneId.systemDefault()).toLocalTime().format(DateTimeFormatter.ofPattern(true != DateFormat.is24HourFormat(this.i) ? "h:mm a" : "HH:mm"));
                                            str3.getClass();
                                            return str3;
                                        }
                                    }, null, null, dklyVar3, dkolVar, zK, fdaeVarB, ykyVar, fdatVar2, fdapVar, str2, fdaeVar, false, z21, null, new fdae() { // from class: ylh
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdae
                                        public final Object invoke() {
                                            zby zbyVar3 = (zby) fdct.b(this.a.b);
                                            if (zbyVar3 != null) {
                                                zbyVar3.b(ajltVar3);
                                            }
                                            return fctx.a;
                                        }
                                    }, bool.booleanValue(), dkkqVar2, dkkpVar, dkpcVarA, listC, dkguVar), (dkgq) auylVarA.b(), ajltVar3, ykfVar2, bool.booleanValue(), new ykh(true, (int) ((Number) this.v.b()).longValue()), z20);
                                    auyl[] auylVarArr = {auylVarA, auylVarA2, auylVarB3, auylVarA3, auylVarB2, auylVar, auylVar22, auylVarB6, auylVarA4, auylVarB42, auylVarB52, null};
                                    i = 0;
                                    while (true) {
                                        if (i >= 12) {
                                            break;
                                        }
                                        auyl auylVar3 = auylVarArr[i];
                                        if (auylVar3 != null && !(auylVar3 instanceof auxq)) {
                                            break;
                                        }
                                        i++;
                                        obj = obj;
                                    }
                                    fczl.a(eieuVar2, r15);
                                    return auxqVar2;
                                }
                                amvr amvrVarG3 = ajltVar3.g();
                                if (!(amvrVarG3 instanceof amwf) && !(amvrVarG3 instanceof amsy) && !(amvrVarG3 instanceof uin) && !(amvrVarG3 instanceof amvp) && !(amvrVarG3 instanceof uil)) {
                                    dkpcVarA = this.t.a(ajltVar3);
                                }
                                Boolean bool2 = (Boolean) ((auyn) auylVarB42).a;
                                obj = null;
                                yki ykiVar2 = new yki(new dkkr(string3, list, list2, new fdae() { // from class: ylg
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        if (ykfVar2 != null) {
                                            return "";
                                        }
                                        String str3 = Instant.ofEpochMilli(ykm.a(ajltVar3)).atZone(ZoneId.systemDefault()).toLocalTime().format(DateTimeFormatter.ofPattern(true != DateFormat.is24HourFormat(this.i) ? "h:mm a" : "HH:mm"));
                                        str3.getClass();
                                        return str3;
                                    }
                                }, null, null, dklyVar3, dkolVar, zK, fdaeVarB, ykyVar, fdatVar2, fdapVar, str2, fdaeVar, false, z21, null, new fdae() { // from class: ylh
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        zby zbyVar3 = (zby) fdct.b(this.a.b);
                                        if (zbyVar3 != null) {
                                            zbyVar3.b(ajltVar3);
                                        }
                                        return fctx.a;
                                    }
                                }, bool2.booleanValue(), dkkqVar2, dkkpVar, dkpcVarA, listC, dkguVar), (dkgq) auylVarA.b(), ajltVar3, ykfVar2, bool2.booleanValue(), new ykh(true, (int) ((Number) this.v.b()).longValue()), z20);
                                auyl[] auylVarArr2 = {auylVarA, auylVarA2, auylVarB3, auylVarA3, auylVarB2, auylVar, auylVar22, auylVarB6, auylVarA4, auylVarB42, auylVarB52, null};
                                i = 0;
                                while (true) {
                                    if (i >= 12) {
                                    }
                                    i++;
                                    obj = obj;
                                }
                                fczl.a(eieuVar2, r15);
                                return auxqVar2;
                            }
                            Object objB2 = this.A.b();
                            objB2.getClass();
                            zeb zebVar = (zeb) fdct.b((Optional) objB2);
                            if (zebVar != null) {
                                dkktVarA = zebVar.a(amwcVarH, ajltVar3.b());
                            }
                            ajltVar3.getClass();
                            string3 = ajltVar3.b().a().toString();
                            if (ajltVar3.g() instanceof amwf) {
                                amvr amvrVarG22 = ajltVar3.g();
                                if (amvrVarG22 instanceof amwf) {
                                    boolean z242 = ykoVar.p;
                                    dkguVar = new dkgu(dkktVarA, dkgvVar, dkkhVarB, zF, z23, i3, true == z242 ? r9 : dkkuVar2, yql.a(this.l, ajltVar3, r9, r9, 30), auylVarA3 == null ? (dkzl) auylVarA3.b() : r9, null, new dkgt(true, z20, crtr.f()));
                                    anlb anlbVar2 = (anlb) ((auyn) auylVarB52).a;
                                    zK = ykm.k(anlbVar2);
                                    if (!z242) {
                                    }
                                    if (auylVarB2 == null) {
                                    }
                                    fdaeVarB = ((dkgq) auylVarA.b()).b();
                                    z14 = ykoVar.q;
                                    ykyVar = !z14 ? new yky(this, ajltVar3, anlbVar2) : new fdae() { // from class: yle
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdae
                                        public final Object invoke() {
                                            return false;
                                        }
                                    };
                                    listC = c(ajltVar3, anlbVar2);
                                    if (z14) {
                                    }
                                    fdatVar2 = fdatVar;
                                    if (z14) {
                                        if (auylVarB6 != null) {
                                            boolean z262 = ykoVar.f;
                                            this.d.isPresent();
                                            if (!z262) {
                                            }
                                            Object objB3 = this.z.b();
                                            objB3.getClass();
                                            dkkpVar = new dkkp(true, ((Number) objB3).longValue(), this.u.a(), this.B.a(), this.D.a());
                                            if (ykfVar == null) {
                                            }
                                            if (ykfVar2 != null) {
                                                listB2 = fcvo.a;
                                            }
                                            list2 = listB2;
                                            if (this.y.a()) {
                                                dkpcVarA = null;
                                                Boolean bool22 = (Boolean) ((auyn) auylVarB42).a;
                                                obj = null;
                                                yki ykiVar22 = new yki(new dkkr(string3, list, list2, new fdae() { // from class: ylg
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.fdae
                                                    public final Object invoke() {
                                                        if (ykfVar2 != null) {
                                                            return "";
                                                        }
                                                        String str3 = Instant.ofEpochMilli(ykm.a(ajltVar3)).atZone(ZoneId.systemDefault()).toLocalTime().format(DateTimeFormatter.ofPattern(true != DateFormat.is24HourFormat(this.i) ? "h:mm a" : "HH:mm"));
                                                        str3.getClass();
                                                        return str3;
                                                    }
                                                }, null, null, dklyVar3, dkolVar, zK, fdaeVarB, ykyVar, fdatVar2, fdapVar, str2, fdaeVar, false, z21, null, new fdae() { // from class: ylh
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.fdae
                                                    public final Object invoke() {
                                                        zby zbyVar3 = (zby) fdct.b(this.a.b);
                                                        if (zbyVar3 != null) {
                                                            zbyVar3.b(ajltVar3);
                                                        }
                                                        return fctx.a;
                                                    }
                                                }, bool22.booleanValue(), dkkqVar2, dkkpVar, dkpcVarA, listC, dkguVar), (dkgq) auylVarA.b(), ajltVar3, ykfVar2, bool22.booleanValue(), new ykh(true, (int) ((Number) this.v.b()).longValue()), z20);
                                                auyl[] auylVarArr22 = {auylVarA, auylVarA2, auylVarB3, auylVarA3, auylVarB2, auylVar, auylVar22, auylVarB6, auylVarA4, auylVarB42, auylVarB52, null};
                                                i = 0;
                                                while (true) {
                                                    if (i >= 12) {
                                                    }
                                                    i++;
                                                    obj = obj;
                                                }
                                                fczl.a(eieuVar2, r15);
                                                return auxqVar2;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        throw th;
                    }
                    ymxVar3 = ymxVar2;
                    ykfVar = null;
                    if (ykoVar.j) {
                    }
                    if (ykoVar.o) {
                    }
                    auyl auylVar222 = auxqVar;
                    Optional optional222 = this.s;
                    if (optional222.isEmpty()) {
                    }
                    zby zbyVar22 = (zby) fdct.b(this.b);
                    if (zbyVar22 != null) {
                    }
                    zqm zqmVar22 = this.c;
                    auyl auylVarB422 = auyp.b(fdqq.a(new ylr(zqmVar22.a())), true);
                    auyl auylVarB522 = auyp.b(anov.a(ajltVar3.m()), r9);
                    dkkq dkkqVar22 = z17 ? dkkq.a : zqmVar22.e() ? dkkq.b : dkkq.c;
                    if (((Boolean) ((cczi) crbf.bE.get()).e()).booleanValue()) {
                    }
                    throw th;
                }
                z8 = z;
                eieuVar2 = eieuVarH;
                ymn ymnVar = new ymn(ymr.m(ymxVar), (ymr) ylyVar, ymxVar, z2, z3, z4, z5, z6);
                ymxVar2 = ymxVar;
                z9 = z2;
                z10 = z6;
                auylVarB = auyp.b(ymnVar, ((ymr) ylyVar).b(ymxVar2, z9, z3, z4, z5, fcvo.a, ymxVar2.a().j(), z10));
                dklyVar = (dkly) ((auyn) auylVarB).a;
                int iC2 = dklyVar.c();
                ajltVarA2 = ymxVar2.a();
                ynkVar = this.o;
                strA = ynkVar.a(ymxVar2.a());
                if (iC2 == 1) {
                    ajltVarA2.getClass();
                    strConcat = "";
                    if (ajltVarA2 instanceof ajmy) {
                    }
                    if (z13) {
                        strConcat = ", ".concat(string);
                        String strConcat22 = strA.concat(strConcat);
                        ysa ysaVar2 = this.q;
                        amvr amvrVarG4 = ajltVar2.g();
                        zqk zqkVar2 = ykoVar.d;
                        boolean z172 = zqkVar2.a;
                        ynj ynjVar2 = ykoVar.e;
                        bvdk bvdkVar2 = ykoVar.c;
                        dkgv dkgvVarB22 = z8 ? dkgv.b : ykm.b(ajltVar2);
                        boolean z182 = ykoVar.r;
                        boolean z192 = ykoVar.t;
                        boolean z202 = z10;
                        boolean z212 = z12;
                        auyl auylVarA5 = ysaVar2.a(fdjxVar, new yrz(ajltVar2, amvrVarG4, z172, ynjVar2, z12, bvdkVar2, dkgvVarB22, strConcat22, z182, z192, ykoVar.u, z202));
                    } else {
                        strConcat = ", ".concat(string);
                        String strConcat222 = strA.concat(strConcat);
                        ysa ysaVar22 = this.q;
                        amvr amvrVarG42 = ajltVar2.g();
                        zqk zqkVar22 = ykoVar.d;
                        boolean z1722 = zqkVar22.a;
                        ynj ynjVar22 = ykoVar.e;
                        bvdk bvdkVar22 = ykoVar.c;
                        dkgv dkgvVarB222 = z8 ? dkgv.b : ykm.b(ajltVar2);
                        boolean z1822 = ykoVar.r;
                        boolean z1922 = ykoVar.t;
                        boolean z2022 = z10;
                        boolean z2122 = z12;
                        auyl auylVarA52 = ysaVar22.a(fdjxVar, new yrz(ajltVar2, amvrVarG42, z1722, ynjVar22, z12, bvdkVar22, dkgvVarB222, strConcat222, z1822, z1922, ykoVar.u, z2022));
                        if (ymxVar2.e()) {
                            ajltVar3 = ajltVar;
                            auyl auylVarA22 = this.k.a(new yyq(ajltVar3, dkgvVar, zqkVar22, ajltVar.i(), ymxVar2.e() && ykm.q(ajltVar)));
                            auyl auylVarB32 = this.j.b(fdjxVar, new yxg(ajltVar3));
                            fdap fdapVar32 = ykoVar.l;
                            ajmx ajmxVarE2 = ajltVar3.e();
                            if (ajmxVarE2 == null) {
                            }
                            if (((Boolean) this.w.b()).booleanValue()) {
                                zE = ymxVar2.e();
                                boolean zR2 = ykm.r(ymxVar2.a());
                                ymxVar3 = ymxVar2;
                                boolean zIsAfter2 = ymxVar2.a().o().isAfter(this.r.f().minusSeconds(10L));
                                if (dkkhVarB != dkkh.c) {
                                    if (!zE) {
                                        boolean zQ2 = ykm.q(ymxVar3.a());
                                        boolean zY2 = ymxVar3.a().y();
                                        if (zE) {
                                            ykfVar = null;
                                            if (ykoVar.j) {
                                            }
                                            if (ykoVar.o) {
                                            }
                                            auyl auylVar2222 = auxqVar;
                                            Optional optional2222 = this.s;
                                            if (optional2222.isEmpty()) {
                                            }
                                            zby zbyVar222 = (zby) fdct.b(this.b);
                                            if (zbyVar222 != null) {
                                            }
                                            zqm zqmVar222 = this.c;
                                            auyl auylVarB4222 = auyp.b(fdqq.a(new ylr(zqmVar222.a())), true);
                                            auyl auylVarB5222 = auyp.b(anov.a(ajltVar3.m()), r9);
                                            dkkq dkkqVar222 = z1722 ? dkkq.a : zqmVar222.e() ? dkkq.b : dkkq.c;
                                            if (((Boolean) ((cczi) crbf.bE.get()).e()).booleanValue()) {
                                            }
                                        } else {
                                            ykfVar = null;
                                            if (ykoVar.j) {
                                            }
                                            if (ykoVar.o) {
                                            }
                                            auyl auylVar22222 = auxqVar;
                                            Optional optional22222 = this.s;
                                            if (optional22222.isEmpty()) {
                                            }
                                            zby zbyVar2222 = (zby) fdct.b(this.b);
                                            if (zbyVar2222 != null) {
                                            }
                                            zqm zqmVar2222 = this.c;
                                            auyl auylVarB42222 = auyp.b(fdqq.a(new ylr(zqmVar2222.a())), true);
                                            auyl auylVarB52222 = auyp.b(anov.a(ajltVar3.m()), r9);
                                            dkkq dkkqVar2222 = z1722 ? dkkq.a : zqmVar2222.e() ? dkkq.b : dkkq.c;
                                            if (((Boolean) ((cczi) crbf.bE.get()).e()).booleanValue()) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                throw th;
            }
            ajltVar = ajltVarA;
            throw th;
        } catch (Throwable th5) {
            fczl.a(eieuVar, th);
            throw th5;
        }
        Optional optional3 = ((ymr) ylyVar).e;
        if (optional3.isPresent()) {
            auxqVar3 = ((ywx) optional3.get()).a(ymxVar);
            ylyVar2 = ylyVar;
        } else {
            ylyVar2 = ylyVar;
            auxqVar3 = new auxq(new fdae() { // from class: ymg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    return fcvo.a;
                }
            });
        }
        fdpl fdplVarM = ymr.m(ymxVar);
        amec amecVar = z7 ? (amec) ajmcVarD : null;
        if (amecVar != null) {
            fdplVar = fdplVarM;
            auxqVar4 = new fdpb(new ymv(amecVar, null));
        } else {
            fdplVar = fdplVarM;
            auxqVar4 = new auxq(new fdae() { // from class: yms
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    return ajmcVarD;
                }
            });
        }
        z8 = z;
        eieuVar2 = eieuVarH;
        fdpl fdplVar2 = fdplVar;
        fdpl fdplVar3 = auxqVar4;
        ymo ymoVar = new ymo((ymr) ylyVar2, ymxVar, z2, z3, z4, z5, z6, null);
        ymxVar2 = ymxVar;
        z9 = z2;
        fdpl fdplVarA = fdud.a(fdplVar3, auxqVar3, fdplVar2, ymoVar);
        dkly dklyVarB = ((ymr) ylyVar2).b(ymxVar2, z9, z3, z4, z5, (List) auxqVar3.b(), ymxVar2.a().j(), z6);
        z10 = z6;
        auylVarB = auyp.b(fdplVarA, dklyVarB);
        dklyVar = (dkly) ((auyn) auylVarB).a;
        int iC22 = dklyVar.c();
        ajltVarA2 = ymxVar2.a();
        ynkVar = this.o;
        strA = ynkVar.a(ymxVar2.a());
        if (iC22 == 1) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final yki b(yki ykiVar, dkgq dkgqVar, dkny dknyVar, dknh dknhVar, dkzl dkzlVar, dkol dkolVar, dkly dklyVar, evxl evxlVar, zap zapVar, evxl evxlVar2, boolean z, anlb anlbVar, fdap fdapVar) {
        ajlt ajltVar = ykiVar.c;
        yky ykyVar = new yky(this, ajltVar, anlbVar);
        dkkr dkkrVar = ykiVar.a;
        dkgu dkguVar = dkkrVar.y;
        dkkt dkktVar = dkguVar.a;
        dkgv dkgvVar = dkguVar.b;
        dkkh dkkhVar = dkguVar.c;
        boolean z2 = dkguVar.d;
        boolean z3 = dkguVar.e;
        int i = dkguVar.k;
        dkgt dkgtVar = dkguVar.j;
        List listC = c(ajltVar, anlbVar);
        fdae fdaeVarB = dkgqVar.b();
        dkgu dkguVar2 = new dkgu(dkktVar, dkgvVar, dkkhVar, z2, z3, i, dkguVar.f, dkguVar.g, dkzlVar, fdapVar, dkgtVar);
        fdap fdapVar2 = zapVar != null ? zapVar.a : null;
        String str = zapVar != null ? zapVar.b : null;
        evxl evxlVar3 = evxlVar != null ? evxlVar : evxlVar2;
        String str2 = dkkrVar.a;
        List list = dkkrVar.b;
        List list2 = dkkrVar.c;
        fdae fdaeVar = dkkrVar.d;
        fdat fdatVar = dkkrVar.k;
        dkkq dkkqVar = dkkrVar.t;
        dkkp dkkpVar = dkkrVar.v;
        listC.getClass();
        dkpc dkpcVar = dkkrVar.w;
        fdae fdaeVar2 = dkkrVar.r;
        return yki.c(ykiVar, new dkkr(str2, list, list2, fdaeVar, dknyVar, dknhVar, dklyVar, dkolVar, dkkrVar.h, fdaeVarB, ykyVar, fdatVar, fdapVar2, str, dkkrVar.n, dkkrVar.o, dkkrVar.p, evxlVar3, fdaeVar2, z, dkkqVar, dkkpVar, dkpcVar, listC, dkguVar2), dkgqVar, 124);
    }
}
