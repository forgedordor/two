package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.media.metrics.EditingEndedEvent;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class oer {
    public final Context a;
    public final oay b;
    public final boolean c;
    public final oat d;
    public final oen e;
    public final mew f;
    public final List g;
    public final Object h;
    public final oem i;
    public final List j;
    public final odh k;
    public final mem l;
    public final Object m;
    public final Object n;
    public final odj o;
    public final Object p;
    public final ekgb q;
    public boolean r;
    public long s;
    public int t;
    public RuntimeException u;
    public int v;
    public int w;
    public boolean x;
    private final mew y;
    private final HandlerThread z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v5, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public oer(Context context, oay oayVar, odx odxVar, oaj oajVar, oba obaVar, mcy mcyVar, oav oavVar, ekgb ekgbVar, odh odhVar, oen oenVar, ocv ocvVar, mew mewVar, maj majVar, mej mejVar, LogSessionId logSessionId) {
        oay oayVar2 = oayVar;
        this.a = context;
        this.b = oayVar2;
        this.d = new oat(oavVar);
        this.q = ekgbVar;
        this.e = oenVar;
        this.y = mewVar;
        this.k = odhVar;
        Log.i("TransformerInternal", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.6.1] [" + mgb.a + "]");
        HandlerThread handlerThread = new HandlerThread("Transformer:Internal");
        this.z = handlerThread;
        handlerThread.start();
        this.g = new ArrayList();
        Looper looper = handlerThread.getLooper();
        this.h = new Object();
        this.i = new oem(oayVar2);
        int i = 0;
        while (i < oayVar2.a.size()) {
            oeq oeqVar = new oeq(this, i, oayVar2, odxVar, obaVar, mcyVar, ocvVar, majVar, logSessionId);
            int i2 = i;
            oay oayVar3 = oayVar2;
            obv obvVar = (obv) oayVar3.a.get(i2);
            this.g.add(new odu(obvVar, oajVar, new oai(odxVar.d, oayVar3.e), oeqVar, mejVar, looper));
            boolean z = obvVar.b;
            this.t++;
            i = i2 + 1;
            oayVar2 = oayVar3;
        }
        this.c = this.t != oayVar2.a.size();
        this.m = new Object();
        this.l = new mem();
        this.n = new Object();
        this.o = new odj();
        this.p = new Object();
        this.j = new ArrayList();
        this.f = mejVar.b(looper, new Handler.Callback() { // from class: oeh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Multi-variable search result rejected for r14v33, resolved type: boolean */
            /* JADX DEBUG: Multi-variable search result rejected for r14v34, resolved type: boolean */
            /* JADX DEBUG: Multi-variable search result rejected for r14v43, resolved type: boolean */
            /* JADX DEBUG: Multi-variable search result rejected for r3v67, resolved type: boolean */
            /* JADX DEBUG: Multi-variable search result rejected for r4v5, resolved type: E */
            /* JADX DEBUG: Multi-variable search result rejected for r8v24, resolved type: boolean */
            /* JADX DEBUG: Multi-variable search result rejected for r8v25, resolved type: boolean */
            /* JADX DEBUG: Multi-variable search result rejected for r8v26, resolved type: boolean */
            /* JADX DEBUG: Multi-variable search result rejected for r8v27, resolved type: boolean */
            /* JADX DEBUG: Multi-variable search result rejected for r8v29, resolved type: boolean */
            /* JADX DEBUG: Multi-variable search result rejected for r8v33, resolved type: boolean */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:119:0x01f4 A[Catch: ode -> 0x025f, oah -> 0x026a, ocp -> 0x0698, RuntimeException -> 0x06b3, TryCatch #4 {RuntimeException -> 0x06b3, blocks: (B:8:0x0012, B:15:0x001f, B:18:0x002a, B:20:0x0032, B:22:0x003c, B:316:0x05f2, B:318:0x05f8, B:322:0x060a, B:25:0x0046, B:27:0x004a, B:28:0x0056, B:30:0x0060, B:32:0x006a, B:33:0x0077, B:39:0x0086, B:41:0x0095, B:43:0x00a9, B:47:0x00b0, B:51:0x00c0, B:53:0x00d7, B:54:0x00db, B:55:0x00e0, B:57:0x00ec, B:58:0x00f3, B:59:0x00f4, B:61:0x0107, B:63:0x011c, B:65:0x0122, B:67:0x012d, B:113:0x01ca, B:68:0x013e, B:72:0x014b, B:120:0x0203, B:122:0x0210, B:125:0x021d, B:127:0x0223, B:129:0x0231, B:130:0x023e, B:131:0x0241, B:133:0x0247, B:135:0x024b, B:138:0x024f, B:139:0x025e, B:117:0x01db, B:118:0x01f3, B:119:0x01f4, B:141:0x0260, B:142:0x0269, B:144:0x026b, B:145:0x0274, B:146:0x0275, B:148:0x027d, B:150:0x0285, B:152:0x028d, B:154:0x02ba, B:156:0x02c2, B:159:0x02c9, B:162:0x02db, B:164:0x02e0, B:171:0x02fc, B:178:0x030f, B:179:0x0314, B:187:0x0327, B:218:0x0382, B:220:0x038f, B:221:0x0392, B:223:0x039f, B:233:0x03bf, B:237:0x03d0, B:190:0x0330, B:197:0x0347, B:201:0x0355, B:208:0x0369, B:209:0x036e, B:216:0x037c, B:238:0x03f2, B:240:0x0400, B:257:0x0467, B:259:0x046c, B:261:0x0472, B:267:0x047c, B:271:0x0483, B:273:0x0489, B:277:0x0492, B:279:0x049f, B:280:0x04a1, B:282:0x04c6, B:284:0x04d2, B:286:0x04f1, B:290:0x04fb, B:291:0x0508, B:292:0x050e, B:294:0x052d, B:296:0x0540, B:303:0x0579, B:307:0x05bf, B:308:0x05c1, B:311:0x05c6, B:312:0x05e6, B:283:0x04cd, B:243:0x0424, B:246:0x042d, B:248:0x043d, B:251:0x044f, B:253:0x0453, B:254:0x045e, B:314:0x05e8, B:315:0x05f1, B:323:0x0615, B:345:0x0663, B:347:0x0669, B:327:0x061d, B:329:0x0625, B:331:0x0643, B:332:0x0645, B:338:0x064f, B:339:0x0650, B:340:0x0659, B:341:0x065b, B:354:0x067d, B:355:0x067e, B:357:0x068b, B:364:0x069c, B:366:0x06a4), top: B:381:0x0012 }] */
            /* JADX WARN: Removed duplicated region for block: B:124:0x021c  */
            /* JADX WARN: Removed duplicated region for block: B:133:0x0247 A[Catch: ode -> 0x025f, oah -> 0x026a, ocp -> 0x0698, RuntimeException -> 0x06b3, TRY_LEAVE, TryCatch #4 {RuntimeException -> 0x06b3, blocks: (B:8:0x0012, B:15:0x001f, B:18:0x002a, B:20:0x0032, B:22:0x003c, B:316:0x05f2, B:318:0x05f8, B:322:0x060a, B:25:0x0046, B:27:0x004a, B:28:0x0056, B:30:0x0060, B:32:0x006a, B:33:0x0077, B:39:0x0086, B:41:0x0095, B:43:0x00a9, B:47:0x00b0, B:51:0x00c0, B:53:0x00d7, B:54:0x00db, B:55:0x00e0, B:57:0x00ec, B:58:0x00f3, B:59:0x00f4, B:61:0x0107, B:63:0x011c, B:65:0x0122, B:67:0x012d, B:113:0x01ca, B:68:0x013e, B:72:0x014b, B:120:0x0203, B:122:0x0210, B:125:0x021d, B:127:0x0223, B:129:0x0231, B:130:0x023e, B:131:0x0241, B:133:0x0247, B:135:0x024b, B:138:0x024f, B:139:0x025e, B:117:0x01db, B:118:0x01f3, B:119:0x01f4, B:141:0x0260, B:142:0x0269, B:144:0x026b, B:145:0x0274, B:146:0x0275, B:148:0x027d, B:150:0x0285, B:152:0x028d, B:154:0x02ba, B:156:0x02c2, B:159:0x02c9, B:162:0x02db, B:164:0x02e0, B:171:0x02fc, B:178:0x030f, B:179:0x0314, B:187:0x0327, B:218:0x0382, B:220:0x038f, B:221:0x0392, B:223:0x039f, B:233:0x03bf, B:237:0x03d0, B:190:0x0330, B:197:0x0347, B:201:0x0355, B:208:0x0369, B:209:0x036e, B:216:0x037c, B:238:0x03f2, B:240:0x0400, B:257:0x0467, B:259:0x046c, B:261:0x0472, B:267:0x047c, B:271:0x0483, B:273:0x0489, B:277:0x0492, B:279:0x049f, B:280:0x04a1, B:282:0x04c6, B:284:0x04d2, B:286:0x04f1, B:290:0x04fb, B:291:0x0508, B:292:0x050e, B:294:0x052d, B:296:0x0540, B:303:0x0579, B:307:0x05bf, B:308:0x05c1, B:311:0x05c6, B:312:0x05e6, B:283:0x04cd, B:243:0x0424, B:246:0x042d, B:248:0x043d, B:251:0x044f, B:253:0x0453, B:254:0x045e, B:314:0x05e8, B:315:0x05f1, B:323:0x0615, B:345:0x0663, B:347:0x0669, B:327:0x061d, B:329:0x0625, B:331:0x0643, B:332:0x0645, B:338:0x064f, B:339:0x0650, B:340:0x0659, B:341:0x065b, B:354:0x067d, B:355:0x067e, B:357:0x068b, B:364:0x069c, B:366:0x06a4), top: B:381:0x0012 }] */
            /* JADX WARN: Removed duplicated region for block: B:148:0x027d A[Catch: ocp -> 0x0698, RuntimeException -> 0x06b3, TryCatch #4 {RuntimeException -> 0x06b3, blocks: (B:8:0x0012, B:15:0x001f, B:18:0x002a, B:20:0x0032, B:22:0x003c, B:316:0x05f2, B:318:0x05f8, B:322:0x060a, B:25:0x0046, B:27:0x004a, B:28:0x0056, B:30:0x0060, B:32:0x006a, B:33:0x0077, B:39:0x0086, B:41:0x0095, B:43:0x00a9, B:47:0x00b0, B:51:0x00c0, B:53:0x00d7, B:54:0x00db, B:55:0x00e0, B:57:0x00ec, B:58:0x00f3, B:59:0x00f4, B:61:0x0107, B:63:0x011c, B:65:0x0122, B:67:0x012d, B:113:0x01ca, B:68:0x013e, B:72:0x014b, B:120:0x0203, B:122:0x0210, B:125:0x021d, B:127:0x0223, B:129:0x0231, B:130:0x023e, B:131:0x0241, B:133:0x0247, B:135:0x024b, B:138:0x024f, B:139:0x025e, B:117:0x01db, B:118:0x01f3, B:119:0x01f4, B:141:0x0260, B:142:0x0269, B:144:0x026b, B:145:0x0274, B:146:0x0275, B:148:0x027d, B:150:0x0285, B:152:0x028d, B:154:0x02ba, B:156:0x02c2, B:159:0x02c9, B:162:0x02db, B:164:0x02e0, B:171:0x02fc, B:178:0x030f, B:179:0x0314, B:187:0x0327, B:218:0x0382, B:220:0x038f, B:221:0x0392, B:223:0x039f, B:233:0x03bf, B:237:0x03d0, B:190:0x0330, B:197:0x0347, B:201:0x0355, B:208:0x0369, B:209:0x036e, B:216:0x037c, B:238:0x03f2, B:240:0x0400, B:257:0x0467, B:259:0x046c, B:261:0x0472, B:267:0x047c, B:271:0x0483, B:273:0x0489, B:277:0x0492, B:279:0x049f, B:280:0x04a1, B:282:0x04c6, B:284:0x04d2, B:286:0x04f1, B:290:0x04fb, B:291:0x0508, B:292:0x050e, B:294:0x052d, B:296:0x0540, B:303:0x0579, B:307:0x05bf, B:308:0x05c1, B:311:0x05c6, B:312:0x05e6, B:283:0x04cd, B:243:0x0424, B:246:0x042d, B:248:0x043d, B:251:0x044f, B:253:0x0453, B:254:0x045e, B:314:0x05e8, B:315:0x05f1, B:323:0x0615, B:345:0x0663, B:347:0x0669, B:327:0x061d, B:329:0x0625, B:331:0x0643, B:332:0x0645, B:338:0x064f, B:339:0x0650, B:340:0x0659, B:341:0x065b, B:354:0x067d, B:355:0x067e, B:357:0x068b, B:364:0x069c, B:366:0x06a4), top: B:381:0x0012 }] */
            /* JADX WARN: Removed duplicated region for block: B:164:0x02e0 A[Catch: ocp -> 0x0698, RuntimeException -> 0x06b3, TryCatch #4 {RuntimeException -> 0x06b3, blocks: (B:8:0x0012, B:15:0x001f, B:18:0x002a, B:20:0x0032, B:22:0x003c, B:316:0x05f2, B:318:0x05f8, B:322:0x060a, B:25:0x0046, B:27:0x004a, B:28:0x0056, B:30:0x0060, B:32:0x006a, B:33:0x0077, B:39:0x0086, B:41:0x0095, B:43:0x00a9, B:47:0x00b0, B:51:0x00c0, B:53:0x00d7, B:54:0x00db, B:55:0x00e0, B:57:0x00ec, B:58:0x00f3, B:59:0x00f4, B:61:0x0107, B:63:0x011c, B:65:0x0122, B:67:0x012d, B:113:0x01ca, B:68:0x013e, B:72:0x014b, B:120:0x0203, B:122:0x0210, B:125:0x021d, B:127:0x0223, B:129:0x0231, B:130:0x023e, B:131:0x0241, B:133:0x0247, B:135:0x024b, B:138:0x024f, B:139:0x025e, B:117:0x01db, B:118:0x01f3, B:119:0x01f4, B:141:0x0260, B:142:0x0269, B:144:0x026b, B:145:0x0274, B:146:0x0275, B:148:0x027d, B:150:0x0285, B:152:0x028d, B:154:0x02ba, B:156:0x02c2, B:159:0x02c9, B:162:0x02db, B:164:0x02e0, B:171:0x02fc, B:178:0x030f, B:179:0x0314, B:187:0x0327, B:218:0x0382, B:220:0x038f, B:221:0x0392, B:223:0x039f, B:233:0x03bf, B:237:0x03d0, B:190:0x0330, B:197:0x0347, B:201:0x0355, B:208:0x0369, B:209:0x036e, B:216:0x037c, B:238:0x03f2, B:240:0x0400, B:257:0x0467, B:259:0x046c, B:261:0x0472, B:267:0x047c, B:271:0x0483, B:273:0x0489, B:277:0x0492, B:279:0x049f, B:280:0x04a1, B:282:0x04c6, B:284:0x04d2, B:286:0x04f1, B:290:0x04fb, B:291:0x0508, B:292:0x050e, B:294:0x052d, B:296:0x0540, B:303:0x0579, B:307:0x05bf, B:308:0x05c1, B:311:0x05c6, B:312:0x05e6, B:283:0x04cd, B:243:0x0424, B:246:0x042d, B:248:0x043d, B:251:0x044f, B:253:0x0453, B:254:0x045e, B:314:0x05e8, B:315:0x05f1, B:323:0x0615, B:345:0x0663, B:347:0x0669, B:327:0x061d, B:329:0x0625, B:331:0x0643, B:332:0x0645, B:338:0x064f, B:339:0x0650, B:340:0x0659, B:341:0x065b, B:354:0x067d, B:355:0x067e, B:357:0x068b, B:364:0x069c, B:366:0x06a4), top: B:381:0x0012 }] */
            /* JADX WARN: Removed duplicated region for block: B:188:0x032d  */
            /* JADX WARN: Removed duplicated region for block: B:199:0x0352  */
            /* JADX WARN: Removed duplicated region for block: B:200:0x0354  */
            /* JADX WARN: Removed duplicated region for block: B:203:0x035f  */
            /* JADX WARN: Removed duplicated region for block: B:211:0x0373  */
            /* JADX WARN: Removed duplicated region for block: B:220:0x038f A[Catch: ocp -> 0x0698, RuntimeException -> 0x06b3, TryCatch #4 {RuntimeException -> 0x06b3, blocks: (B:8:0x0012, B:15:0x001f, B:18:0x002a, B:20:0x0032, B:22:0x003c, B:316:0x05f2, B:318:0x05f8, B:322:0x060a, B:25:0x0046, B:27:0x004a, B:28:0x0056, B:30:0x0060, B:32:0x006a, B:33:0x0077, B:39:0x0086, B:41:0x0095, B:43:0x00a9, B:47:0x00b0, B:51:0x00c0, B:53:0x00d7, B:54:0x00db, B:55:0x00e0, B:57:0x00ec, B:58:0x00f3, B:59:0x00f4, B:61:0x0107, B:63:0x011c, B:65:0x0122, B:67:0x012d, B:113:0x01ca, B:68:0x013e, B:72:0x014b, B:120:0x0203, B:122:0x0210, B:125:0x021d, B:127:0x0223, B:129:0x0231, B:130:0x023e, B:131:0x0241, B:133:0x0247, B:135:0x024b, B:138:0x024f, B:139:0x025e, B:117:0x01db, B:118:0x01f3, B:119:0x01f4, B:141:0x0260, B:142:0x0269, B:144:0x026b, B:145:0x0274, B:146:0x0275, B:148:0x027d, B:150:0x0285, B:152:0x028d, B:154:0x02ba, B:156:0x02c2, B:159:0x02c9, B:162:0x02db, B:164:0x02e0, B:171:0x02fc, B:178:0x030f, B:179:0x0314, B:187:0x0327, B:218:0x0382, B:220:0x038f, B:221:0x0392, B:223:0x039f, B:233:0x03bf, B:237:0x03d0, B:190:0x0330, B:197:0x0347, B:201:0x0355, B:208:0x0369, B:209:0x036e, B:216:0x037c, B:238:0x03f2, B:240:0x0400, B:257:0x0467, B:259:0x046c, B:261:0x0472, B:267:0x047c, B:271:0x0483, B:273:0x0489, B:277:0x0492, B:279:0x049f, B:280:0x04a1, B:282:0x04c6, B:284:0x04d2, B:286:0x04f1, B:290:0x04fb, B:291:0x0508, B:292:0x050e, B:294:0x052d, B:296:0x0540, B:303:0x0579, B:307:0x05bf, B:308:0x05c1, B:311:0x05c6, B:312:0x05e6, B:283:0x04cd, B:243:0x0424, B:246:0x042d, B:248:0x043d, B:251:0x044f, B:253:0x0453, B:254:0x045e, B:314:0x05e8, B:315:0x05f1, B:323:0x0615, B:345:0x0663, B:347:0x0669, B:327:0x061d, B:329:0x0625, B:331:0x0643, B:332:0x0645, B:338:0x064f, B:339:0x0650, B:340:0x0659, B:341:0x065b, B:354:0x067d, B:355:0x067e, B:357:0x068b, B:364:0x069c, B:366:0x06a4), top: B:381:0x0012 }] */
            /* JADX WARN: Removed duplicated region for block: B:223:0x039f A[Catch: ocp -> 0x0698, RuntimeException -> 0x06b3, TryCatch #4 {RuntimeException -> 0x06b3, blocks: (B:8:0x0012, B:15:0x001f, B:18:0x002a, B:20:0x0032, B:22:0x003c, B:316:0x05f2, B:318:0x05f8, B:322:0x060a, B:25:0x0046, B:27:0x004a, B:28:0x0056, B:30:0x0060, B:32:0x006a, B:33:0x0077, B:39:0x0086, B:41:0x0095, B:43:0x00a9, B:47:0x00b0, B:51:0x00c0, B:53:0x00d7, B:54:0x00db, B:55:0x00e0, B:57:0x00ec, B:58:0x00f3, B:59:0x00f4, B:61:0x0107, B:63:0x011c, B:65:0x0122, B:67:0x012d, B:113:0x01ca, B:68:0x013e, B:72:0x014b, B:120:0x0203, B:122:0x0210, B:125:0x021d, B:127:0x0223, B:129:0x0231, B:130:0x023e, B:131:0x0241, B:133:0x0247, B:135:0x024b, B:138:0x024f, B:139:0x025e, B:117:0x01db, B:118:0x01f3, B:119:0x01f4, B:141:0x0260, B:142:0x0269, B:144:0x026b, B:145:0x0274, B:146:0x0275, B:148:0x027d, B:150:0x0285, B:152:0x028d, B:154:0x02ba, B:156:0x02c2, B:159:0x02c9, B:162:0x02db, B:164:0x02e0, B:171:0x02fc, B:178:0x030f, B:179:0x0314, B:187:0x0327, B:218:0x0382, B:220:0x038f, B:221:0x0392, B:223:0x039f, B:233:0x03bf, B:237:0x03d0, B:190:0x0330, B:197:0x0347, B:201:0x0355, B:208:0x0369, B:209:0x036e, B:216:0x037c, B:238:0x03f2, B:240:0x0400, B:257:0x0467, B:259:0x046c, B:261:0x0472, B:267:0x047c, B:271:0x0483, B:273:0x0489, B:277:0x0492, B:279:0x049f, B:280:0x04a1, B:282:0x04c6, B:284:0x04d2, B:286:0x04f1, B:290:0x04fb, B:291:0x0508, B:292:0x050e, B:294:0x052d, B:296:0x0540, B:303:0x0579, B:307:0x05bf, B:308:0x05c1, B:311:0x05c6, B:312:0x05e6, B:283:0x04cd, B:243:0x0424, B:246:0x042d, B:248:0x043d, B:251:0x044f, B:253:0x0453, B:254:0x045e, B:314:0x05e8, B:315:0x05f1, B:323:0x0615, B:345:0x0663, B:347:0x0669, B:327:0x061d, B:329:0x0625, B:331:0x0643, B:332:0x0645, B:338:0x064f, B:339:0x0650, B:340:0x0659, B:341:0x065b, B:354:0x067d, B:355:0x067e, B:357:0x068b, B:364:0x069c, B:366:0x06a4), top: B:381:0x0012 }] */
            /* JADX WARN: Removed duplicated region for block: B:235:0x03ce  */
            /* JADX WARN: Removed duplicated region for block: B:236:0x03cf  */
            /* JADX WARN: Removed duplicated region for block: B:238:0x03f2 A[Catch: ocp -> 0x0698, RuntimeException -> 0x06b3, TRY_LEAVE, TryCatch #4 {RuntimeException -> 0x06b3, blocks: (B:8:0x0012, B:15:0x001f, B:18:0x002a, B:20:0x0032, B:22:0x003c, B:316:0x05f2, B:318:0x05f8, B:322:0x060a, B:25:0x0046, B:27:0x004a, B:28:0x0056, B:30:0x0060, B:32:0x006a, B:33:0x0077, B:39:0x0086, B:41:0x0095, B:43:0x00a9, B:47:0x00b0, B:51:0x00c0, B:53:0x00d7, B:54:0x00db, B:55:0x00e0, B:57:0x00ec, B:58:0x00f3, B:59:0x00f4, B:61:0x0107, B:63:0x011c, B:65:0x0122, B:67:0x012d, B:113:0x01ca, B:68:0x013e, B:72:0x014b, B:120:0x0203, B:122:0x0210, B:125:0x021d, B:127:0x0223, B:129:0x0231, B:130:0x023e, B:131:0x0241, B:133:0x0247, B:135:0x024b, B:138:0x024f, B:139:0x025e, B:117:0x01db, B:118:0x01f3, B:119:0x01f4, B:141:0x0260, B:142:0x0269, B:144:0x026b, B:145:0x0274, B:146:0x0275, B:148:0x027d, B:150:0x0285, B:152:0x028d, B:154:0x02ba, B:156:0x02c2, B:159:0x02c9, B:162:0x02db, B:164:0x02e0, B:171:0x02fc, B:178:0x030f, B:179:0x0314, B:187:0x0327, B:218:0x0382, B:220:0x038f, B:221:0x0392, B:223:0x039f, B:233:0x03bf, B:237:0x03d0, B:190:0x0330, B:197:0x0347, B:201:0x0355, B:208:0x0369, B:209:0x036e, B:216:0x037c, B:238:0x03f2, B:240:0x0400, B:257:0x0467, B:259:0x046c, B:261:0x0472, B:267:0x047c, B:271:0x0483, B:273:0x0489, B:277:0x0492, B:279:0x049f, B:280:0x04a1, B:282:0x04c6, B:284:0x04d2, B:286:0x04f1, B:290:0x04fb, B:291:0x0508, B:292:0x050e, B:294:0x052d, B:296:0x0540, B:303:0x0579, B:307:0x05bf, B:308:0x05c1, B:311:0x05c6, B:312:0x05e6, B:283:0x04cd, B:243:0x0424, B:246:0x042d, B:248:0x043d, B:251:0x044f, B:253:0x0453, B:254:0x045e, B:314:0x05e8, B:315:0x05f1, B:323:0x0615, B:345:0x0663, B:347:0x0669, B:327:0x061d, B:329:0x0625, B:331:0x0643, B:332:0x0645, B:338:0x064f, B:339:0x0650, B:340:0x0659, B:341:0x065b, B:354:0x067d, B:355:0x067e, B:357:0x068b, B:364:0x069c, B:366:0x06a4), top: B:381:0x0012 }] */
            /* JADX WARN: Removed duplicated region for block: B:251:0x044f A[Catch: oah -> 0x05e7, ocp -> 0x0698, RuntimeException -> 0x06b3, TryCatch #0 {oah -> 0x05e7, blocks: (B:240:0x0400, B:257:0x0467, B:259:0x046c, B:261:0x0472, B:267:0x047c, B:271:0x0483, B:273:0x0489, B:277:0x0492, B:279:0x049f, B:280:0x04a1, B:282:0x04c6, B:284:0x04d2, B:286:0x04f1, B:290:0x04fb, B:291:0x0508, B:292:0x050e, B:294:0x052d, B:296:0x0540, B:303:0x0579, B:305:0x05b4, B:307:0x05bf, B:311:0x05c6, B:312:0x05e6, B:283:0x04cd, B:243:0x0424, B:246:0x042d, B:248:0x043d, B:251:0x044f, B:253:0x0453, B:254:0x045e), top: B:377:0x0400 }] */
            /* JADX WARN: Removed duplicated region for block: B:259:0x046c A[Catch: oah -> 0x05e7, ocp -> 0x0698, RuntimeException -> 0x06b3, TryCatch #0 {oah -> 0x05e7, blocks: (B:240:0x0400, B:257:0x0467, B:259:0x046c, B:261:0x0472, B:267:0x047c, B:271:0x0483, B:273:0x0489, B:277:0x0492, B:279:0x049f, B:280:0x04a1, B:282:0x04c6, B:284:0x04d2, B:286:0x04f1, B:290:0x04fb, B:291:0x0508, B:292:0x050e, B:294:0x052d, B:296:0x0540, B:303:0x0579, B:305:0x05b4, B:307:0x05bf, B:311:0x05c6, B:312:0x05e6, B:283:0x04cd, B:243:0x0424, B:246:0x042d, B:248:0x043d, B:251:0x044f, B:253:0x0453, B:254:0x045e), top: B:377:0x0400 }] */
            /* JADX WARN: Removed duplicated region for block: B:263:0x0476  */
            /* JADX WARN: Removed duplicated region for block: B:267:0x047c A[Catch: oah -> 0x05e7, ocp -> 0x0698, RuntimeException -> 0x06b3, TryCatch #0 {oah -> 0x05e7, blocks: (B:240:0x0400, B:257:0x0467, B:259:0x046c, B:261:0x0472, B:267:0x047c, B:271:0x0483, B:273:0x0489, B:277:0x0492, B:279:0x049f, B:280:0x04a1, B:282:0x04c6, B:284:0x04d2, B:286:0x04f1, B:290:0x04fb, B:291:0x0508, B:292:0x050e, B:294:0x052d, B:296:0x0540, B:303:0x0579, B:305:0x05b4, B:307:0x05bf, B:311:0x05c6, B:312:0x05e6, B:283:0x04cd, B:243:0x0424, B:246:0x042d, B:248:0x043d, B:251:0x044f, B:253:0x0453, B:254:0x045e), top: B:377:0x0400 }] */
            /* JADX WARN: Removed duplicated region for block: B:41:0x0095 A[Catch: ode -> 0x025f, oah -> 0x026a, RuntimeException -> 0x06b3, ocp -> 0x06c2, TRY_ENTER, TRY_LEAVE, TryCatch #4 {RuntimeException -> 0x06b3, blocks: (B:8:0x0012, B:15:0x001f, B:18:0x002a, B:20:0x0032, B:22:0x003c, B:316:0x05f2, B:318:0x05f8, B:322:0x060a, B:25:0x0046, B:27:0x004a, B:28:0x0056, B:30:0x0060, B:32:0x006a, B:33:0x0077, B:39:0x0086, B:41:0x0095, B:43:0x00a9, B:47:0x00b0, B:51:0x00c0, B:53:0x00d7, B:54:0x00db, B:55:0x00e0, B:57:0x00ec, B:58:0x00f3, B:59:0x00f4, B:61:0x0107, B:63:0x011c, B:65:0x0122, B:67:0x012d, B:113:0x01ca, B:68:0x013e, B:72:0x014b, B:120:0x0203, B:122:0x0210, B:125:0x021d, B:127:0x0223, B:129:0x0231, B:130:0x023e, B:131:0x0241, B:133:0x0247, B:135:0x024b, B:138:0x024f, B:139:0x025e, B:117:0x01db, B:118:0x01f3, B:119:0x01f4, B:141:0x0260, B:142:0x0269, B:144:0x026b, B:145:0x0274, B:146:0x0275, B:148:0x027d, B:150:0x0285, B:152:0x028d, B:154:0x02ba, B:156:0x02c2, B:159:0x02c9, B:162:0x02db, B:164:0x02e0, B:171:0x02fc, B:178:0x030f, B:179:0x0314, B:187:0x0327, B:218:0x0382, B:220:0x038f, B:221:0x0392, B:223:0x039f, B:233:0x03bf, B:237:0x03d0, B:190:0x0330, B:197:0x0347, B:201:0x0355, B:208:0x0369, B:209:0x036e, B:216:0x037c, B:238:0x03f2, B:240:0x0400, B:257:0x0467, B:259:0x046c, B:261:0x0472, B:267:0x047c, B:271:0x0483, B:273:0x0489, B:277:0x0492, B:279:0x049f, B:280:0x04a1, B:282:0x04c6, B:284:0x04d2, B:286:0x04f1, B:290:0x04fb, B:291:0x0508, B:292:0x050e, B:294:0x052d, B:296:0x0540, B:303:0x0579, B:307:0x05bf, B:308:0x05c1, B:311:0x05c6, B:312:0x05e6, B:283:0x04cd, B:243:0x0424, B:246:0x042d, B:248:0x043d, B:251:0x044f, B:253:0x0453, B:254:0x045e, B:314:0x05e8, B:315:0x05f1, B:323:0x0615, B:345:0x0663, B:347:0x0669, B:327:0x061d, B:329:0x0625, B:331:0x0643, B:332:0x0645, B:338:0x064f, B:339:0x0650, B:340:0x0659, B:341:0x065b, B:354:0x067d, B:355:0x067e, B:357:0x068b, B:364:0x069c, B:366:0x06a4), top: B:381:0x0012 }] */
            /* JADX WARN: Removed duplicated region for block: B:45:0x00ad  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x00bd  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x00bf  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x00d7 A[Catch: ode -> 0x025f, oah -> 0x026a, ocp -> 0x0698, RuntimeException -> 0x06b3, TRY_LEAVE, TryCatch #4 {RuntimeException -> 0x06b3, blocks: (B:8:0x0012, B:15:0x001f, B:18:0x002a, B:20:0x0032, B:22:0x003c, B:316:0x05f2, B:318:0x05f8, B:322:0x060a, B:25:0x0046, B:27:0x004a, B:28:0x0056, B:30:0x0060, B:32:0x006a, B:33:0x0077, B:39:0x0086, B:41:0x0095, B:43:0x00a9, B:47:0x00b0, B:51:0x00c0, B:53:0x00d7, B:54:0x00db, B:55:0x00e0, B:57:0x00ec, B:58:0x00f3, B:59:0x00f4, B:61:0x0107, B:63:0x011c, B:65:0x0122, B:67:0x012d, B:113:0x01ca, B:68:0x013e, B:72:0x014b, B:120:0x0203, B:122:0x0210, B:125:0x021d, B:127:0x0223, B:129:0x0231, B:130:0x023e, B:131:0x0241, B:133:0x0247, B:135:0x024b, B:138:0x024f, B:139:0x025e, B:117:0x01db, B:118:0x01f3, B:119:0x01f4, B:141:0x0260, B:142:0x0269, B:144:0x026b, B:145:0x0274, B:146:0x0275, B:148:0x027d, B:150:0x0285, B:152:0x028d, B:154:0x02ba, B:156:0x02c2, B:159:0x02c9, B:162:0x02db, B:164:0x02e0, B:171:0x02fc, B:178:0x030f, B:179:0x0314, B:187:0x0327, B:218:0x0382, B:220:0x038f, B:221:0x0392, B:223:0x039f, B:233:0x03bf, B:237:0x03d0, B:190:0x0330, B:197:0x0347, B:201:0x0355, B:208:0x0369, B:209:0x036e, B:216:0x037c, B:238:0x03f2, B:240:0x0400, B:257:0x0467, B:259:0x046c, B:261:0x0472, B:267:0x047c, B:271:0x0483, B:273:0x0489, B:277:0x0492, B:279:0x049f, B:280:0x04a1, B:282:0x04c6, B:284:0x04d2, B:286:0x04f1, B:290:0x04fb, B:291:0x0508, B:292:0x050e, B:294:0x052d, B:296:0x0540, B:303:0x0579, B:307:0x05bf, B:308:0x05c1, B:311:0x05c6, B:312:0x05e6, B:283:0x04cd, B:243:0x0424, B:246:0x042d, B:248:0x043d, B:251:0x044f, B:253:0x0453, B:254:0x045e, B:314:0x05e8, B:315:0x05f1, B:323:0x0615, B:345:0x0663, B:347:0x0669, B:327:0x061d, B:329:0x0625, B:331:0x0643, B:332:0x0645, B:338:0x064f, B:339:0x0650, B:340:0x0659, B:341:0x065b, B:354:0x067d, B:355:0x067e, B:357:0x068b, B:364:0x069c, B:366:0x06a4), top: B:381:0x0012 }] */
            /* JADX WARN: Removed duplicated region for block: B:61:0x0107 A[Catch: ode -> 0x025f, oah -> 0x026a, ocp -> 0x0698, RuntimeException -> 0x06b3, TryCatch #4 {RuntimeException -> 0x06b3, blocks: (B:8:0x0012, B:15:0x001f, B:18:0x002a, B:20:0x0032, B:22:0x003c, B:316:0x05f2, B:318:0x05f8, B:322:0x060a, B:25:0x0046, B:27:0x004a, B:28:0x0056, B:30:0x0060, B:32:0x006a, B:33:0x0077, B:39:0x0086, B:41:0x0095, B:43:0x00a9, B:47:0x00b0, B:51:0x00c0, B:53:0x00d7, B:54:0x00db, B:55:0x00e0, B:57:0x00ec, B:58:0x00f3, B:59:0x00f4, B:61:0x0107, B:63:0x011c, B:65:0x0122, B:67:0x012d, B:113:0x01ca, B:68:0x013e, B:72:0x014b, B:120:0x0203, B:122:0x0210, B:125:0x021d, B:127:0x0223, B:129:0x0231, B:130:0x023e, B:131:0x0241, B:133:0x0247, B:135:0x024b, B:138:0x024f, B:139:0x025e, B:117:0x01db, B:118:0x01f3, B:119:0x01f4, B:141:0x0260, B:142:0x0269, B:144:0x026b, B:145:0x0274, B:146:0x0275, B:148:0x027d, B:150:0x0285, B:152:0x028d, B:154:0x02ba, B:156:0x02c2, B:159:0x02c9, B:162:0x02db, B:164:0x02e0, B:171:0x02fc, B:178:0x030f, B:179:0x0314, B:187:0x0327, B:218:0x0382, B:220:0x038f, B:221:0x0392, B:223:0x039f, B:233:0x03bf, B:237:0x03d0, B:190:0x0330, B:197:0x0347, B:201:0x0355, B:208:0x0369, B:209:0x036e, B:216:0x037c, B:238:0x03f2, B:240:0x0400, B:257:0x0467, B:259:0x046c, B:261:0x0472, B:267:0x047c, B:271:0x0483, B:273:0x0489, B:277:0x0492, B:279:0x049f, B:280:0x04a1, B:282:0x04c6, B:284:0x04d2, B:286:0x04f1, B:290:0x04fb, B:291:0x0508, B:292:0x050e, B:294:0x052d, B:296:0x0540, B:303:0x0579, B:307:0x05bf, B:308:0x05c1, B:311:0x05c6, B:312:0x05e6, B:283:0x04cd, B:243:0x0424, B:246:0x042d, B:248:0x043d, B:251:0x044f, B:253:0x0453, B:254:0x045e, B:314:0x05e8, B:315:0x05f1, B:323:0x0615, B:345:0x0663, B:347:0x0669, B:327:0x061d, B:329:0x0625, B:331:0x0643, B:332:0x0645, B:338:0x064f, B:339:0x0650, B:340:0x0659, B:341:0x065b, B:354:0x067d, B:355:0x067e, B:357:0x068b, B:364:0x069c, B:366:0x06a4), top: B:381:0x0012 }] */
            @Override // android.os.Handler.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final boolean handleMessage(Message message) throws oah, ocp {
                int i3;
                boolean z2;
                int i4;
                int i5;
                long jLongValue;
                List list;
                long j;
                int iY;
                boolean z3;
                int i6;
                int i7;
                boolean z4;
                boolean z5;
                boolean z6;
                int i8;
                boolean z7;
                boolean z8;
                boolean z9;
                boolean z10;
                int i9;
                SparseArray sparseArray;
                oag oagVar;
                String str;
                MediaFormat mediaFormatCreateAudioFormat;
                mbt mbtVar;
                int iIntValue;
                oer oerVar = this.a;
                int i10 = 1;
                if (oerVar.x && message.what != 4) {
                    return true;
                }
                int i11 = 2;
                try {
                    try {
                        int i12 = message.what;
                        int i13 = 0;
                        try {
                            if (i12 != 1) {
                                if (i12 == 2) {
                                    oerVar.j.add((odm) message.obj);
                                    if (oerVar.r) {
                                        return true;
                                    }
                                    oerVar.f.j(3);
                                    oerVar.r = true;
                                    return true;
                                }
                                if (i12 != 3) {
                                    if (i12 != 4) {
                                        return false;
                                    }
                                    oerVar.a(message.arg1, (ocp) message.obj);
                                    return true;
                                }
                                int i14 = 0;
                                while (true) {
                                    List list2 = oerVar.j;
                                    if (i14 >= list2.size()) {
                                        break;
                                    }
                                    while (true) {
                                        odm odmVar = (odm) list2.get(i14);
                                        if (!odmVar.d) {
                                            mau mauVarP = odmVar.p();
                                            if (mauVarP != null) {
                                                mbt mbtVar2 = odmVar.c;
                                                if (mbtVar2 != null) {
                                                    mat matVar = new mat(mauVarP);
                                                    matVar.k = mbtVar2;
                                                    mauVarP = new mau(matVar);
                                                }
                                                odh odhVar2 = odmVar.a;
                                                if (!odhVar2.c(mauVarP.o)) {
                                                    String strB = ncy.b(mauVarP);
                                                    if (odhVar2.c(strB)) {
                                                        mat matVar2 = new mat(mauVarP);
                                                        matVar2.c(strB);
                                                        mauVarP = new mau(matVar2);
                                                    }
                                                }
                                                try {
                                                    String str2 = mauVarP.o;
                                                    int iB = mbw.b(str2);
                                                    if (iB == i10) {
                                                        z10 = i10;
                                                        mee.b(z10, "Unsupported track format: ".concat(String.valueOf(str2)));
                                                        if (iB == i11) {
                                                            mat matVar3 = new mat(mauVarP);
                                                            matVar3.y = (mauVarP.A + odhVar2.n) % 360;
                                                            mauVarP = new mau(matVar3);
                                                            iB = i11;
                                                        }
                                                        i9 = odhVar2.o;
                                                        mee.d(i9 > 0 ? i10 : i13, "The track count should be set before the formats are added.");
                                                        sparseArray = odhVar2.e;
                                                        mee.d(sparseArray.size() < i9 ? i10 : i13, "All track formats have already been added.");
                                                        mee.d((mgb.U(sparseArray, iB) ? 1 : 0) ^ i10, a.g(iB, "There is already a track of type "));
                                                        if (odhVar2.l == null) {
                                                            try {
                                                                odhVar2.l = new obs(new ocw(new MediaMuxer(odhVar2.b, i13)));
                                                            } catch (IOException e) {
                                                                throw new oah("Error creating muxer", e);
                                                            }
                                                        }
                                                        oagVar = ((obs) odhVar2.l).b;
                                                        str = mauVarP.o;
                                                        mee.f(str);
                                                        if (mbw.l(str)) {
                                                            int i15 = mauVarP.v;
                                                            int i16 = mauVarP.w;
                                                            mediaFormatCreateAudioFormat = MediaFormat.createVideoFormat(str, i15, i16);
                                                            mfi.c(mediaFormatCreateAudioFormat, mauVarP.E);
                                                            if (str.equals("video/dolby-vision") && Build.VERSION.SDK_INT >= 33) {
                                                                mediaFormatCreateAudioFormat.setInteger("profile", 256);
                                                                if (mauVarP.k != null) {
                                                                    Pair pairA = mek.a(mauVarP);
                                                                    mee.f(pairA);
                                                                    iIntValue = ((Integer) pairA.second).intValue();
                                                                } else {
                                                                    int iMax = Math.max(i15, i16);
                                                                    mee.c(iMax <= 7680);
                                                                    float f = i15 * i16 * mauVarP.z;
                                                                    iIntValue = iMax <= 1280 ? f <= 2.21184E7f ? 1 : 2 : (iMax > 1920 || f > 4.97664E7f) ? (iMax > 2560 || f > 6.2208E7f) ? iMax <= 3840 ? f <= 1.24416E8f ? 16 : f <= 1.990656E8f ? 32 : f <= 2.48832E8f ? 64 : f <= 3.981312E8f ? 128 : f <= 4.97664E8f ? 256 : 512 : iMax <= 7680 ? f <= 9.95328E8f ? 1024 : 2048 : -1 : 8 : 4;
                                                                }
                                                                mediaFormatCreateAudioFormat.setInteger("level", iIntValue);
                                                            }
                                                            try {
                                                                ((ocw) oagVar).d.setOrientationHint(mauVarP.A);
                                                            } catch (RuntimeException e2) {
                                                                throw new oah("Failed to set orientation hint with rotationDegrees=" + mauVarP.A, e2);
                                                            }
                                                        } else {
                                                            mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(str, mauVarP.H, mauVarP.G);
                                                            mfi.e(mediaFormatCreateAudioFormat, "language", mauVarP.d);
                                                        }
                                                        mfi.f(mediaFormatCreateAudioFormat, mauVarP.r);
                                                        try {
                                                            sparseArray.put(iB, new odg(mauVarP, ((ocw) oagVar).d.addTrack(mediaFormatCreateAudioFormat)));
                                                            int i17 = mjr.a;
                                                            mbtVar = mauVarP.l;
                                                            if (mbtVar != null) {
                                                                for (int i18 = 0; i18 < mbtVar.a(); i18++) {
                                                                    oag oagVar2 = odhVar2.l;
                                                                    mbs mbsVarB = mbtVar.b(i18);
                                                                    oag oagVar3 = ((obs) oagVar2).b;
                                                                    if (mbsVarB instanceof mgj) {
                                                                        mgj mgjVar = (mgj) mbsVarB;
                                                                        ((ocw) oagVar3).d.setLocation(mgjVar.a, mgjVar.b);
                                                                    }
                                                                }
                                                            }
                                                            if (sparseArray.size() == i9) {
                                                                odhVar2.f = true;
                                                            }
                                                            odmVar.d = true;
                                                            if (odmVar.t()) {
                                                            }
                                                        } catch (RuntimeException e3) {
                                                            throw new oah("Failed to add track with format=".concat(mauVarP.toString()), e3);
                                                        }
                                                    } else if (iB == i11) {
                                                        iB = i11;
                                                        z10 = i10;
                                                        mee.b(z10, "Unsupported track format: ".concat(String.valueOf(str2)));
                                                        if (iB == i11) {
                                                        }
                                                        i9 = odhVar2.o;
                                                        mee.d(i9 > 0 ? i10 : i13, "The track count should be set before the formats are added.");
                                                        sparseArray = odhVar2.e;
                                                        mee.d(sparseArray.size() < i9 ? i10 : i13, "All track formats have already been added.");
                                                        mee.d((mgb.U(sparseArray, iB) ? 1 : 0) ^ i10, a.g(iB, "There is already a track of type "));
                                                        if (odhVar2.l == null) {
                                                        }
                                                        oagVar = ((obs) odhVar2.l).b;
                                                        str = mauVarP.o;
                                                        mee.f(str);
                                                        if (mbw.l(str)) {
                                                        }
                                                        mfi.f(mediaFormatCreateAudioFormat, mauVarP.r);
                                                        sparseArray.put(iB, new odg(mauVarP, ((ocw) oagVar).d.addTrack(mediaFormatCreateAudioFormat)));
                                                        int i172 = mjr.a;
                                                        mbtVar = mauVarP.l;
                                                        if (mbtVar != null) {
                                                        }
                                                        if (sparseArray.size() == i9) {
                                                        }
                                                        odmVar.d = true;
                                                        if (odmVar.t()) {
                                                        }
                                                    } else {
                                                        z10 = i13;
                                                        mee.b(z10, "Unsupported track format: ".concat(String.valueOf(str2)));
                                                        if (iB == i11) {
                                                        }
                                                        i9 = odhVar2.o;
                                                        mee.d(i9 > 0 ? i10 : i13, "The track count should be set before the formats are added.");
                                                        sparseArray = odhVar2.e;
                                                        mee.d(sparseArray.size() < i9 ? i10 : i13, "All track formats have already been added.");
                                                        mee.d((mgb.U(sparseArray, iB) ? 1 : 0) ^ i10, a.g(iB, "There is already a track of type "));
                                                        if (odhVar2.l == null) {
                                                        }
                                                        oagVar = ((obs) odhVar2.l).b;
                                                        str = mauVarP.o;
                                                        mee.f(str);
                                                        if (mbw.l(str)) {
                                                        }
                                                        mfi.f(mediaFormatCreateAudioFormat, mauVarP.r);
                                                        sparseArray.put(iB, new odg(mauVarP, ((ocw) oagVar).d.addTrack(mediaFormatCreateAudioFormat)));
                                                        int i1722 = mjr.a;
                                                        mbtVar = mauVarP.l;
                                                        if (mbtVar != null) {
                                                        }
                                                        if (sparseArray.size() == i9) {
                                                        }
                                                        odmVar.d = true;
                                                        if (odmVar.t()) {
                                                        }
                                                    }
                                                } catch (oah e4) {
                                                    throw new ocp("Muxer error", e4, 7001);
                                                } catch (ode e5) {
                                                    throw new ocp("Muxer error", e5, 7003);
                                                }
                                            }
                                            list = list2;
                                            if (odmVar.t()) {
                                                break;
                                            }
                                        } else {
                                            if (odmVar.t()) {
                                                mix mixVarQ = odmVar.q();
                                                if (mixVarQ != null) {
                                                    try {
                                                        odh odhVar3 = odmVar.a;
                                                        int i19 = odmVar.b;
                                                        ByteBuffer byteBuffer = mixVarQ.d;
                                                        mee.g(byteBuffer);
                                                        boolean zF = mixVarQ.f();
                                                        long j2 = mixVarQ.f;
                                                        SparseArray sparseArray2 = odhVar3.e;
                                                        mee.a(mgb.U(sparseArray2, i19));
                                                        odg odgVar = (odg) sparseArray2.get(i19);
                                                        if (odhVar3.f) {
                                                            if (sparseArray2.size() != 1) {
                                                                long j3 = j2 - ((odg) sparseArray2.get(i19)).f;
                                                                long j4 = odh.a;
                                                                if (j3 > j4) {
                                                                    odg odgVarA = odh.a(sparseArray2);
                                                                    mee.f(odgVarA);
                                                                    if (mbw.b(odgVarA.a.o) != i19) {
                                                                        if (i19 != odhVar3.h) {
                                                                            odg odgVarA2 = odh.a(sparseArray2);
                                                                            mee.f(odgVarA2);
                                                                            odhVar3.i = odgVarA2.f;
                                                                        }
                                                                        if (j2 - odhVar3.i <= j4) {
                                                                        }
                                                                        z2 = false;
                                                                        int i20 = mjr.a;
                                                                        if (i19 == 2) {
                                                                            if (odhVar3.m == -9223372036854775807L) {
                                                                                odhVar3.m = j2;
                                                                            }
                                                                            i4 = 1;
                                                                        } else {
                                                                            i4 = 1;
                                                                            if (i19 == 1) {
                                                                                i19 = 1;
                                                                            }
                                                                        }
                                                                        if (z2) {
                                                                            if (odgVar.e == 0) {
                                                                                if (i19 == 2) {
                                                                                    if (mgb.U(sparseArray2, i4)) {
                                                                                        mee.c(odhVar3.m != -9223372036854775807L);
                                                                                        mff.f("MuxerWrapper", "Applying workarounds for edit list: shifting only the first video timestamp to zero.");
                                                                                        j2 = 0;
                                                                                    }
                                                                                    i19 = 2;
                                                                                }
                                                                                odgVar.c = j2;
                                                                            }
                                                                            odgVar.e++;
                                                                            int i21 = i19;
                                                                            odgVar.d += byteBuffer.remaining();
                                                                            odgVar.f = Math.max(odgVar.f, j2);
                                                                            ofc ofcVar = ((oee) odhVar3.d).a.l;
                                                                            if (ofcVar != null) {
                                                                                ofcVar.a();
                                                                                ofcVar.b();
                                                                            } else {
                                                                                mee.c(false);
                                                                            }
                                                                            mee.g(odhVar3.l);
                                                                            oae oaeVar = new oae(j2, byteBuffer.remaining(), zF ? 1 : 0);
                                                                            oag oagVar4 = odhVar3.l;
                                                                            int i22 = odgVar.b;
                                                                            oag oagVar5 = ((obs) oagVar4).b;
                                                                            boolean z11 = ((ocw) oagVar5).g;
                                                                            long j5 = oaeVar.a;
                                                                            if (!z11) {
                                                                                if (Build.VERSION.SDK_INT < 30 && j5 < 0) {
                                                                                    ((ocw) oagVar5).f.put(i22, Long.valueOf(-j5));
                                                                                }
                                                                                ((ocw) oagVar5).a();
                                                                            }
                                                                            long jLongValue2 = ((Long) ((ocw) oagVar5).f.get(i22, 0L)).longValue();
                                                                            long j6 = j5 + jLongValue2;
                                                                            SparseArray sparseArray3 = ((ocw) oagVar5).e;
                                                                            if (mgb.U(sparseArray3, i22)) {
                                                                                i5 = i21;
                                                                                jLongValue = ((Long) sparseArray3.get(i22)).longValue();
                                                                            } else {
                                                                                i5 = i21;
                                                                                jLongValue = 0;
                                                                            }
                                                                            StringBuilder sb = new StringBuilder();
                                                                            list = list2;
                                                                            sb.append("Samples not in presentation order (");
                                                                            sb.append(j6);
                                                                            sb.append(" < ");
                                                                            sb.append(jLongValue);
                                                                            sb.append(") unsupported on this API version");
                                                                            mee.d(true, sb.toString());
                                                                            sparseArray3.put(i22, Long.valueOf(j6));
                                                                            mee.d(jLongValue2 == 0 || j6 >= 0, String.format(Locale.US, "Sample presentation time (%d) < first sample presentation time (%d). Ensure the first sample has the smallest timestamp when using the negative PTS workaround.", Long.valueOf(j6 - jLongValue2), Long.valueOf(-jLongValue2)));
                                                                            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                                                                            bufferInfo.set(byteBuffer.position(), oaeVar.b, j6, oaeVar.c);
                                                                            try {
                                                                                ((ocw) oagVar5).d.writeSampleData(i22, byteBuffer, bufferInfo);
                                                                                odhVar3.h = i5;
                                                                                odmVar.s();
                                                                            } catch (RuntimeException e6) {
                                                                                throw new oah("Failed to write sample for presentationTimeUs=" + j6 + ", size=" + oaeVar.b, e6);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            z2 = true;
                                                            int i202 = mjr.a;
                                                            if (i19 == 2) {
                                                            }
                                                            if (z2) {
                                                            }
                                                        } else {
                                                            z2 = false;
                                                            int i2022 = mjr.a;
                                                            if (i19 == 2) {
                                                            }
                                                            if (z2) {
                                                            }
                                                        }
                                                    } catch (oah e7) {
                                                        throw new ocp("Muxer error", e7, 7001);
                                                    }
                                                }
                                            } else {
                                                odh odhVar4 = odmVar.a;
                                                int i23 = odmVar.b;
                                                if (odhVar4.f) {
                                                    SparseArray sparseArray4 = odhVar4.e;
                                                    if (mgb.U(sparseArray4, i23)) {
                                                        odg odgVar2 = (odg) sparseArray4.get(i23);
                                                        odhVar4.j = Math.max(0L, Math.min(odhVar4.j, odgVar2.c));
                                                        odhVar4.k = Math.max(odhVar4.k, odgVar2.f);
                                                        odf odfVar = odhVar4.d;
                                                        mau mauVar = odgVar2.a;
                                                        long j7 = odgVar2.f;
                                                        if (j7 > 0) {
                                                            j = 0;
                                                            long j8 = odgVar2.d;
                                                            if (j8 > 0) {
                                                                long j9 = odgVar2.c;
                                                                if (j7 != j9) {
                                                                    iY = (int) mgb.y(j8, 8000000L, j7 - j9);
                                                                    int i24 = odgVar2.e;
                                                                    if (i23 != 1) {
                                                                        ocq ocqVar = ((oee) odfVar).a.f;
                                                                        ocqVar.g = mauVar.o;
                                                                        if (iY > 0) {
                                                                            i8 = iY;
                                                                            z7 = true;
                                                                        } else if (iY == -2147483647) {
                                                                            z7 = true;
                                                                            i8 = -2147483647;
                                                                        } else {
                                                                            i8 = iY;
                                                                            z7 = false;
                                                                        }
                                                                        mee.a(z7);
                                                                        ocqVar.c = i8;
                                                                        int i25 = mauVar.G;
                                                                        if (i25 != -1) {
                                                                            if (i25 > 0) {
                                                                                z9 = true;
                                                                                mee.a(z9);
                                                                                ocqVar.d = i25;
                                                                            } else if (i25 == -1) {
                                                                                i25 = -1;
                                                                                z9 = true;
                                                                                mee.a(z9);
                                                                                ocqVar.d = i25;
                                                                            } else {
                                                                                z9 = false;
                                                                                mee.a(z9);
                                                                                ocqVar.d = i25;
                                                                            }
                                                                        }
                                                                        int i26 = mauVar.H;
                                                                        if (i26 != -1) {
                                                                            if (i26 > 0) {
                                                                                z8 = true;
                                                                                mee.a(z8);
                                                                                ocqVar.e = i26;
                                                                            } else if (i26 == -2147483647) {
                                                                                i26 = -2147483647;
                                                                                z8 = true;
                                                                                mee.a(z8);
                                                                                ocqVar.e = i26;
                                                                            } else {
                                                                                z8 = false;
                                                                                mee.a(z8);
                                                                                ocqVar.e = i26;
                                                                            }
                                                                        }
                                                                    } else if (i23 == 2) {
                                                                        ocq ocqVar2 = ((oee) odfVar).a.f;
                                                                        ocqVar2.n = mauVar.o;
                                                                        if (iY > 0) {
                                                                            z3 = true;
                                                                            mee.a(z3);
                                                                            ocqVar2.h = iY;
                                                                            ocqVar2.i = mauVar.E;
                                                                            mee.a(i24 >= 0);
                                                                            ocqVar2.l = i24;
                                                                            i6 = mauVar.w;
                                                                            if (i6 != -1) {
                                                                                if (i6 > 0) {
                                                                                    z5 = true;
                                                                                } else if (i6 == -1) {
                                                                                    z5 = true;
                                                                                    i6 = -1;
                                                                                } else {
                                                                                    z5 = false;
                                                                                }
                                                                                mee.a(z5);
                                                                                ocqVar2.j = i6;
                                                                            }
                                                                            i7 = mauVar.v;
                                                                            if (i7 != -1) {
                                                                                if (i7 > 0) {
                                                                                    z4 = true;
                                                                                    mee.a(z4);
                                                                                    ocqVar2.k = i7;
                                                                                } else if (i7 == -1) {
                                                                                    i7 = -1;
                                                                                    z4 = true;
                                                                                    mee.a(z4);
                                                                                    ocqVar2.k = i7;
                                                                                } else {
                                                                                    z4 = false;
                                                                                    mee.a(z4);
                                                                                    ocqVar2.k = i7;
                                                                                }
                                                                            }
                                                                            i23 = 2;
                                                                        } else if (iY == -2147483647) {
                                                                            iY = -2147483647;
                                                                            z3 = true;
                                                                            mee.a(z3);
                                                                            ocqVar2.h = iY;
                                                                            ocqVar2.i = mauVar.E;
                                                                            mee.a(i24 >= 0);
                                                                            ocqVar2.l = i24;
                                                                            i6 = mauVar.w;
                                                                            if (i6 != -1) {
                                                                            }
                                                                            i7 = mauVar.v;
                                                                            if (i7 != -1) {
                                                                            }
                                                                            i23 = 2;
                                                                        } else {
                                                                            z3 = false;
                                                                            mee.a(z3);
                                                                            ocqVar2.h = iY;
                                                                            ocqVar2.i = mauVar.E;
                                                                            mee.a(i24 >= 0);
                                                                            ocqVar2.l = i24;
                                                                            i6 = mauVar.w;
                                                                            if (i6 != -1) {
                                                                            }
                                                                            i7 = mauVar.v;
                                                                            if (i7 != -1) {
                                                                            }
                                                                            i23 = 2;
                                                                        }
                                                                    }
                                                                    long j10 = odgVar2.f;
                                                                    int i27 = mjr.a;
                                                                    sparseArray4.delete(i23);
                                                                    if (sparseArray4.size() == 0) {
                                                                        odhVar4.g = true;
                                                                    }
                                                                    long jB = mgb.B(odhVar4.k - odhVar4.j);
                                                                    if (odhVar4.g) {
                                                                        long length = new File(odhVar4.b).length();
                                                                        long j11 = -1;
                                                                        if (length <= j) {
                                                                            length = -1;
                                                                        }
                                                                        if (jB >= j) {
                                                                            z6 = true;
                                                                            oeg oegVar = ((oee) odfVar).a;
                                                                            mee.a(z6);
                                                                            ocq ocqVar3 = oegVar.f;
                                                                            ocqVar3.a = jB;
                                                                            if (length > j) {
                                                                                j11 = length;
                                                                            }
                                                                            mee.b(true, a.u(j11, "Invalid file size = "));
                                                                            ocqVar3.b = j11;
                                                                            oer oerVar2 = oegVar.g;
                                                                            mee.f(oerVar2);
                                                                            oerVar2.c();
                                                                            oerVar2.f.g(4, 0, null).b();
                                                                        } else if (jB == -9223372036854775807L) {
                                                                            jB = -9223372036854775807L;
                                                                            z6 = true;
                                                                            oeg oegVar2 = ((oee) odfVar).a;
                                                                            mee.a(z6);
                                                                            ocq ocqVar32 = oegVar2.f;
                                                                            ocqVar32.a = jB;
                                                                            if (length > j) {
                                                                            }
                                                                            mee.b(true, a.u(j11, "Invalid file size = "));
                                                                            ocqVar32.b = j11;
                                                                            oer oerVar22 = oegVar2.g;
                                                                            mee.f(oerVar22);
                                                                            oerVar22.c();
                                                                            oerVar22.f.g(4, 0, null).b();
                                                                        } else {
                                                                            z6 = false;
                                                                            oeg oegVar22 = ((oee) odfVar).a;
                                                                            mee.a(z6);
                                                                            ocq ocqVar322 = oegVar22.f;
                                                                            ocqVar322.a = jB;
                                                                            if (length > j) {
                                                                            }
                                                                            mee.b(true, a.u(j11, "Invalid file size = "));
                                                                            ocqVar322.b = j11;
                                                                            oer oerVar222 = oegVar22.g;
                                                                            mee.f(oerVar222);
                                                                            oerVar222.c();
                                                                            oerVar222.f.g(4, 0, null).b();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            j = 0;
                                                        }
                                                        iY = -2147483647;
                                                        int i242 = odgVar2.e;
                                                        if (i23 != 1) {
                                                        }
                                                        long j102 = odgVar2.f;
                                                        int i272 = mjr.a;
                                                        sparseArray4.delete(i23);
                                                        if (sparseArray4.size() == 0) {
                                                        }
                                                        long jB2 = mgb.B(odhVar4.k - odhVar4.j);
                                                        if (odhVar4.g) {
                                                        }
                                                    }
                                                }
                                            }
                                            list = list2;
                                            if (odmVar.t() && odmVar.g()) {
                                            }
                                        }
                                        list2 = list;
                                        i11 = 2;
                                        i10 = 1;
                                        i13 = 0;
                                    }
                                    i14++;
                                    i11 = 2;
                                    i10 = 1;
                                    i13 = 0;
                                }
                                if (!oerVar.x) {
                                    int i28 = 0;
                                    int i29 = 0;
                                    int i30 = 0;
                                    while (true) {
                                        List list3 = oerVar.g;
                                        if (i30 >= list3.size()) {
                                            synchronized (oerVar.n) {
                                                oerVar.v = 2;
                                                oerVar.w = i28 / i29;
                                                break;
                                            }
                                        }
                                        boolean z12 = ((obv) oerVar.b.a.get(i30)).b;
                                        odj odjVar = oerVar.o;
                                        odjVar.a = 0;
                                        int iE = ((odu) list3.get(i30)).e(odjVar);
                                        if (iE != 2) {
                                            synchronized (oerVar.n) {
                                                oerVar.v = iE;
                                                oerVar.w = 0;
                                            }
                                            break;
                                        }
                                        i28 += odjVar.a;
                                        i29++;
                                        i30++;
                                    }
                                }
                                if (oerVar.k.g) {
                                    return true;
                                }
                                ((mfw) oerVar.f).b.sendEmptyMessageDelayed(3, 10L);
                                return true;
                            }
                            while (true) {
                                List list4 = oerVar.g;
                                if (i13 >= list4.size()) {
                                    return true;
                                }
                                ((odu) list4.get(i13)).h();
                                i13++;
                            }
                        } catch (ocp e8) {
                            e = e8;
                            i3 = 2;
                            oerVar.a(i3, e);
                            return true;
                        }
                    } catch (RuntimeException e9) {
                        oerVar.a(2, new ocp("Unexpected runtime error", e9, 1001));
                        return true;
                    }
                } catch (ocp e10) {
                    e = e10;
                    i3 = 2;
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(int i, final ocp ocpVar) throws oah {
        char c;
        final ekfw ekfwVar = new ekfw();
        int i2 = 0;
        while (true) {
            List list = this.g;
            if (i2 >= list.size()) {
                break;
            }
            odu oduVar = (odu) list.get(i2);
            oduVar.k();
            ekfwVar.j(oduVar.g.g());
            i2++;
        }
        boolean z = this.x;
        ocp ocpVar2 = null;
        if (!z) {
            synchronized (this.p) {
                this.x = true;
            }
            Log.i("TransformerInternal", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.6.1] [" + mgb.a + "] [" + mbp.a() + "]");
            int i3 = 0;
            while (true) {
                List list2 = this.j;
                if (i3 >= list2.size()) {
                    break;
                }
                try {
                    ((odm) list2.get(i3)).d();
                } catch (RuntimeException e) {
                    if (ocpVar2 == null) {
                        ocpVar2 = new ocp("Unexpected runtime error", e, 1001);
                        this.u = e;
                    }
                }
                i3++;
            }
            int i4 = 0;
            while (true) {
                List list3 = this.g;
                if (i4 < list3.size()) {
                    try {
                        ((odu) list3.get(i4)).g();
                    } catch (RuntimeException e2) {
                        if (ocpVar2 == null) {
                            ocpVar2 = new ocp("Unexpected runtime error", e2, 1001);
                            this.u = e2;
                        }
                    }
                    i4++;
                } else {
                    try {
                        try {
                            break;
                        } catch (RuntimeException e3) {
                            if (ocpVar2 == null) {
                                ocpVar2 = new ocp("Unexpected runtime error", e3, 1001);
                                this.u = e3;
                            }
                        }
                    } catch (oah e4) {
                        if (ocpVar2 == null) {
                            ocpVar2 = new ocp("Muxer error", e4, 7001);
                        }
                    }
                }
            }
            odh odhVar = this.k;
            if (i == 0) {
                c = 0;
            } else if (i == 1) {
                c = 1;
            } else {
                c = 2;
                if (i != 2) {
                    throw new IllegalStateException(a.g(i, "Unexpected end reason "));
                }
            }
            odhVar.f = false;
            oag oagVar = odhVar.l;
            if (oagVar != null) {
                try {
                    oagVar.close();
                } catch (oah e5) {
                    if (c == 1) {
                        String message = e5.getMessage();
                        mee.f(message);
                        if (message.equals("Failed to stop the MediaMuxer")) {
                        }
                    }
                    throw e5;
                }
            }
            mew mewVar = this.f;
            final HandlerThread handlerThread = this.z;
            handlerThread.getClass();
            mewVar.b(new Runnable() { // from class: oei
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    handlerThread.quitSafely();
                }
            });
        }
        if (i == 1) {
            this.l.e();
            return;
        }
        if (ocpVar == null) {
            ocpVar = ocpVar2;
        }
        if (ocpVar == null) {
            if (z) {
                return;
            }
            mee.c(this.y.b(new Runnable() { // from class: oek
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX DEBUG: Multi-variable search result rejected for r12v3, resolved type: E */
                /* JADX DEBUG: Multi-variable search result rejected for r1v10, resolved type: E */
                /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: E */
                /* JADX DEBUG: Multi-variable search result rejected for r8v1, resolved type: E */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() throws Exception {
                    boolean z2;
                    oer oerVar = this.a;
                    oat oatVar = oerVar.d;
                    ekgb ekgbVarG = ekfwVar.g();
                    String str = oatVar.b;
                    String str2 = oatVar.c;
                    oeg oegVar = ((oee) oerVar.e).a;
                    ocq ocqVar = oegVar.f;
                    ocqVar.c(ekgbVarG);
                    if (str != null) {
                        ocqVar.f = str;
                    }
                    if (str2 != null) {
                        ocqVar.m = str2;
                    }
                    oegVar.g = null;
                    int i5 = oegVar.j;
                    boolean z3 = true;
                    if (i5 != 1) {
                        if (i5 == 2) {
                            oegVar.j = 3;
                            long j = odh.a;
                            throw null;
                        }
                        if (i5 == 3) {
                            oegVar.j = 4;
                            throw null;
                        }
                        if (i5 == 5) {
                            oegVar.j = 6;
                            oay oayVar = oegVar.h;
                            mee.f(oayVar);
                            throw null;
                        }
                        if (i5 != 6) {
                            oegVar.c();
                            return;
                        } else {
                            ocqVar.o = 1;
                            oegVar.c();
                            return;
                        }
                    }
                    oegVar.j = 2;
                    oay oayVar2 = oegVar.h;
                    mee.f(oayVar2);
                    oax oaxVar = new oax(oayVar2);
                    ArrayList arrayList = new ArrayList();
                    int i6 = 0;
                    while (true) {
                        ekgb ekgbVar = oayVar2.a;
                        if (i6 >= ekgbVar.size()) {
                            mee.b(!arrayList.isEmpty(), "The composition must contain at least one EditedMediaItemSequence.");
                            oaxVar.a = ekgb.n(arrayList);
                            oaxVar.a();
                            throw null;
                        }
                        obv obvVar = (obv) ekgbVar.get(i6);
                        ekgb ekgbVar2 = obvVar.a;
                        ArrayList arrayList2 = new ArrayList();
                        int i7 = 0;
                        while (i7 < ((ekoe) ekgbVar2).c) {
                            obt obtVar = (obt) ekgbVar2.get(i7);
                            mbo mboVarA = obtVar.a;
                            long j2 = obtVar.e;
                            oca ocaVar = obtVar.g;
                            if (i7 == 0) {
                                mbf mbfVar = mboVarA.e;
                                mbe mbeVar = new mbe(mbfVar);
                                z2 = z3;
                                long jW = mgb.w(mbfVar.b + mgb.B(0L));
                                mee.a(jW >= 0 ? z2 : false);
                                mbeVar.a = jW;
                                mbf mbfVar2 = new mbf(mbeVar);
                                mbd mbdVar = new mbd(mboVarA);
                                mbdVar.b = new mbe(mbfVar2);
                                mboVarA = mbdVar.a();
                                i7 = 0;
                            } else {
                                z2 = z3;
                            }
                            arrayList2.add(new obt(mboVarA, true, j2, ocaVar));
                            i7++;
                            z3 = z2;
                        }
                        obu obuVar = new obu(arrayList2);
                        boolean z4 = obvVar.b;
                        arrayList.add(new obv(obuVar));
                        i6++;
                    }
                }
            }));
        } else if (z) {
            Log.w("TransformerInternal", "Export error after export ended", ocpVar);
        } else {
            mee.c(this.y.b(new Runnable() { // from class: oej
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() throws Exception {
                    final ocp ocpVar3 = ocpVar;
                    int i5 = ocpVar3.b;
                    oer oerVar = this.a;
                    oen oenVar = oerVar.e;
                    ekgb ekgbVarG = ekfwVar.g();
                    oat oatVar = oerVar.d;
                    String str = oatVar.b;
                    String str2 = oatVar.c;
                    if (i5 == 7003) {
                        oeg oegVar = ((oee) oenVar).a;
                        if (oegVar.g() || oegVar.f()) {
                            oegVar.g = null;
                            ocq ocqVar = oegVar.f;
                            ocqVar.b();
                            ocqVar.o = 6;
                            oegVar.j = 0;
                            oay oayVar = oegVar.h;
                            mee.f(oayVar);
                            String str3 = oegVar.i;
                            mee.f(str3);
                            oaf oafVar = oegVar.d;
                            oee oeeVar = oegVar.e;
                            oegVar.i(oayVar, new odh(str3, oafVar, oeeVar), oeeVar);
                            return;
                        }
                        i5 = 7003;
                    }
                    final oeg oegVar2 = ((oee) oenVar).a;
                    ocq ocqVar2 = oegVar2.f;
                    ocqVar2.c(ekgbVarG);
                    if (str != null) {
                        ocqVar2.f = str;
                    }
                    if (str2 != null) {
                        ocqVar2.m = str2;
                    }
                    ocqVar2.p = ocpVar3;
                    oegVar2.b();
                    ocs ocsVarA = ocqVar2.a();
                    mez mezVar = new mez() { // from class: ody
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.mez
                        public final void a(Object obj) {
                            oay oayVar2 = oegVar2.h;
                            mee.f(oayVar2);
                            ((oef) obj).b(oayVar2, ocpVar3);
                        }
                    };
                    mfc mfcVar = oegVar2.c;
                    mfcVar.d(-1, mezVar);
                    mfcVar.c();
                    if (oegVar2.e()) {
                        odj odjVar = new odj();
                        int i6 = oegVar2.a(odjVar) == 2 ? odjVar.a : -1;
                        obz obzVar = oegVar2.k;
                        mee.f(obzVar);
                        EditingEndedEvent.Builder errorCode = obzVar.a(3).setErrorCode(obz.a.get(i5, 1));
                        if (i6 != -1) {
                            errorCode.setFinalProgressPercent(i6);
                        }
                        List listC = obz.c(ocsVarA.q);
                        for (int i7 = 0; i7 < listC.size(); i7++) {
                            errorCode.addInputMediaItemInfo(ait$$ExternalSyntheticApiModelOutline0.m129m(listC.get(i7)));
                        }
                        errorCode.setOutputMediaItemInfo(obz.b(ocsVarA));
                        oby obyVar = obzVar.b;
                        obyVar.a(errorCode.build());
                        try {
                            obyVar.close();
                        } catch (Exception e6) {
                            mff.d("EditingMetricsCollector", "error while closing the metrics reporter", e6);
                        }
                    }
                    oegVar2.j = 0;
                    oegVar2.g = null;
                }
            }));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(ocp ocpVar) {
        synchronized (this.p) {
            if (this.x) {
                Log.w("TransformerInternal", "Export error after export ended", ocpVar);
            } else {
                c();
                this.f.g(4, 2, ocpVar).b();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        mee.d(this.z.isAlive(), "Internal thread is dead.");
    }
}
