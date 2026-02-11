package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.util.Log;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.internal.compat.quirk.ImageCaptureFailedForSpecificCombinationQuirk;
import androidx.camera.core.internal.compat.quirk.PreviewGreenTintQuirk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class brb implements ayv {
    public final bgz a;
    public final bqz b;
    public bdu d;
    public final big g;
    private final bnm i;
    private bdr m;
    private bvk n;
    private final azu o;
    private final azu p;
    private final brh r;
    public final List c = new ArrayList();
    private final List j = new ArrayList();
    public List e = Collections.EMPTY_LIST;
    public Range f = bms.h;
    public final Object h = new Object();
    private boolean k = true;
    private bjq l = null;
    private final brx q = new brx();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public brb(biu biuVar, bgy bgyVar, azu azuVar, azu azuVar2, brh brhVar, bnm bnmVar) {
        this.g = bgyVar.b;
        this.a = new bgz(biuVar, bgyVar);
        this.o = azuVar;
        this.p = azuVar2;
        this.i = bnmVar;
        this.b = l(bgyVar);
        this.r = brhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static Map d(Collection collection, bnm bnmVar, bnm bnmVar2, Range range) {
        bni bniVarF;
        HashMap map = new HashMap();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            bdr bdrVar = (bdr) it.next();
            if (bdrVar instanceof bvk) {
                bvk bvkVar = (bvk) bdrVar;
                bni bniVarF2 = new bce().b().f(false, bnmVar);
                if (bniVarF2 == null) {
                    bniVarF = null;
                } else {
                    bli bliVarB = bli.b(bniVarF2);
                    bliVarB.e(brm.n);
                    bniVarF = bvkVar.e(bliVarB).c();
                }
            } else {
                bniVarF = bdrVar.f(false, bnmVar);
            }
            bni bniVarF3 = bdrVar.f(true, bnmVar2);
            bli bliVarB2 = bniVarF3 != null ? bli.b(bniVarF3) : bli.a();
            bliVarB2.c(bni.v, range);
            map.put(bdrVar, new bra(bniVarF, bdrVar.e(bliVarB2).c()));
        }
        return map;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static boolean j(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (k((bdr) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean k(bdr bdrVar) {
        if (bdrVar != null) {
            if (bdrVar.l.t(bni.y)) {
                return bdrVar.l.l() == bnk.VIDEO_CAPTURE;
            }
            Objects.toString(bdrVar);
            Log.e("CameraUseCaseAdapter", bdrVar.toString().concat(" UseCase does not have capture type."));
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static bqz l(bgy bgyVar) {
        return new bqt(bgyVar.l().concat(""), ((bii) bgyVar.b).h);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static List m(List list, Collection collection) {
        ArrayList arrayList = new ArrayList(list);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            bdr bdrVar = (bdr) it.next();
            bdrVar.O(null);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ayy ayyVar = (ayy) it2.next();
                if (bdrVar.T(ayyVar.a)) {
                    lcg.d(bdrVar.p == null, bdrVar + " already has effect" + bdrVar.p);
                    bdrVar.O(ayyVar);
                    arrayList.remove(ayyVar);
                }
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean n() {
        boolean z;
        synchronized (this.h) {
            z = this.g.b() != null;
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean o(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            bdr bdrVar = (bdr) it.next();
            if (bdrVar instanceof bbf) {
                bni bniVar = bdrVar.l;
                bjo bjoVar = bkp.e;
                if (bniVar.t(bjoVar)) {
                    Integer num = (Integer) bniVar.m(bjoVar);
                    lcg.i(num);
                    if (num.intValue() == 2) {
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List a() {
        ArrayList arrayList;
        synchronized (this.h) {
            arrayList = new ArrayList(this.c);
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ayv
    public final ayx b() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ayv
    public final azd c() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        Object obj = this.h;
        synchronized (obj) {
            if (!this.k) {
                List list = this.j;
                if (!list.isEmpty()) {
                    this.a.B(this.g);
                }
                bgz bgzVar = this.a;
                bgzVar.o(list);
                synchronized (obj) {
                    bjq bjqVar = this.l;
                    if (bjqVar != null) {
                        bgzVar.b.o(bjqVar);
                    }
                    Iterator it = this.j.iterator();
                    while (it.hasNext()) {
                        ((bdr) it.next()).M();
                    }
                    this.k = true;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() {
        Object obj = this.h;
        synchronized (obj) {
            if (this.k) {
                bgz bgzVar = this.a;
                bgzVar.s(new ArrayList(this.j));
                synchronized (obj) {
                    bgw bgwVar = bgzVar.b;
                    this.l = bgwVar.f();
                    bgwVar.r();
                    this.k = false;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(Collection collection) {
        synchronized (this.h) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ((bdr) it.next()).P(null);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.c);
            linkedHashSet.removeAll(collection);
            i(linkedHashSet, false, false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(boolean z) {
        this.a.A(z);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[MOVE, MOVE]}, finally: {[MOVE] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0093, code lost:
    
        throw new java.lang.IllegalArgumentException("Ultra HDR image and Raw capture does not support for use with CameraEffect.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0145, code lost:
    
        if (r7 != false) goto L98;
     */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02ce A[Catch: all -> 0x091e, TryCatch #12 {, blocks: (B:4:0x0007, B:6:0x000f, B:7:0x0013, B:9:0x0019, B:18:0x0037, B:19:0x003e, B:20:0x003f, B:23:0x0046, B:24:0x004d, B:25:0x004e, B:46:0x0098, B:48:0x009e, B:98:0x0147, B:99:0x014a, B:51:0x00a6, B:53:0x00b4, B:55:0x00ba, B:57:0x00c2, B:60:0x00ca, B:62:0x00d0, B:64:0x00d8, B:67:0x00e0, B:69:0x00e4, B:71:0x00ea, B:73:0x00f2, B:76:0x00f9, B:85:0x0116, B:88:0x011e, B:89:0x0122, B:91:0x0128, B:93:0x0138, B:79:0x0101, B:80:0x0105, B:82:0x010b, B:101:0x014c, B:158:0x0219, B:159:0x021b, B:203:0x02c7, B:205:0x02ce, B:207:0x02d3, B:208:0x02dd, B:209:0x0309, B:210:0x030d, B:212:0x030f, B:213:0x0335, B:215:0x033b, B:217:0x034b, B:219:0x0355, B:221:0x0361, B:223:0x036b, B:225:0x0374, B:227:0x039f, B:228:0x03bb, B:229:0x03c2, B:230:0x03c3, B:231:0x03ca, B:232:0x03cb, B:233:0x03d2, B:234:0x03d3, B:235:0x03da, B:236:0x03db, B:238:0x0413, B:239:0x041d, B:242:0x0423, B:244:0x0427, B:246:0x042d, B:248:0x0435, B:250:0x043b, B:252:0x044b, B:254:0x0469, B:258:0x0475, B:262:0x0485, B:263:0x048c, B:264:0x048d, B:266:0x0497, B:268:0x04b9, B:269:0x04c5, B:271:0x04cb, B:273:0x04e3, B:274:0x04e7, B:275:0x04ee, B:276:0x04ef, B:277:0x04fe, B:279:0x0504, B:281:0x0514, B:283:0x051e, B:284:0x0529, B:285:0x0530, B:291:0x0547, B:292:0x054b, B:293:0x054d, B:402:0x07ae, B:404:0x07ca, B:405:0x07dc, B:406:0x07e0, B:408:0x07e6, B:409:0x07f2, B:411:0x07ff, B:412:0x0803, B:414:0x0809, B:416:0x0815, B:418:0x0821, B:428:0x086a, B:430:0x0874, B:421:0x0842, B:422:0x084a, B:424:0x0850, B:426:0x085c, B:431:0x0878, B:432:0x087c, B:434:0x0882, B:435:0x08aa, B:437:0x08ae, B:439:0x08b6, B:440:0x08ba, B:442:0x08c0, B:443:0x08ca, B:444:0x08e2, B:448:0x08e6, B:286:0x0531, B:287:0x053c, B:288:0x053d, B:289:0x0544, B:462:0x08f7, B:464:0x08fd, B:466:0x0907, B:467:0x090c, B:469:0x090e, B:454:0x08ee, B:475:0x0914, B:481:0x091a, B:484:0x091d, B:294:0x054e, B:296:0x0552, B:298:0x0558, B:302:0x056d, B:304:0x0587, B:308:0x0591, B:309:0x05ad, B:311:0x05b3, B:312:0x060a, B:382:0x06ee, B:383:0x0705, B:385:0x070b, B:386:0x072f, B:387:0x0733, B:389:0x0739, B:391:0x074e, B:392:0x0752, B:394:0x0758, B:396:0x0779, B:400:0x0782, B:401:0x07ad, B:315:0x0617, B:319:0x0632, B:322:0x0643, B:326:0x0651, B:376:0x06ab, B:377:0x06c9, B:378:0x06ca, B:379:0x06db, B:380:0x06e4, B:320:0x0638, B:321:0x063e, B:160:0x021c, B:162:0x0223, B:163:0x022d, B:167:0x0245, B:168:0x024b, B:170:0x0251, B:172:0x025b, B:175:0x0260, B:181:0x026c, B:183:0x0272, B:202:0x02c6, B:184:0x0289, B:185:0x028f, B:187:0x0295, B:189:0x029f, B:192:0x02a4, B:198:0x02b0, B:200:0x02b6, B:472:0x0911, B:164:0x022e, B:165:0x0242, B:102:0x014d, B:103:0x0152, B:121:0x018a, B:122:0x018e, B:124:0x0194, B:126:0x01a8, B:127:0x01ac, B:129:0x01b3, B:131:0x01b9, B:133:0x01bf, B:135:0x01c2, B:137:0x01c6, B:139:0x01d0, B:140:0x01d5, B:142:0x01d7, B:143:0x01e5, B:145:0x01eb, B:147:0x01f4, B:149:0x01fc, B:151:0x0206, B:153:0x0208, B:154:0x020b, B:155:0x020e, B:156:0x0217, B:478:0x0917, B:104:0x0153, B:105:0x015a, B:107:0x0160, B:109:0x016b, B:114:0x0178, B:119:0x0187, B:120:0x0189, B:117:0x0183, B:26:0x004f, B:28:0x0057, B:29:0x005b, B:31:0x0061, B:33:0x006b, B:35:0x0075, B:41:0x008c, B:42:0x0093, B:38:0x0085, B:43:0x0094), top: B:507:0x0007, inners: #1, #7, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02d3 A[Catch: all -> 0x091e, TryCatch #12 {, blocks: (B:4:0x0007, B:6:0x000f, B:7:0x0013, B:9:0x0019, B:18:0x0037, B:19:0x003e, B:20:0x003f, B:23:0x0046, B:24:0x004d, B:25:0x004e, B:46:0x0098, B:48:0x009e, B:98:0x0147, B:99:0x014a, B:51:0x00a6, B:53:0x00b4, B:55:0x00ba, B:57:0x00c2, B:60:0x00ca, B:62:0x00d0, B:64:0x00d8, B:67:0x00e0, B:69:0x00e4, B:71:0x00ea, B:73:0x00f2, B:76:0x00f9, B:85:0x0116, B:88:0x011e, B:89:0x0122, B:91:0x0128, B:93:0x0138, B:79:0x0101, B:80:0x0105, B:82:0x010b, B:101:0x014c, B:158:0x0219, B:159:0x021b, B:203:0x02c7, B:205:0x02ce, B:207:0x02d3, B:208:0x02dd, B:209:0x0309, B:210:0x030d, B:212:0x030f, B:213:0x0335, B:215:0x033b, B:217:0x034b, B:219:0x0355, B:221:0x0361, B:223:0x036b, B:225:0x0374, B:227:0x039f, B:228:0x03bb, B:229:0x03c2, B:230:0x03c3, B:231:0x03ca, B:232:0x03cb, B:233:0x03d2, B:234:0x03d3, B:235:0x03da, B:236:0x03db, B:238:0x0413, B:239:0x041d, B:242:0x0423, B:244:0x0427, B:246:0x042d, B:248:0x0435, B:250:0x043b, B:252:0x044b, B:254:0x0469, B:258:0x0475, B:262:0x0485, B:263:0x048c, B:264:0x048d, B:266:0x0497, B:268:0x04b9, B:269:0x04c5, B:271:0x04cb, B:273:0x04e3, B:274:0x04e7, B:275:0x04ee, B:276:0x04ef, B:277:0x04fe, B:279:0x0504, B:281:0x0514, B:283:0x051e, B:284:0x0529, B:285:0x0530, B:291:0x0547, B:292:0x054b, B:293:0x054d, B:402:0x07ae, B:404:0x07ca, B:405:0x07dc, B:406:0x07e0, B:408:0x07e6, B:409:0x07f2, B:411:0x07ff, B:412:0x0803, B:414:0x0809, B:416:0x0815, B:418:0x0821, B:428:0x086a, B:430:0x0874, B:421:0x0842, B:422:0x084a, B:424:0x0850, B:426:0x085c, B:431:0x0878, B:432:0x087c, B:434:0x0882, B:435:0x08aa, B:437:0x08ae, B:439:0x08b6, B:440:0x08ba, B:442:0x08c0, B:443:0x08ca, B:444:0x08e2, B:448:0x08e6, B:286:0x0531, B:287:0x053c, B:288:0x053d, B:289:0x0544, B:462:0x08f7, B:464:0x08fd, B:466:0x0907, B:467:0x090c, B:469:0x090e, B:454:0x08ee, B:475:0x0914, B:481:0x091a, B:484:0x091d, B:294:0x054e, B:296:0x0552, B:298:0x0558, B:302:0x056d, B:304:0x0587, B:308:0x0591, B:309:0x05ad, B:311:0x05b3, B:312:0x060a, B:382:0x06ee, B:383:0x0705, B:385:0x070b, B:386:0x072f, B:387:0x0733, B:389:0x0739, B:391:0x074e, B:392:0x0752, B:394:0x0758, B:396:0x0779, B:400:0x0782, B:401:0x07ad, B:315:0x0617, B:319:0x0632, B:322:0x0643, B:326:0x0651, B:376:0x06ab, B:377:0x06c9, B:378:0x06ca, B:379:0x06db, B:380:0x06e4, B:320:0x0638, B:321:0x063e, B:160:0x021c, B:162:0x0223, B:163:0x022d, B:167:0x0245, B:168:0x024b, B:170:0x0251, B:172:0x025b, B:175:0x0260, B:181:0x026c, B:183:0x0272, B:202:0x02c6, B:184:0x0289, B:185:0x028f, B:187:0x0295, B:189:0x029f, B:192:0x02a4, B:198:0x02b0, B:200:0x02b6, B:472:0x0911, B:164:0x022e, B:165:0x0242, B:102:0x014d, B:103:0x0152, B:121:0x018a, B:122:0x018e, B:124:0x0194, B:126:0x01a8, B:127:0x01ac, B:129:0x01b3, B:131:0x01b9, B:133:0x01bf, B:135:0x01c2, B:137:0x01c6, B:139:0x01d0, B:140:0x01d5, B:142:0x01d7, B:143:0x01e5, B:145:0x01eb, B:147:0x01f4, B:149:0x01fc, B:151:0x0206, B:153:0x0208, B:154:0x020b, B:155:0x020e, B:156:0x0217, B:478:0x0917, B:104:0x0153, B:105:0x015a, B:107:0x0160, B:109:0x016b, B:114:0x0178, B:119:0x0187, B:120:0x0189, B:117:0x0183, B:26:0x004f, B:28:0x0057, B:29:0x005b, B:31:0x0061, B:33:0x006b, B:35:0x0075, B:41:0x008c, B:42:0x0093, B:38:0x0085, B:43:0x0094), top: B:507:0x0007, inners: #1, #7, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0666 A[PHI: r4
      0x0666: PHI (r4v16 int) = (r4v15 int), (r4v23 int) binds: [B:333:0x065e, B:336:0x0665] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0669 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x030e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011e A[Catch: all -> 0x091e, TryCatch #12 {, blocks: (B:4:0x0007, B:6:0x000f, B:7:0x0013, B:9:0x0019, B:18:0x0037, B:19:0x003e, B:20:0x003f, B:23:0x0046, B:24:0x004d, B:25:0x004e, B:46:0x0098, B:48:0x009e, B:98:0x0147, B:99:0x014a, B:51:0x00a6, B:53:0x00b4, B:55:0x00ba, B:57:0x00c2, B:60:0x00ca, B:62:0x00d0, B:64:0x00d8, B:67:0x00e0, B:69:0x00e4, B:71:0x00ea, B:73:0x00f2, B:76:0x00f9, B:85:0x0116, B:88:0x011e, B:89:0x0122, B:91:0x0128, B:93:0x0138, B:79:0x0101, B:80:0x0105, B:82:0x010b, B:101:0x014c, B:158:0x0219, B:159:0x021b, B:203:0x02c7, B:205:0x02ce, B:207:0x02d3, B:208:0x02dd, B:209:0x0309, B:210:0x030d, B:212:0x030f, B:213:0x0335, B:215:0x033b, B:217:0x034b, B:219:0x0355, B:221:0x0361, B:223:0x036b, B:225:0x0374, B:227:0x039f, B:228:0x03bb, B:229:0x03c2, B:230:0x03c3, B:231:0x03ca, B:232:0x03cb, B:233:0x03d2, B:234:0x03d3, B:235:0x03da, B:236:0x03db, B:238:0x0413, B:239:0x041d, B:242:0x0423, B:244:0x0427, B:246:0x042d, B:248:0x0435, B:250:0x043b, B:252:0x044b, B:254:0x0469, B:258:0x0475, B:262:0x0485, B:263:0x048c, B:264:0x048d, B:266:0x0497, B:268:0x04b9, B:269:0x04c5, B:271:0x04cb, B:273:0x04e3, B:274:0x04e7, B:275:0x04ee, B:276:0x04ef, B:277:0x04fe, B:279:0x0504, B:281:0x0514, B:283:0x051e, B:284:0x0529, B:285:0x0530, B:291:0x0547, B:292:0x054b, B:293:0x054d, B:402:0x07ae, B:404:0x07ca, B:405:0x07dc, B:406:0x07e0, B:408:0x07e6, B:409:0x07f2, B:411:0x07ff, B:412:0x0803, B:414:0x0809, B:416:0x0815, B:418:0x0821, B:428:0x086a, B:430:0x0874, B:421:0x0842, B:422:0x084a, B:424:0x0850, B:426:0x085c, B:431:0x0878, B:432:0x087c, B:434:0x0882, B:435:0x08aa, B:437:0x08ae, B:439:0x08b6, B:440:0x08ba, B:442:0x08c0, B:443:0x08ca, B:444:0x08e2, B:448:0x08e6, B:286:0x0531, B:287:0x053c, B:288:0x053d, B:289:0x0544, B:462:0x08f7, B:464:0x08fd, B:466:0x0907, B:467:0x090c, B:469:0x090e, B:454:0x08ee, B:475:0x0914, B:481:0x091a, B:484:0x091d, B:294:0x054e, B:296:0x0552, B:298:0x0558, B:302:0x056d, B:304:0x0587, B:308:0x0591, B:309:0x05ad, B:311:0x05b3, B:312:0x060a, B:382:0x06ee, B:383:0x0705, B:385:0x070b, B:386:0x072f, B:387:0x0733, B:389:0x0739, B:391:0x074e, B:392:0x0752, B:394:0x0758, B:396:0x0779, B:400:0x0782, B:401:0x07ad, B:315:0x0617, B:319:0x0632, B:322:0x0643, B:326:0x0651, B:376:0x06ab, B:377:0x06c9, B:378:0x06ca, B:379:0x06db, B:380:0x06e4, B:320:0x0638, B:321:0x063e, B:160:0x021c, B:162:0x0223, B:163:0x022d, B:167:0x0245, B:168:0x024b, B:170:0x0251, B:172:0x025b, B:175:0x0260, B:181:0x026c, B:183:0x0272, B:202:0x02c6, B:184:0x0289, B:185:0x028f, B:187:0x0295, B:189:0x029f, B:192:0x02a4, B:198:0x02b0, B:200:0x02b6, B:472:0x0911, B:164:0x022e, B:165:0x0242, B:102:0x014d, B:103:0x0152, B:121:0x018a, B:122:0x018e, B:124:0x0194, B:126:0x01a8, B:127:0x01ac, B:129:0x01b3, B:131:0x01b9, B:133:0x01bf, B:135:0x01c2, B:137:0x01c6, B:139:0x01d0, B:140:0x01d5, B:142:0x01d7, B:143:0x01e5, B:145:0x01eb, B:147:0x01f4, B:149:0x01fc, B:151:0x0206, B:153:0x0208, B:154:0x020b, B:155:0x020e, B:156:0x0217, B:478:0x0917, B:104:0x0153, B:105:0x015a, B:107:0x0160, B:109:0x016b, B:114:0x0178, B:119:0x0187, B:120:0x0189, B:117:0x0183, B:26:0x004f, B:28:0x0057, B:29:0x005b, B:31:0x0061, B:33:0x006b, B:35:0x0075, B:41:0x008c, B:42:0x0093, B:38:0x0085, B:43:0x0094), top: B:507:0x0007, inners: #1, #7, #9, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0145  */
    /* JADX WARN: Type inference failed for: r8v7, types: [bjq, bma] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Collection collection, boolean z, boolean z2) {
        bvk bvkVar;
        ArrayList<bdr> arrayList;
        int iIntValue;
        bdr bdrVarB;
        Collection collection2;
        ArrayList<bdr> arrayList2;
        ArrayList<bdr> arrayList3;
        ArrayList arrayList4;
        bms bmsVar;
        bjq bjqVarF;
        boolean z3;
        boolean z4;
        Rect rectE;
        Iterator it;
        Map map;
        ArrayList arrayList5;
        boolean z5;
        boolean z6;
        Collection<bdr> collection3 = collection;
        Object obj = this.h;
        synchronized (obj) {
            if (n()) {
                Iterator it2 = collection3.iterator();
                while (it2.hasNext()) {
                    azv azvVarG = ((bdr) it2.next()).l.g();
                    int i = azvVarG.i;
                    int i2 = azvVarG.h;
                    boolean z7 = (i2 == 1 || i2 == 0) ? false : true;
                    if (i == 10 || z7) {
                        throw new IllegalArgumentException("Extensions are only supported for use with standard dynamic range.");
                    }
                }
                if (o(collection3)) {
                    throw new IllegalArgumentException("Extensions are not supported for use with Raw image capture.");
                }
            }
            synchronized (obj) {
                if (!this.e.isEmpty()) {
                    Iterator it3 = collection3.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            bdr bdrVar = (bdr) it3.next();
                            if (bdrVar instanceof bbf) {
                                bni bniVar = bdrVar.l;
                                bjo bjoVar = bkp.e;
                                if (bniVar.t(bjoVar)) {
                                    Integer num = (Integer) bniVar.m(bjoVar);
                                    lcg.i(num);
                                    if (num.intValue() == 1) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else if (!o(collection3)) {
                        }
                    }
                }
            }
        }
        if (!z) {
            if (!n() || !j(collection3)) {
                brx brxVar = this.q;
                String strL = this.a.a.l();
                if (brxVar.a != null) {
                    if (ImageCaptureFailedForSpecificCombinationQuirk.a()) {
                        if (strL.equals("1") && ImageCaptureFailedForSpecificCombinationQuirk.c(collection3)) {
                        }
                    } else if (ImageCaptureFailedForSpecificCombinationQuirk.b() && strL.equals("1") && ImageCaptureFailedForSpecificCombinationQuirk.c(collection3)) {
                    }
                } else if (brxVar.b != null && PreviewGreenTintQuirk.a() && fdbq.f(strL, "0") && collection3.size() == 2) {
                    if (collection3.isEmpty()) {
                        z5 = false;
                        if (collection3.isEmpty()) {
                            for (bdr bdrVar2 : collection3) {
                                if (bdrVar2.l.t(bni.y) && bdrVar2.l.l() == bnk.VIDEO_CAPTURE) {
                                    z6 = true;
                                    break;
                                }
                            }
                            z6 = false;
                            if (z5) {
                            }
                        } else {
                            z6 = false;
                            if (z5) {
                            }
                        }
                    } else {
                        Iterator it4 = collection3.iterator();
                        while (it4.hasNext()) {
                            if (((bdr) it4.next()) instanceof bch) {
                                z5 = true;
                                break;
                            }
                        }
                        z5 = false;
                        if (collection3.isEmpty()) {
                        }
                    }
                }
            }
            i(collection3, true, false);
            return;
        }
        synchronized (obj) {
            HashSet<bdr> hashSet = new HashSet();
            synchronized (obj) {
                ayy ayyVar = null;
                for (ayy ayyVar2 : this.e) {
                    int i3 = 0;
                    for (int i4 = ayyVar2.a; i4 != 0; i4 >>= 1) {
                        i3 += i4 & 1;
                    }
                    if (i3 > 1) {
                        lcg.d(ayyVar == null, "Can only have one sharing effect.");
                        ayyVar = ayyVar2;
                    }
                }
                int i5 = ayyVar == null ? 0 : ayyVar.a;
                if (z) {
                    i5 |= 3;
                }
                for (bdr bdrVar3 : collection3) {
                    lcg.b(!(bdrVar3 instanceof bvk), "Only support one level of sharing for now.");
                    if (bdrVar3.T(i5)) {
                        hashSet.add(bdrVar3);
                    }
                }
                if (hashSet.size() >= 2 || (n() && j(hashSet))) {
                    bvk bvkVar2 = this.n;
                    if (bvkVar2 == null || !bvkVar2.c().equals(hashSet)) {
                        int[] iArr = {1, 2, 4};
                        HashSet hashSet2 = new HashSet();
                        loop24: for (bdr bdrVar4 : hashSet) {
                            for (int i6 = 0; i6 < 3; i6++) {
                                int i7 = iArr[i6];
                                if (bdrVar4.T(i7)) {
                                    Integer numValueOf = Integer.valueOf(i7);
                                    if (!hashSet2.contains(numValueOf)) {
                                        hashSet2.add(numValueOf);
                                    }
                                }
                            }
                        }
                        bvkVar = new bvk(this.a, hashSet, this.i);
                    } else {
                        bvkVar = this.n;
                        bvkVar.getClass();
                    }
                }
                bvkVar = null;
                break loop24;
            }
        }
        Object obj2 = this.h;
        synchronized (obj2) {
            arrayList = new ArrayList(collection3);
            if (bvkVar != null) {
                arrayList.add(bvkVar);
                arrayList.removeAll(bvkVar.c());
            }
            synchronized (obj2) {
                big bigVar = this.g;
                int i8 = bie.a;
                iIntValue = ((Integer) blz.c(bigVar, big.b, 0)).intValue();
            }
            ArrayList arrayList6 = new ArrayList(collection3);
            if (bdrVarB != null) {
                arrayList6.add(bdrVarB);
            }
            if (bvkVar != null) {
                arrayList6.add(bvkVar);
                arrayList6.removeAll(bvkVar.c());
            }
            ArrayList arrayList7 = new ArrayList(arrayList6);
            List list = this.j;
            arrayList7.removeAll(list);
            ArrayList<bdr> arrayList8 = new ArrayList(arrayList6);
            arrayList8.retainAll(list);
            ArrayList arrayList9 = new ArrayList(list);
            arrayList9.removeAll(arrayList6);
            big bigVar2 = this.g;
            Map mapD = d(arrayList7, bigVar2.a(), this.i, this.f);
            Map map2 = Collections.EMPTY_MAP;
            try {
                brh brhVar = this.r;
                synchronized (this.h) {
                    try {
                    } finally {
                        th = th;
                        collection2 = collection3;
                        while (true) {
                            try {
                                try {
                                    break;
                                } catch (IllegalArgumentException e) {
                                    e = e;
                                    if (!z || n() || !this.f.equals(bms.h)) {
                                        throw e;
                                    }
                                    i(collection2, true, false);
                                    return;
                                }
                            } catch (Throwable th) {
                                th = th;
                            }
                        }
                    }
                }
                bgy bgyVar = this.a.a;
                Range range = this.f;
                range.getClass();
                ArrayList arrayList10 = new ArrayList();
                String strL2 = bgyVar.l();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                bdr bdrVar5 = bdrVarB;
                for (bdr bdrVar6 : arrayList8) {
                    try {
                        bvk bvkVar3 = bvkVar;
                        bdr bdrVar7 = bdrVar5;
                        bms bmsVar2 = bdrVar6.m;
                        if (bmsVar2 == null) {
                            throw new IllegalArgumentException("Attached stream spec cannot be null for already attached use cases.");
                        }
                        Map map3 = mapD;
                        apm apmVar = ((bri) brhVar).b;
                        if (apmVar == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        ArrayList arrayList11 = arrayList9;
                        int iY = bdrVar6.y();
                        Size sizeD = bdrVar6.D();
                        if (sizeD == null) {
                            throw new IllegalArgumentException("Attached surface resolution cannot be null for already attached use cases.");
                        }
                        asj asjVar = (asj) apmVar.a.get(strL2);
                        bmv bmvVarE = asjVar != null ? asjVar.e(iY, sizeD) : null;
                        bmvVarE.getClass();
                        int iY2 = bdrVar6.y();
                        Size sizeD2 = bdrVar6.D();
                        sizeD2.getClass();
                        azv azvVarE = bmsVar2.e();
                        List listB = bvk.b(bdrVar6);
                        bjq bjqVarF2 = bmsVar2.f();
                        Range rangeE = bdrVar6.l.e(null);
                        Range rangeF = bdrVar6.l.f(bms.h);
                        if (rangeF == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        bhb bhbVar = new bhb(bmvVarE, iY2, sizeD2, azvVarE, listB, bjqVarF2, rangeE, rangeF);
                        arrayList10.add(bhbVar);
                        linkedHashMap2.put(bhbVar, bdrVar6);
                        linkedHashMap.put(bdrVar6, bmsVar2);
                        collection3 = collection;
                        bdrVar5 = bdrVar7;
                        bvkVar = bvkVar3;
                        mapD = map3;
                        arrayList9 = arrayList11;
                    } catch (IllegalArgumentException e2) {
                        e = e2;
                        collection2 = collection;
                        if (!z) {
                        }
                        throw e;
                    }
                }
                Map map4 = mapD;
                bvk bvkVar4 = bvkVar;
                bdr bdrVar8 = bdrVar5;
                ArrayList arrayList12 = arrayList9;
                Pair pair = new Pair(linkedHashMap, linkedHashMap2);
                Object obj3 = pair.first;
                obj3.getClass();
                Map map5 = (Map) obj3;
                Object obj4 = pair.second;
                obj4.getClass();
                Map map6 = (Map) obj4;
                Map mapD2 = d(arrayList7, bigVar2.a(), ((bri) brhVar).a, range);
                String strL3 = bgyVar.l();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                if (arrayList7.isEmpty()) {
                    arrayList2 = arrayList7;
                } else {
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                    HashMap map7 = new HashMap();
                    try {
                        rectE = bgyVar.e();
                    } catch (NullPointerException unused) {
                        rectE = null;
                    }
                    brj brjVar = new brj(bgyVar, rectE != null ? boy.i(rectE) : null);
                    Iterator it5 = arrayList7.iterator();
                    while (true) {
                        boolean z8 = false;
                        while (it5.hasNext()) {
                            it = it5;
                            bdr bdrVar9 = (bdr) it5.next();
                            Object obj5 = mapD2.get(bdrVar9);
                            if (obj5 == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            map = mapD2;
                            bra braVar = (bra) obj5;
                            arrayList5 = arrayList7;
                            bni bniVarG = bdrVar9.G(bgyVar, braVar.a, braVar.b);
                            linkedHashMap4.put(bniVarG, bdrVar9);
                            map7.put(bniVarG, brjVar.c(bniVarG));
                            if ((bdrVar9 instanceof bch) || (bdrVar9 instanceof bvk)) {
                                if (bniVarG.b() == 2) {
                                    z8 = true;
                                }
                            }
                            arrayList7 = arrayList5;
                            it5 = it;
                            mapD2 = map;
                        }
                        arrayList2 = arrayList7;
                        apm apmVar2 = ((bri) brhVar).b;
                        if (apmVar2 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        ArrayList arrayList13 = new ArrayList(map6.keySet());
                        boolean zJ = j(arrayList2);
                        lcg.b(!map7.isEmpty(), "No new use cases to be bound.");
                        asj asjVar2 = (asj) apmVar2.a.get(strL3);
                        if (asjVar2 == null) {
                            throw new IllegalArgumentException("No such camera id in supported combination list: ".concat(strL3));
                        }
                        Pair pairD = asjVar2.d(arrayList13, map7, z8, zJ);
                        for (Map.Entry entry : linkedHashMap4.entrySet()) {
                            Object value = entry.getValue();
                            Object obj6 = ((Map) pairD.first).get(entry.getKey());
                            if (obj6 == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            linkedHashMap3.put(value, obj6);
                        }
                        Object obj7 = pairD.second;
                        obj7.getClass();
                        for (Map.Entry entry2 : ((Map) obj7).entrySet()) {
                            if (map6.containsKey(entry2.getKey())) {
                                Object obj8 = map6.get(entry2.getKey());
                                if (obj8 == null) {
                                    throw new IllegalArgumentException("Required value was null.");
                                }
                                Object value2 = entry2.getValue();
                                value2.getClass();
                                linkedHashMap3.put(obj8, value2);
                            }
                        }
                        arrayList7 = arrayList5;
                        it5 = it;
                        mapD2 = map;
                    }
                }
                Map mapJ = fcwa.j(map5, linkedHashMap3);
                synchronized (this.h) {
                    if (this.d == null || arrayList6.isEmpty()) {
                        arrayList3 = arrayList6;
                    } else {
                        bgy bgyVar2 = this.a.a;
                        int iA = bgyVar2.a();
                        Integer.valueOf(iA).getClass();
                        boolean z9 = iA == 0;
                        Rect rectE2 = bgyVar2.e();
                        bdu bduVar = this.d;
                        Rational rational = bduVar.b;
                        int iC = bgyVar2.c(bduVar.c);
                        bdu bduVar2 = this.d;
                        int i9 = bduVar2.a;
                        int i10 = bduVar2.d;
                        lcg.b(rectE2.width() > 0 && rectE2.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
                        RectF rectF = new RectF(rectE2);
                        HashMap map8 = new HashMap();
                        RectF rectF2 = new RectF(rectE2);
                        for (Iterator it6 = mapJ.entrySet().iterator(); it6.hasNext(); it6 = it6) {
                            Map.Entry entry3 = (Map.Entry) it6.next();
                            Matrix matrix = new Matrix();
                            boolean z10 = z9;
                            ArrayList arrayList14 = arrayList6;
                            RectF rectF3 = new RectF(0.0f, 0.0f, ((bms) entry3.getValue()).d().getWidth(), ((bms) entry3.getValue()).d().getHeight());
                            matrix.setRectToRect(rectF3, rectF, Matrix.ScaleToFit.CENTER);
                            map8.put((bdr) entry3.getKey(), matrix);
                            RectF rectF4 = new RectF();
                            matrix.mapRect(rectF4, rectF3);
                            rectF2.intersect(rectF4);
                            z9 = z10;
                            arrayList6 = arrayList14;
                        }
                        boolean z11 = z9;
                        arrayList3 = arrayList6;
                        Rational rationalB = bsc.b(iC, rational);
                        if (i9 != 3) {
                            Matrix matrix2 = new Matrix();
                            RectF rectF5 = new RectF(0.0f, 0.0f, rationalB.getNumerator(), rationalB.getDenominator());
                            if (i9 == 0) {
                                matrix2.setRectToRect(rectF5, rectF2, Matrix.ScaleToFit.START);
                            } else if (i9 != 1) {
                                matrix2.setRectToRect(rectF5, rectF2, Matrix.ScaleToFit.END);
                            } else {
                                matrix2.setRectToRect(rectF5, rectF2, Matrix.ScaleToFit.CENTER);
                            }
                            RectF rectF6 = new RectF();
                            matrix2.mapRect(rectF6, rectF5);
                            boolean z12 = z11 ^ (i10 == 1);
                            if (iC != 0) {
                                z3 = false;
                                if (iC != 90) {
                                    z4 = false;
                                    if (z3 || z4) {
                                        rectF2 = rectF6;
                                    } else {
                                        boolean z13 = iC == 0 && z12;
                                        boolean z14 = iC == 270 && !z12;
                                        if (z13 || z14) {
                                            rectF2 = brp.a(rectF6, rectF2.centerX());
                                        } else {
                                            boolean z15 = iC == 90 && !z12;
                                            boolean z16 = iC == 180 && z12;
                                            if (z15 || z16) {
                                                rectF2 = brp.b(rectF6, rectF2.centerY());
                                            } else {
                                                boolean z17 = iC == 180 && !z12;
                                                boolean z18 = iC == 270 && z12;
                                                if (!z17 && !z18) {
                                                    throw new IllegalArgumentException("Invalid argument: mirrored " + z12 + " rotation " + iC);
                                                }
                                                rectF2 = brp.a(brp.b(rectF6, rectF2.centerY()), rectF2.centerX());
                                            }
                                        }
                                    }
                                } else if (z12) {
                                    iC = 90;
                                    z4 = true;
                                    if (z3) {
                                        rectF2 = rectF6;
                                    }
                                } else {
                                    iC = 90;
                                    z4 = false;
                                    if (z3) {
                                    }
                                }
                            } else if (z12) {
                                iC = 0;
                                z3 = false;
                                if (iC != 90) {
                                }
                            } else {
                                iC = 0;
                                z3 = true;
                                if (iC != 90) {
                                }
                            }
                        }
                        HashMap map9 = new HashMap();
                        RectF rectF7 = new RectF();
                        Matrix matrix3 = new Matrix();
                        for (Map.Entry entry4 : map8.entrySet()) {
                            ((Matrix) entry4.getValue()).invert(matrix3);
                            matrix3.mapRect(rectF7, rectF2);
                            Rect rect = new Rect();
                            rectF7.round(rect);
                            map9.put((bdr) entry4.getKey(), rect);
                        }
                        for (bdr bdrVar10 : arrayList3) {
                            Rect rect2 = (Rect) map9.get(bdrVar10);
                            lcg.i(rect2);
                            bdrVar10.l(rect2);
                        }
                    }
                    for (bdr bdrVar11 : arrayList3) {
                        Rect rectE3 = this.a.a.e();
                        bms bmsVar3 = (bms) mapJ.get(bdrVar11);
                        lcg.i(bmsVar3);
                        Size sizeD3 = bmsVar3.d();
                        lcg.b(rectE3.width() > 0 && rectE3.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
                        RectF rectF8 = new RectF(rectE3);
                        Matrix matrix4 = new Matrix();
                        matrix4.setRectToRect(new RectF(0.0f, 0.0f, sizeD3.getWidth(), sizeD3.getHeight()), rectF8, Matrix.ScaleToFit.CENTER);
                        matrix4.invert(matrix4);
                        bdrVar11.k(matrix4);
                    }
                }
                ArrayList arrayList15 = arrayList3;
                List listM = m(this.e, arrayList15);
                ArrayList arrayList16 = new ArrayList(collection);
                arrayList16.removeAll(arrayList15);
                List listM2 = m(listM, arrayList16);
                if (listM2.size() > 0) {
                    Objects.toString(listM2);
                    bbs.f("CameraUseCaseAdapter", "Unused effects: ".concat(listM2.toString()));
                }
                Iterator it7 = arrayList12.iterator();
                while (it7.hasNext()) {
                    ((bdr) it7.next()).Q(this.a);
                }
                bgz bgzVar = this.a;
                bgzVar.s(arrayList12);
                if (arrayList12.isEmpty()) {
                    for (bdr bdrVar12 : arrayList8) {
                        if (mapJ.containsKey(bdrVar12) && (bjqVarF = (bmsVar = (bms) mapJ.get(bdrVar12)).f()) != null) {
                            bml bmlVar = bdrVar12.q;
                            ?? F = bmsVar.f();
                            bjq bjqVarC = bmlVar.c();
                            if (blz.f(F).size() == bmlVar.c().s().size()) {
                                for (bjo bjoVar2 : blz.f(F)) {
                                    if (!bjqVarC.t(bjoVar2) || !j$.util.Objects.equals(bjqVarC.m(bjoVar2), blz.b(F, bjoVar2))) {
                                    }
                                }
                            }
                            bdrVar12.m = bdrVar12.d(bjqVarF);
                            if (this.k) {
                                bgzVar.x(bdrVar12);
                            }
                        }
                    }
                }
                for (bdr bdrVar13 : arrayList2) {
                    Map map10 = map4;
                    bra braVar2 = (bra) map10.get(bdrVar13);
                    braVar2.getClass();
                    bdrVar13.W(bgzVar, braVar2.a, braVar2.b);
                    bms bmsVar4 = (bms) mapJ.get(bdrVar13);
                    lcg.i(bmsVar4);
                    bdrVar13.S(bmsVar4, null);
                    map4 = map10;
                }
                if (this.k) {
                    arrayList4 = arrayList2;
                    bgzVar.o(arrayList4);
                } else {
                    arrayList4 = arrayList2;
                }
                Iterator it8 = arrayList4.iterator();
                while (it8.hasNext()) {
                    ((bdr) it8.next()).M();
                }
                List list2 = this.c;
                list2.clear();
                list2.addAll(collection);
                List list3 = this.j;
                list3.clear();
                list3.addAll(arrayList15);
                this.m = bdrVar8;
                this.n = bvkVar4;
                return;
            } catch (IllegalArgumentException e3) {
                e = e3;
            }
        }
        if (iIntValue == 1) {
            boolean z19 = false;
            boolean z20 = false;
            for (bdr bdrVar14 : arrayList) {
                if ((bdrVar14 instanceof bch) || (bdrVar14 instanceof bvk)) {
                    z20 = true;
                } else if (bdrVar14 instanceof bbf) {
                    z19 = true;
                }
            }
            if (!z19 || z20) {
                boolean z21 = false;
                boolean z22 = false;
                for (bdr bdrVar15 : arrayList) {
                    if ((bdrVar15 instanceof bch) || (bdrVar15 instanceof bvk)) {
                        z21 = true;
                    } else if (bdrVar15 instanceof bbf) {
                        z22 = true;
                    }
                }
                if (!z21 || z22) {
                    bdrVarB = null;
                } else {
                    bdr bdrVar16 = this.m;
                    boolean z23 = bdrVar16 instanceof bbf;
                    bdrVarB = bdrVar16;
                    if (!z23) {
                        bax baxVar = new bax();
                        baxVar.k("ImageCapture-Extra");
                        bdrVarB = baxVar.b();
                    }
                }
            } else {
                bdr bdrVar17 = this.m;
                boolean z24 = bdrVar17 instanceof bch;
                bdrVarB = bdrVar17;
                if (!z24) {
                    bce bceVar = new bce();
                    bceVar.k("Preview-Extra");
                    bch bchVarB = bceVar.b();
                    bchVarB.a(new bcg() { // from class: bqx
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.bcg
                        public final void a(bdp bdpVar) {
                            final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
                            Size size = bdpVar.c;
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                            surfaceTexture.detachFromGLContext();
                            final Surface surface = new Surface(surfaceTexture);
                            bdpVar.b(surface, bpc.a(), new lbz() { // from class: bqw
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.lbz
                                public final void accept(Object obj9) {
                                    surface.release();
                                    surfaceTexture.release();
                                }
                            });
                        }
                    });
                    bdrVarB = bchVarB;
                }
            }
            ArrayList arrayList62 = new ArrayList(collection3);
            if (bdrVarB != null) {
            }
            if (bvkVar != null) {
            }
            ArrayList arrayList72 = new ArrayList(arrayList62);
            List list4 = this.j;
            arrayList72.removeAll(list4);
            ArrayList<bdr> arrayList82 = new ArrayList(arrayList62);
            arrayList82.retainAll(list4);
            ArrayList arrayList92 = new ArrayList(list4);
            arrayList92.removeAll(arrayList62);
            big bigVar22 = this.g;
            Map mapD3 = d(arrayList72, bigVar22.a(), this.i, this.f);
            Map map22 = Collections.EMPTY_MAP;
            brh brhVar2 = this.r;
            synchronized (this.h) {
            }
        }
    }
}
