package com.google.firebase.messaging;

import android.R;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.car.app.model.Alert;
import com.android.vcard.VCardConfig;
import com.google.android.gms.cloudmessaging.CloudMessage;
import defpackage.dbgn;
import defpackage.dbgo;
import defpackage.dbgp;
import defpackage.dbgs;
import defpackage.dbgu;
import defpackage.dccs;
import defpackage.dcdb;
import defpackage.dclh;
import defpackage.dcnq;
import defpackage.defr;
import defpackage.degc;
import defpackage.erzj;
import defpackage.eshb;
import defpackage.eshc;
import defpackage.esik;
import defpackage.esim;
import defpackage.esir;
import defpackage.esjm;
import defpackage.esjo;
import defpackage.esjq;
import defpackage.esju;
import defpackage.esjy;
import defpackage.esjz;
import defpackage.eskv;
import defpackage.eskw;
import defpackage.eskx;
import defpackage.esky;
import defpackage.eskz;
import defpackage.kvj;
import defpackage.kvq;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class FirebaseMessagingService extends esir {
    private static final Queue a = new ArrayDeque(10);
    private dcdb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v114, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r0v121, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r0v208, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r0v209, resolved type: int */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03f9 A[PHI: r4
      0x03f9: PHI (r4v49 java.lang.String) = (r4v0 java.lang.String), (r4v50 java.lang.String) binds: [B:234:0x041d, B:225:0x03f8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0408 A[Catch: all -> 0x08ac, TryCatch #12 {all -> 0x08ac, blocks: (B:182:0x0308, B:185:0x0316, B:202:0x0367, B:204:0x0373, B:205:0x0387, B:206:0x0391, B:208:0x0397, B:210:0x039b, B:215:0x03ac, B:216:0x03b3, B:220:0x03ca, B:222:0x03d8, B:224:0x03de, B:227:0x03fc, B:229:0x0408, B:231:0x040e, B:233:0x0419, B:235:0x041f, B:232:0x0414, B:214:0x03aa, B:213:0x039f, B:188:0x0325, B:190:0x0337, B:191:0x033b, B:193:0x0341, B:195:0x034b), top: B:453:0x0308, inners: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0414 A[Catch: all -> 0x08ac, TryCatch #12 {all -> 0x08ac, blocks: (B:182:0x0308, B:185:0x0316, B:202:0x0367, B:204:0x0373, B:205:0x0387, B:206:0x0391, B:208:0x0397, B:210:0x039b, B:215:0x03ac, B:216:0x03b3, B:220:0x03ca, B:222:0x03d8, B:224:0x03de, B:227:0x03fc, B:229:0x0408, B:231:0x040e, B:233:0x0419, B:235:0x041f, B:232:0x0414, B:214:0x03aa, B:213:0x039f, B:188:0x0325, B:190:0x0337, B:191:0x033b, B:193:0x0341, B:195:0x034b), top: B:453:0x0308, inners: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x041f A[Catch: all -> 0x08ac, TRY_LEAVE, TryCatch #12 {all -> 0x08ac, blocks: (B:182:0x0308, B:185:0x0316, B:202:0x0367, B:204:0x0373, B:205:0x0387, B:206:0x0391, B:208:0x0397, B:210:0x039b, B:215:0x03ac, B:216:0x03b3, B:220:0x03ca, B:222:0x03d8, B:224:0x03de, B:227:0x03fc, B:229:0x0408, B:231:0x040e, B:233:0x0419, B:235:0x041f, B:232:0x0414, B:214:0x03aa, B:213:0x039f, B:188:0x0325, B:190:0x0337, B:191:0x033b, B:193:0x0341, B:195:0x034b), top: B:453:0x0308, inners: #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x050c A[Catch: all -> 0x08aa, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x051a A[Catch: all -> 0x08aa, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0550 A[Catch: all -> 0x08aa, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x055f A[Catch: all -> 0x08aa, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x056d A[Catch: all -> 0x08aa, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x05aa A[Catch: all -> 0x08aa, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:323:0x060a  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x060c A[Catch: all -> 0x08aa, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x063a A[Catch: all -> 0x08aa, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0649 A[Catch: all -> 0x08aa, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x066a A[Catch: all -> 0x08aa, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0677 A[Catch: all -> 0x08aa, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:342:0x06a1 A[Catch: all -> 0x08aa, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:346:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x06b3 A[Catch: all -> 0x08aa, TRY_ENTER, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:353:0x06de A[Catch: all -> 0x08aa, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:356:0x06ec  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x06ee A[Catch: all -> 0x08aa, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0710 A[Catch: all -> 0x08aa, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0753 A[Catch: all -> 0x08aa, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0765  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x07a8 A[Catch: all -> 0x08aa, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:385:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x07b6 A[Catch: all -> 0x08aa, TRY_LEAVE, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x083a A[Catch: all -> 0x08aa, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0857 A[Catch: all -> 0x08aa, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0861 A[Catch: all -> 0x08aa, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0872 A[Catch: all -> 0x08aa, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0891 A[Catch: all -> 0x08aa, TryCatch #9 {all -> 0x08aa, blocks: (B:243:0x044a, B:245:0x0467, B:246:0x046a, B:248:0x0476, B:249:0x0484, B:251:0x0490, B:253:0x0498, B:276:0x04fd, B:278:0x050c, B:279:0x0512, B:289:0x0550, B:290:0x0553, B:292:0x055f, B:321:0x0602, B:326:0x063a, B:327:0x063d, B:329:0x0649, B:330:0x064f, B:332:0x066a, B:333:0x066d, B:342:0x06a1, B:343:0x06a7, B:353:0x06de, B:354:0x06e4, B:361:0x0710, B:362:0x0716, B:364:0x0722, B:369:0x0753, B:370:0x075d, B:382:0x07a8, B:383:0x07ab, B:400:0x083a, B:401:0x0849, B:403:0x0857, B:404:0x0859, B:406:0x0861, B:407:0x0863, B:409:0x0872, B:410:0x0887, B:412:0x0891, B:413:0x0896, B:386:0x07b6, B:387:0x07b9, B:389:0x07bf, B:391:0x07cc, B:392:0x07de, B:393:0x07e5, B:394:0x07e6, B:395:0x07ed, B:397:0x07ef, B:398:0x0819, B:373:0x0767, B:375:0x076e, B:377:0x0777, B:378:0x0780, B:379:0x0787, B:380:0x0788, B:366:0x072b, B:357:0x06ee, B:359:0x06f4, B:347:0x06b3, B:349:0x06ba, B:351:0x06c2, B:336:0x0677, B:338:0x067e, B:340:0x0685, B:324:0x060c, B:307:0x05aa, B:308:0x05be, B:310:0x05c4, B:312:0x05d2, B:314:0x05da, B:316:0x05e2, B:317:0x05e6, B:319:0x05ef, B:320:0x05f8, B:293:0x056d, B:295:0x0579, B:296:0x057f, B:298:0x0585, B:301:0x058d, B:302:0x059b, B:304:0x05a1, B:282:0x051a, B:284:0x0522, B:286:0x052a, B:287:0x0548, B:256:0x04a1, B:258:0x04a9, B:261:0x04b0, B:263:0x04ce, B:265:0x04d7, B:273:0x04f4, B:267:0x04dd, B:270:0x04e6, B:237:0x0429, B:239:0x0433, B:241:0x043f, B:240:0x043b), top: B:448:0x0429, inners: #4, #18, #19, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x08b3  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x08c1  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x08de  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0904  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x022d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0767 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0722 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:467:0x019c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ec  */
    @Override // defpackage.esir
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Intent intent) throws Throwable {
        String stringExtra;
        char c;
        int i;
        Bundle extras;
        String str;
        ExecutorService executorService;
        int identifier;
        String strE;
        Uri defaultUri;
        String strE2;
        Intent launchIntentForPackage;
        PendingIntent activity;
        PendingIntent broadcast;
        Integer numB;
        CharSequence charSequenceE;
        Integer numB2;
        Integer numB3;
        Integer numB4;
        String strE3;
        Long lValueOf;
        JSONArray jSONArrayG;
        long[] jArr;
        JSONArray jSONArrayG2;
        int[] iArr;
        String strE4;
        String string;
        ApplicationInfo applicationInfo;
        Context contextA;
        SharedPreferences sharedPreferences;
        ApplicationInfo applicationInfo2;
        boolean z;
        int iIntValue;
        int i2;
        String string2;
        String string3;
        long j;
        dcdb dcdbVar;
        String str2 = "fcm_fallback_notification_channel";
        String action = intent.getAction();
        if (!"com.google.android.c2dm.intent.RECEIVE".equals(action) && !"com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(action)) {
            if ("com.google.firebase.messaging.NEW_TOKEN".equals(action)) {
                b(intent.getStringExtra("token"));
                return;
            } else {
                Log.d("FirebaseMessaging", "Unknown intent action: ".concat(String.valueOf(intent.getAction())));
                return;
            }
        }
        String stringExtra2 = intent.getStringExtra("google.message_id");
        if (TextUtils.isEmpty(stringExtra2)) {
            stringExtra = intent.getStringExtra("message_type");
            if (stringExtra == null) {
                stringExtra = "gcm";
            }
            switch (stringExtra.hashCode()) {
                case -2062414158:
                    if (stringExtra.equals("deleted_messages")) {
                        c = 1;
                        break;
                    } else {
                        c = 65535;
                        break;
                    }
                case 102161:
                    if (stringExtra.equals("gcm")) {
                        c = 0;
                        break;
                    }
                    break;
                case 814694033:
                    if (stringExtra.equals("send_error")) {
                        c = 3;
                        break;
                    }
                    break;
                case 814800675:
                    if (stringExtra.equals("send_event")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                if (c != 1) {
                    if (c == 2) {
                        intent.getStringExtra("google.message_id");
                    } else if (c != 3) {
                        Log.w("FirebaseMessaging", "Received message with unknown type: ".concat(stringExtra));
                    } else {
                        if (intent.getStringExtra("google.message_id") == null) {
                            intent.getStringExtra("message_id");
                        }
                        new esjy(intent.getStringExtra("error"));
                    }
                }
                str = "google.product_id";
            } else {
                if (esjo.f(intent)) {
                    esjo.d("_nr", intent.getExtras());
                }
                if (intent == null || esjo.e(intent)) {
                    i = 1;
                    extras = intent.getExtras();
                    if (extras == null) {
                        extras = new Bundle();
                    }
                    extras.remove("androidx.content.wakelockid");
                    if (esjq.i(extras)) {
                        esjq esjqVar = new esjq(extras);
                        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new dcnq("Firebase-Messaging-Network-Io"));
                        try {
                            if (esjqVar.h("gcm.n.noui")) {
                                str = "google.product_id";
                                executorService = executorServiceNewSingleThreadExecutor;
                            } else {
                                if (!((KeyguardManager) getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
                                    int iMyPid = Process.myPid();
                                    List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) getSystemService("activity")).getRunningAppProcesses();
                                    if (runningAppProcesses != null) {
                                        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                ActivityManager.RunningAppProcessInfo next = it.next();
                                                if (next.pid == iMyPid) {
                                                    if (next.importance == 100) {
                                                        executorServiceNewSingleThreadExecutor.shutdown();
                                                        if (esjo.f(intent)) {
                                                            esjo.d("_nf", intent.getExtras());
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        str = "google.product_id";
                                        a(new esju(extras));
                                    }
                                }
                                final esjm esjmVarA = esjm.a(esjqVar.e("gcm.n.image"));
                                if (esjmVarA != null) {
                                    final defr defrVar = new defr();
                                    esjmVarA.b = executorServiceNewSingleThreadExecutor.submit(new Runnable() { // from class: esjl
                                        /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION, THROW, IF] complete} */
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
                                        @Override // java.lang.Runnable
                                        public final void run() throws IOException {
                                            byte[] bArrA;
                                            defr defrVar2 = defrVar;
                                            try {
                                                boolean zIsLoggable = Log.isLoggable("FirebaseMessaging", 4);
                                                esjm esjmVar = esjmVarA;
                                                if (zIsLoggable) {
                                                    Log.i("FirebaseMessaging", "Starting download of: ".concat(esjmVar.a.toString()));
                                                }
                                                URL url = esjmVar.a;
                                                URLConnection uRLConnectionOpenConnection = url.openConnection();
                                                if (uRLConnectionOpenConnection.getContentLength() > 1048576) {
                                                    throw new IOException("Content-Length exceeds max size of 1048576");
                                                }
                                                InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
                                                try {
                                                    esii esiiVar = new esii(inputStream);
                                                    ArrayDeque arrayDeque = new ArrayDeque(20);
                                                    int i3 = 0;
                                                    int iHighestOneBit = Integer.highestOneBit(0);
                                                    int iMin = Math.min(8192, Math.max(128, iHighestOneBit + iHighestOneBit));
                                                    int i4 = 0;
                                                    loop0: while (true) {
                                                        if (i4 < 2147483639) {
                                                            int iMin2 = Math.min(iMin, 2147483639 - i4);
                                                            byte[] bArr = new byte[iMin2];
                                                            arrayDeque.add(bArr);
                                                            int i5 = i3;
                                                            while (i5 < iMin2) {
                                                                int i6 = esiiVar.read(bArr, i5, iMin2 - i5);
                                                                if (i6 == -1) {
                                                                    bArrA = esij.a(arrayDeque, i4);
                                                                    break loop0;
                                                                } else {
                                                                    i5 += i6;
                                                                    i4 += i6;
                                                                }
                                                            }
                                                            long j2 = iMin * (iMin < 4096 ? 4 : 2);
                                                            iMin = j2 > 2147483647L ? Alert.DURATION_SHOW_INDEFINITELY : j2 < -2147483648L ? Integer.MIN_VALUE : (int) j2;
                                                            i3 = 0;
                                                        } else {
                                                            if (esiiVar.read() != -1) {
                                                                throw new OutOfMemoryError("input is too large to fit in a byte array");
                                                            }
                                                            bArrA = esij.a(arrayDeque, 2147483639);
                                                        }
                                                    }
                                                    if (inputStream != null) {
                                                        inputStream.close();
                                                    }
                                                    if (Log.isLoggable("FirebaseMessaging", 2)) {
                                                        Log.v("FirebaseMessaging", "Downloaded " + bArrA.length + " bytes from " + url.toString());
                                                    }
                                                    int length = bArrA.length;
                                                    if (length > 1048576) {
                                                        throw new IOException("Image exceeds max size of 1048576");
                                                    }
                                                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrA, 0, length);
                                                    if (bitmapDecodeByteArray == null) {
                                                        throw new IOException("Failed to decode image: ".concat(url.toString()));
                                                    }
                                                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                                                        Log.d("FirebaseMessaging", "Successfully downloaded image: ".concat(url.toString()));
                                                    }
                                                    defrVar2.b(bitmapDecodeByteArray);
                                                } finally {
                                                }
                                            } catch (Exception e) {
                                                defrVar2.a(e);
                                            }
                                        }
                                    });
                                    esjmVarA.c = defrVar.a;
                                }
                                int i3 = esik.a;
                                try {
                                    applicationInfo = getPackageManager().getApplicationInfo(getPackageName(), 128);
                                } catch (PackageManager.NameNotFoundException e) {
                                    Log.w("FirebaseMessaging", "Couldn't get own application info: ".concat(e.toString()));
                                }
                                Bundle bundle = (applicationInfo == null || applicationInfo.metaData == null) ? Bundle.EMPTY : applicationInfo.metaData;
                                Bundle bundle2 = bundle;
                                String strE5 = esjqVar.e("gcm.n.android_channel_id");
                                if (getPackageManager().getApplicationInfo(getPackageName(), 0).targetSdkVersion < 26) {
                                    executorService = executorServiceNewSingleThreadExecutor;
                                    str2 = null;
                                } else {
                                    NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
                                    if (TextUtils.isEmpty(strE5)) {
                                        strE5 = bundle2.getString("com.google.firebase.messaging.default_notification_channel_id");
                                        if (TextUtils.isEmpty(strE5)) {
                                            if (notificationManager.getNotificationChannel(strE5) == null) {
                                                Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                                            }
                                            str2 = strE5;
                                            executorService = executorServiceNewSingleThreadExecutor;
                                        } else {
                                            Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                                        }
                                        if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") != null) {
                                            executorService = executorServiceNewSingleThreadExecutor;
                                            try {
                                                int identifier2 = getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", getPackageName());
                                                if (identifier2 == 0) {
                                                    Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                                                    string = "Misc";
                                                } else {
                                                    string = getString(identifier2);
                                                }
                                                notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
                                            } catch (Throwable th) {
                                                th = th;
                                                executorService.shutdown();
                                                throw th;
                                            }
                                        } else {
                                            executorService = executorServiceNewSingleThreadExecutor;
                                        }
                                    } else {
                                        if (notificationManager.getNotificationChannel(strE5) == null) {
                                            Log.w("FirebaseMessaging", "Notification Channel requested (" + strE5 + ") has not been created by the app. Manifest configuration, or default, value will be used.");
                                            strE5 = bundle2.getString("com.google.firebase.messaging.default_notification_channel_id");
                                            if (TextUtils.isEmpty(strE5)) {
                                            }
                                            if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") != null) {
                                            }
                                        }
                                        str2 = strE5;
                                        executorService = executorServiceNewSingleThreadExecutor;
                                    }
                                }
                                String packageName = getPackageName();
                                Resources resources = getResources();
                                PackageManager packageManager = getPackageManager();
                                kvq kvqVar = new kvq(this, str2);
                                CharSequence charSequenceD = esjqVar.d(resources, packageName, "gcm.n.title");
                                if (!TextUtils.isEmpty(charSequenceD)) {
                                    kvqVar.i(charSequenceD);
                                }
                                CharSequence charSequenceD2 = esjqVar.d(resources, packageName, "gcm.n.body");
                                if (!TextUtils.isEmpty(charSequenceD2)) {
                                    kvqVar.h(charSequenceD2);
                                    kvj kvjVar = new kvj();
                                    kvjVar.e(charSequenceD2);
                                    kvqVar.u(kvjVar);
                                }
                                String strE6 = esjqVar.e("gcm.n.icon");
                                if (TextUtils.isEmpty(strE6)) {
                                    str = "google.product_id";
                                } else {
                                    identifier = resources.getIdentifier(strE6, "drawable", packageName);
                                    if ((identifier == 0 || !esik.c(resources, identifier)) && ((identifier = resources.getIdentifier(strE6, "mipmap", packageName)) == 0 || !esik.c(resources, identifier))) {
                                        StringBuilder sb = new StringBuilder();
                                        str = "google.product_id";
                                        sb.append("Icon resource ");
                                        sb.append(strE6);
                                        sb.append(" not found. Notification will use default icon.");
                                        Log.w("FirebaseMessaging", sb.toString());
                                    }
                                    str = "google.product_id";
                                    kvqVar.r(identifier);
                                    strE = esjqVar.e("gcm.n.sound2");
                                    if (TextUtils.isEmpty(strE)) {
                                        strE = esjqVar.e("gcm.n.sound");
                                    }
                                    if (TextUtils.isEmpty(strE)) {
                                        defaultUri = null;
                                    } else if ("default".equals(strE) || resources.getIdentifier(strE, "raw", packageName) == 0) {
                                        defaultUri = RingtoneManager.getDefaultUri(2);
                                    } else {
                                        defaultUri = Uri.parse("android.resource://" + packageName + "/raw/" + strE);
                                    }
                                    if (defaultUri != null) {
                                        kvqVar.t(defaultUri);
                                    }
                                    strE2 = esjqVar.e("gcm.n.click_action");
                                    if (TextUtils.isEmpty(strE2)) {
                                        String strE7 = esjqVar.e("gcm.n.link_android");
                                        if (TextUtils.isEmpty(strE7)) {
                                            strE7 = esjqVar.e("gcm.n.link");
                                        }
                                        Uri uri = !TextUtils.isEmpty(strE7) ? Uri.parse(strE7) : null;
                                        if (uri != null) {
                                            launchIntentForPackage = new Intent("android.intent.action.VIEW");
                                            launchIntentForPackage.setPackage(packageName);
                                            launchIntentForPackage.setData(uri);
                                        } else {
                                            launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                                            if (launchIntentForPackage == null) {
                                                Log.w("FirebaseMessaging", "No activity found to launch app");
                                            }
                                        }
                                    } else {
                                        launchIntentForPackage = new Intent(strE2);
                                        launchIntentForPackage.setPackage(packageName);
                                        launchIntentForPackage.setFlags(VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES);
                                    }
                                    if (launchIntentForPackage == null) {
                                        activity = null;
                                    } else {
                                        launchIntentForPackage.addFlags(VCardConfig.FLAG_APPEND_TYPE_PARAM);
                                        Bundle bundle3 = esjqVar.a;
                                        Bundle bundle4 = new Bundle(bundle3);
                                        for (String str3 : bundle3.keySet()) {
                                            if (str3.startsWith("google.c.") || str3.startsWith("gcm.n.") || str3.startsWith("gcm.notification.")) {
                                                bundle4.remove(str3);
                                            }
                                        }
                                        launchIntentForPackage.putExtras(bundle4);
                                        if (esik.d(esjqVar)) {
                                            launchIntentForPackage.putExtra("gcm.n.analytics_data", esjqVar.a());
                                        }
                                        activity = PendingIntent.getActivity(this, esik.a(), launchIntentForPackage, 1140850688);
                                    }
                                    kvqVar.g = activity;
                                    broadcast = !esik.d(esjqVar) ? null : PendingIntent.getBroadcast(this, esik.a(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(getPackageName()).putExtra("wrapped_intent", new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(esjqVar.a())), 1140850688);
                                    if (broadcast != null) {
                                        kvqVar.k(broadcast);
                                    }
                                    numB = esik.b(this, esjqVar.e("gcm.n.color"), bundle2);
                                    if (numB != null) {
                                        kvqVar.C = numB.intValue();
                                    }
                                    kvqVar.g(!esjqVar.h("gcm.n.sticky"));
                                    kvqVar.x = esjqVar.h("gcm.n.local_only");
                                    charSequenceE = esjqVar.e("gcm.n.ticker");
                                    if (charSequenceE != null) {
                                        kvqVar.w(charSequenceE);
                                    }
                                    numB2 = esjqVar.b("gcm.n.notification_priority");
                                    if (numB2 != null) {
                                        if (numB2.intValue() < -2 || numB2.intValue() > 2) {
                                            Log.w("FirebaseMessaging", "notificationPriority is invalid " + numB2 + ". Skipping setting notificationPriority.");
                                            numB2 = null;
                                        }
                                        if (numB2 != null) {
                                            kvqVar.l = numB2.intValue();
                                        }
                                        numB3 = esjqVar.b("gcm.n.visibility");
                                        if (numB3 != null) {
                                            if (numB3.intValue() < -1 || numB3.intValue() > i) {
                                                Log.w("NotificationParams", "visibility is invalid: " + numB3 + ". Skipping setting visibility.");
                                                numB3 = null;
                                            }
                                            if (numB3 != null) {
                                                kvqVar.D = numB3.intValue();
                                            }
                                            numB4 = esjqVar.b("gcm.n.notification_count");
                                            if (numB4 != null) {
                                                if (numB4.intValue() < 0) {
                                                    Log.w("FirebaseMessaging", "notificationCount is invalid: " + numB4 + ". Skipping setting notificationCount.");
                                                    numB4 = null;
                                                }
                                                if (numB4 != null) {
                                                    kvqVar.k = numB4.intValue();
                                                }
                                                strE3 = esjqVar.e("gcm.n.event_time");
                                                if (TextUtils.isEmpty(strE3)) {
                                                    try {
                                                        lValueOf = Long.valueOf(Long.parseLong(strE3));
                                                    } catch (NumberFormatException unused) {
                                                        Log.w("NotificationParams", "Couldn't parse value of " + esjq.f("gcm.n.event_time") + "(" + strE3 + ") into a long");
                                                    }
                                                    if (lValueOf != null) {
                                                        kvqVar.m = true;
                                                        kvqVar.y(lValueOf.longValue());
                                                    }
                                                    jSONArrayG = esjqVar.g("gcm.n.vibrate_timings");
                                                    if (jSONArrayG != null) {
                                                        jArr = null;
                                                        if (jArr != null) {
                                                            kvqVar.x(jArr);
                                                        }
                                                        jSONArrayG2 = esjqVar.g("gcm.n.light_settings");
                                                        if (jSONArrayG2 != null) {
                                                            iArr = null;
                                                            if (iArr != null) {
                                                                kvqVar.n(iArr[0], iArr[1], iArr[2]);
                                                            }
                                                            boolean zH = esjqVar.h("gcm.n.default_sound");
                                                            boolean z2 = zH;
                                                            if (esjqVar.h("gcm.n.default_vibrate_timings")) {
                                                                z2 = (zH ? 1 : 0) | 2;
                                                            }
                                                            int i4 = z2;
                                                            if (esjqVar.h("gcm.n.default_light_settings")) {
                                                                i4 = (z2 ? 1 : 0) | 4;
                                                            }
                                                            kvqVar.j(i4);
                                                            strE4 = esjqVar.e("gcm.n.tag");
                                                            if (TextUtils.isEmpty(strE4)) {
                                                                strE4 = "FCM-Notification:" + SystemClock.uptimeMillis();
                                                            }
                                                            esim.a(kvqVar, esjmVarA);
                                                            if (Log.isLoggable("FirebaseMessaging", 3)) {
                                                                Log.d("FirebaseMessaging", "Showing notification");
                                                            }
                                                            ((NotificationManager) getSystemService("notification")).notify(strE4, 0, kvqVar.a());
                                                        } else {
                                                            int[] iArr2 = new int[3];
                                                            try {
                                                            } catch (IllegalArgumentException e2) {
                                                                Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayG2.toString() + ". " + e2.getMessage() + ". Skipping setting LightSettings");
                                                            } catch (JSONException unused2) {
                                                                Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayG2.toString() + ". Skipping setting LightSettings");
                                                            }
                                                            if (jSONArrayG2.length() != 3) {
                                                                throw new JSONException("lightSettings don't have all three fields");
                                                            }
                                                            int color = Color.parseColor(jSONArrayG2.optString(0));
                                                            if (color == -16777216) {
                                                                throw new IllegalArgumentException("Transparent color is invalid");
                                                            }
                                                            iArr2[0] = color;
                                                            iArr2[1] = jSONArrayG2.optInt(1);
                                                            iArr2[2] = jSONArrayG2.optInt(2);
                                                            iArr = iArr2;
                                                            if (iArr != null) {
                                                            }
                                                            boolean zH2 = esjqVar.h("gcm.n.default_sound");
                                                            boolean z22 = zH2;
                                                            if (esjqVar.h("gcm.n.default_vibrate_timings")) {
                                                            }
                                                            int i42 = z22;
                                                            if (esjqVar.h("gcm.n.default_light_settings")) {
                                                            }
                                                            kvqVar.j(i42);
                                                            strE4 = esjqVar.e("gcm.n.tag");
                                                            if (TextUtils.isEmpty(strE4)) {
                                                            }
                                                            esim.a(kvqVar, esjmVarA);
                                                            if (Log.isLoggable("FirebaseMessaging", 3)) {
                                                            }
                                                            ((NotificationManager) getSystemService("notification")).notify(strE4, 0, kvqVar.a());
                                                        }
                                                    } else {
                                                        try {
                                                        } catch (NumberFormatException | JSONException unused3) {
                                                            Log.w("NotificationParams", "User defined vibrateTimings is invalid: " + jSONArrayG.toString() + ". Skipping setting vibrateTimings.");
                                                        }
                                                        if (jSONArrayG.length() <= 1) {
                                                            throw new JSONException("vibrateTimings have invalid length");
                                                        }
                                                        int length = jSONArrayG.length();
                                                        jArr = new long[length];
                                                        for (int i5 = 0; i5 < length; i5++) {
                                                            jArr[i5] = jSONArrayG.optLong(i5);
                                                        }
                                                        if (jArr != null) {
                                                        }
                                                        jSONArrayG2 = esjqVar.g("gcm.n.light_settings");
                                                        if (jSONArrayG2 != null) {
                                                        }
                                                    }
                                                } else {
                                                    lValueOf = null;
                                                    if (lValueOf != null) {
                                                    }
                                                    jSONArrayG = esjqVar.g("gcm.n.vibrate_timings");
                                                    if (jSONArrayG != null) {
                                                    }
                                                }
                                            } else {
                                                numB4 = null;
                                                if (numB4 != null) {
                                                }
                                                strE3 = esjqVar.e("gcm.n.event_time");
                                                if (TextUtils.isEmpty(strE3)) {
                                                }
                                            }
                                        } else {
                                            numB3 = null;
                                            if (numB3 != null) {
                                            }
                                            numB4 = esjqVar.b("gcm.n.notification_count");
                                            if (numB4 != null) {
                                            }
                                        }
                                    } else {
                                        numB2 = null;
                                        if (numB2 != null) {
                                        }
                                        numB3 = esjqVar.b("gcm.n.visibility");
                                        if (numB3 != null) {
                                        }
                                    }
                                }
                                int i6 = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
                                if (i6 == 0 || !esik.c(resources, i6)) {
                                    try {
                                        identifier = packageManager.getApplicationInfo(packageName, 0).icon;
                                    } catch (PackageManager.NameNotFoundException e3) {
                                        Log.w("FirebaseMessaging", "Couldn't get own application info: ".concat(e3.toString()));
                                    }
                                    if (identifier != 0 || !esik.c(resources, identifier)) {
                                        identifier = R.drawable.sym_def_app_icon;
                                    }
                                    kvqVar.r(identifier);
                                    strE = esjqVar.e("gcm.n.sound2");
                                    if (TextUtils.isEmpty(strE)) {
                                    }
                                    if (TextUtils.isEmpty(strE)) {
                                    }
                                    if (defaultUri != null) {
                                    }
                                    strE2 = esjqVar.e("gcm.n.click_action");
                                    if (TextUtils.isEmpty(strE2)) {
                                    }
                                    if (launchIntentForPackage == null) {
                                    }
                                    kvqVar.g = activity;
                                    if (!esik.d(esjqVar)) {
                                    }
                                    if (broadcast != null) {
                                    }
                                    numB = esik.b(this, esjqVar.e("gcm.n.color"), bundle2);
                                    if (numB != null) {
                                    }
                                    kvqVar.g(!esjqVar.h("gcm.n.sticky"));
                                    kvqVar.x = esjqVar.h("gcm.n.local_only");
                                    charSequenceE = esjqVar.e("gcm.n.ticker");
                                    if (charSequenceE != null) {
                                    }
                                    numB2 = esjqVar.b("gcm.n.notification_priority");
                                    if (numB2 != null) {
                                    }
                                } else {
                                    identifier = i6;
                                    if (identifier != 0) {
                                        identifier = R.drawable.sym_def_app_icon;
                                        kvqVar.r(identifier);
                                        strE = esjqVar.e("gcm.n.sound2");
                                        if (TextUtils.isEmpty(strE)) {
                                        }
                                        if (TextUtils.isEmpty(strE)) {
                                        }
                                        if (defaultUri != null) {
                                        }
                                        strE2 = esjqVar.e("gcm.n.click_action");
                                        if (TextUtils.isEmpty(strE2)) {
                                        }
                                        if (launchIntentForPackage == null) {
                                        }
                                        kvqVar.g = activity;
                                        if (!esik.d(esjqVar)) {
                                        }
                                        if (broadcast != null) {
                                        }
                                        numB = esik.b(this, esjqVar.e("gcm.n.color"), bundle2);
                                        if (numB != null) {
                                        }
                                        kvqVar.g(!esjqVar.h("gcm.n.sticky"));
                                        kvqVar.x = esjqVar.h("gcm.n.local_only");
                                        charSequenceE = esjqVar.e("gcm.n.ticker");
                                        if (charSequenceE != null) {
                                        }
                                        numB2 = esjqVar.b("gcm.n.notification_priority");
                                        if (numB2 != null) {
                                        }
                                    }
                                }
                            }
                            executorService.shutdown();
                        } catch (Throwable th2) {
                            th = th2;
                            executorService = executorServiceNewSingleThreadExecutor;
                        }
                    } else {
                        str = "google.product_id";
                        a(new esju(extras));
                    }
                } else {
                    try {
                        erzj.b();
                        contextA = erzj.b().a();
                        sharedPreferences = contextA.getSharedPreferences("com.google.firebase.messaging", 0);
                    } catch (IllegalStateException unused4) {
                        i = 1;
                        Log.i("FirebaseMessaging", "FirebaseApp has not being initialized. Device might be in direct boot mode. Skip exporting delivery metrics to Big Query");
                    }
                    if (sharedPreferences.contains("export_to_big_query")) {
                        z = sharedPreferences.getBoolean("export_to_big_query", false);
                    } else {
                        try {
                            PackageManager packageManager2 = contextA.getPackageManager();
                            if (packageManager2 != null && (applicationInfo2 = packageManager2.getApplicationInfo(contextA.getPackageName(), 128)) != null && applicationInfo2.metaData != null && applicationInfo2.metaData.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
                                z = applicationInfo2.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
                            }
                        } catch (PackageManager.NameNotFoundException unused5) {
                        }
                        i = 1;
                        extras = intent.getExtras();
                        if (extras == null) {
                        }
                        extras.remove("androidx.content.wakelockid");
                        if (esjq.i(extras)) {
                        }
                    }
                    if (z) {
                        eskv eskvVar = eskv.MESSAGE_DELIVERED;
                        dbgu dbguVar = FirebaseMessaging.a;
                        if (dbguVar == null) {
                            Log.e("FirebaseMessaging", "TransportFactory is null. Skip exporting message delivery metrics to Big Query");
                            i = 1;
                            extras = intent.getExtras();
                            if (extras == null) {
                            }
                            extras.remove("androidx.content.wakelockid");
                            if (esjq.i(extras)) {
                            }
                        } else {
                            Bundle extras2 = intent.getExtras();
                            if (extras2 == null) {
                                extras2 = Bundle.EMPTY;
                            }
                            Object obj = extras2.get("google.ttl");
                            if (obj instanceof Integer) {
                                iIntValue = ((Integer) obj).intValue();
                            } else {
                                if (obj instanceof String) {
                                    try {
                                        iIntValue = Integer.parseInt((String) obj);
                                    } catch (NumberFormatException unused6) {
                                        Log.w("FirebaseMessaging", "Invalid TTL: ".concat(String.valueOf(String.valueOf(obj))));
                                    }
                                }
                                i2 = 0;
                                string2 = extras2.getString("google.to");
                                if (TextUtils.isEmpty(string2)) {
                                    try {
                                        erzj erzjVarB = erzj.b();
                                        Object obj2 = eshb.a;
                                        dclh.b(true, "Null is not a valid value of FirebaseApp.");
                                        string2 = (String) degc.f(((eshb) erzjVarB.f(eshc.class)).a());
                                    } catch (InterruptedException | ExecutionException e4) {
                                        throw new RuntimeException(e4);
                                    }
                                }
                                String str4 = string2;
                                String packageName2 = erzj.b().a().getPackageName();
                                eskx eskxVar = eskx.ANDROID;
                                eskw eskwVar = (extras2 == null && esjq.i(extras2)) ? eskw.DISPLAY_NOTIFICATION : eskw.DATA_MESSAGE;
                                string3 = extras2.getString("google.message_id");
                                if (string3 == null) {
                                    string3 = extras2.getString("message_id");
                                }
                                String str5 = string3 != null ? "" : string3;
                                String strC = esjo.c(extras2);
                                String str6 = strC != null ? "" : strC;
                                String string4 = extras2.getString("collapse_key");
                                String str7 = string4 != null ? "" : string4;
                                String strB = esjo.b(extras2);
                                String str8 = strB != null ? "" : strB;
                                String strA = esjo.a(extras2);
                                String str9 = strA != null ? "" : strA;
                                if (extras2.containsKey("google.c.sender.id")) {
                                    erzj erzjVarB2 = erzj.b();
                                    String str10 = erzjVarB2.e().c;
                                    if (str10 != null) {
                                        try {
                                            j = Long.parseLong(str10);
                                        } catch (NumberFormatException e5) {
                                            Log.w("FirebaseMessaging", "error parsing sender ID", e5);
                                        }
                                        i = 1;
                                        dbguVar.a("FCM_CLIENT_EVENT_LOGGING", new dbgp(), new dbgs() { // from class: esjn
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.dbgs
                                            public final Object a(Object obj3) {
                                                esfb esfbVar;
                                                eses esesVar;
                                                eskz eskzVar = (eskz) obj3;
                                                esfe esfeVar = sbl.a;
                                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                try {
                                                    esfbVar = new esfb(byteArrayOutputStream, esfeVar.a, esfeVar.b, esfeVar.c);
                                                    esesVar = (eses) esfbVar.c.get(eskzVar.getClass());
                                                } catch (IOException unused7) {
                                                }
                                                if (esesVar == null) {
                                                    throw new esep("No encoder for ".concat(String.valueOf(String.valueOf(eskzVar.getClass()))));
                                                }
                                                esesVar.a(eskzVar, esfbVar);
                                                return byteArrayOutputStream.toByteArray();
                                            }
                                        }).a(new dbgn(new eskz(new esky(j > 0 ? j : 0L, str5, str4, eskwVar, eskxVar, packageName2, str7, i2, str6, eskvVar, str8, str9)), new dbgo(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)))));
                                        extras = intent.getExtras();
                                        if (extras == null) {
                                        }
                                        extras.remove("androidx.content.wakelockid");
                                        if (esjq.i(extras)) {
                                        }
                                    } else {
                                        String str11 = erzjVarB2.e().b;
                                        if (str11.startsWith("1:")) {
                                            String[] strArrSplit = str11.split(":");
                                            if (strArrSplit.length < 2) {
                                                j = 0;
                                                i = 1;
                                                dbguVar.a("FCM_CLIENT_EVENT_LOGGING", new dbgp(), new dbgs() { // from class: esjn
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.dbgs
                                                    public final Object a(Object obj3) {
                                                        esfb esfbVar;
                                                        eses esesVar;
                                                        eskz eskzVar = (eskz) obj3;
                                                        esfe esfeVar = sbl.a;
                                                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                        try {
                                                            esfbVar = new esfb(byteArrayOutputStream, esfeVar.a, esfeVar.b, esfeVar.c);
                                                            esesVar = (eses) esfbVar.c.get(eskzVar.getClass());
                                                        } catch (IOException unused7) {
                                                        }
                                                        if (esesVar == null) {
                                                            throw new esep("No encoder for ".concat(String.valueOf(String.valueOf(eskzVar.getClass()))));
                                                        }
                                                        esesVar.a(eskzVar, esfbVar);
                                                        return byteArrayOutputStream.toByteArray();
                                                    }
                                                }).a(new dbgn(new eskz(new esky(j > 0 ? j : 0L, str5, str4, eskwVar, eskxVar, packageName2, str7, i2, str6, eskvVar, str8, str9)), new dbgo(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)))));
                                                extras = intent.getExtras();
                                                if (extras == null) {
                                                }
                                                extras.remove("androidx.content.wakelockid");
                                                if (esjq.i(extras)) {
                                                }
                                            } else {
                                                String str12 = strArrSplit[1];
                                                if (!str12.isEmpty()) {
                                                    try {
                                                        j = Long.parseLong(str12);
                                                    } catch (NumberFormatException e6) {
                                                        Log.w("FirebaseMessaging", "error parsing app ID", e6);
                                                    }
                                                    i = 1;
                                                    dbguVar.a("FCM_CLIENT_EVENT_LOGGING", new dbgp(), new dbgs() { // from class: esjn
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.dbgs
                                                        public final Object a(Object obj3) {
                                                            esfb esfbVar;
                                                            eses esesVar;
                                                            eskz eskzVar = (eskz) obj3;
                                                            esfe esfeVar = sbl.a;
                                                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                            try {
                                                                esfbVar = new esfb(byteArrayOutputStream, esfeVar.a, esfeVar.b, esfeVar.c);
                                                                esesVar = (eses) esfbVar.c.get(eskzVar.getClass());
                                                            } catch (IOException unused7) {
                                                            }
                                                            if (esesVar == null) {
                                                                throw new esep("No encoder for ".concat(String.valueOf(String.valueOf(eskzVar.getClass()))));
                                                            }
                                                            esesVar.a(eskzVar, esfbVar);
                                                            return byteArrayOutputStream.toByteArray();
                                                        }
                                                    }).a(new dbgn(new eskz(new esky(j > 0 ? j : 0L, str5, str4, eskwVar, eskxVar, packageName2, str7, i2, str6, eskvVar, str8, str9)), new dbgo(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)))));
                                                    extras = intent.getExtras();
                                                    if (extras == null) {
                                                    }
                                                    extras.remove("androidx.content.wakelockid");
                                                    if (esjq.i(extras)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            try {
                                                j = Long.parseLong(str11);
                                            } catch (NumberFormatException e7) {
                                                Log.w("FirebaseMessaging", "error parsing app ID", e7);
                                            }
                                            i = 1;
                                            dbguVar.a("FCM_CLIENT_EVENT_LOGGING", new dbgp(), new dbgs() { // from class: esjn
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.dbgs
                                                public final Object a(Object obj3) {
                                                    esfb esfbVar;
                                                    eses esesVar;
                                                    eskz eskzVar = (eskz) obj3;
                                                    esfe esfeVar = sbl.a;
                                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                    try {
                                                        esfbVar = new esfb(byteArrayOutputStream, esfeVar.a, esfeVar.b, esfeVar.c);
                                                        esesVar = (eses) esfbVar.c.get(eskzVar.getClass());
                                                    } catch (IOException unused7) {
                                                    }
                                                    if (esesVar == null) {
                                                        throw new esep("No encoder for ".concat(String.valueOf(String.valueOf(eskzVar.getClass()))));
                                                    }
                                                    esesVar.a(eskzVar, esfbVar);
                                                    return byteArrayOutputStream.toByteArray();
                                                }
                                            }).a(new dbgn(new eskz(new esky(j > 0 ? j : 0L, str5, str4, eskwVar, eskxVar, packageName2, str7, i2, str6, eskvVar, str8, str9)), new dbgo(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)))));
                                            extras = intent.getExtras();
                                            if (extras == null) {
                                            }
                                            extras.remove("androidx.content.wakelockid");
                                            if (esjq.i(extras)) {
                                            }
                                        }
                                    }
                                } else {
                                    try {
                                        j = Long.parseLong(extras2.getString("google.c.sender.id"));
                                    } catch (NumberFormatException e8) {
                                        Log.w("FirebaseMessaging", "error parsing project number", e8);
                                    }
                                    try {
                                        i = 1;
                                        try {
                                            dbguVar.a("FCM_CLIENT_EVENT_LOGGING", new dbgp(), new dbgs() { // from class: esjn
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.dbgs
                                                public final Object a(Object obj3) {
                                                    esfb esfbVar;
                                                    eses esesVar;
                                                    eskz eskzVar = (eskz) obj3;
                                                    esfe esfeVar = sbl.a;
                                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                    try {
                                                        esfbVar = new esfb(byteArrayOutputStream, esfeVar.a, esfeVar.b, esfeVar.c);
                                                        esesVar = (eses) esfbVar.c.get(eskzVar.getClass());
                                                    } catch (IOException unused7) {
                                                    }
                                                    if (esesVar == null) {
                                                        throw new esep("No encoder for ".concat(String.valueOf(String.valueOf(eskzVar.getClass()))));
                                                    }
                                                    esesVar.a(eskzVar, esfbVar);
                                                    return byteArrayOutputStream.toByteArray();
                                                }
                                            }).a(new dbgn(new eskz(new esky(j > 0 ? j : 0L, str5, str4, eskwVar, eskxVar, packageName2, str7, i2, str6, eskvVar, str8, str9)), new dbgo(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)))));
                                        } catch (RuntimeException e9) {
                                            e = e9;
                                            Log.w("FirebaseMessaging", "Failed to send big query analytics payload.", e);
                                            extras = intent.getExtras();
                                            if (extras == null) {
                                            }
                                            extras.remove("androidx.content.wakelockid");
                                            if (esjq.i(extras)) {
                                            }
                                            if (this.b == null) {
                                            }
                                            dcdbVar = this.b;
                                            CloudMessage cloudMessage = new CloudMessage(intent);
                                            if (dcdbVar.e.a() >= 233700000) {
                                            }
                                        }
                                    } catch (RuntimeException e10) {
                                        e = e10;
                                        i = 1;
                                    }
                                    extras = intent.getExtras();
                                    if (extras == null) {
                                    }
                                    extras.remove("androidx.content.wakelockid");
                                    if (esjq.i(extras)) {
                                    }
                                }
                            }
                            i2 = iIntValue;
                            string2 = extras2.getString("google.to");
                            if (TextUtils.isEmpty(string2)) {
                            }
                            String str42 = string2;
                            String packageName22 = erzj.b().a().getPackageName();
                            eskx eskxVar2 = eskx.ANDROID;
                            if (extras2 == null) {
                                eskw eskwVar2 = (extras2 == null && esjq.i(extras2)) ? eskw.DISPLAY_NOTIFICATION : eskw.DATA_MESSAGE;
                                string3 = extras2.getString("google.message_id");
                                if (string3 == null) {
                                }
                                if (string3 != null) {
                                }
                                String strC2 = esjo.c(extras2);
                                if (strC2 != null) {
                                }
                                String string42 = extras2.getString("collapse_key");
                                if (string42 != null) {
                                }
                                String strB2 = esjo.b(extras2);
                                if (strB2 != null) {
                                }
                                String strA2 = esjo.a(extras2);
                                if (strA2 != null) {
                                }
                                if (extras2.containsKey("google.c.sender.id")) {
                                }
                            }
                        }
                    }
                }
            }
        } else {
            Queue queue = a;
            if (queue.contains(stringExtra2)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Received duplicate message: ".concat(String.valueOf(stringExtra2)));
                }
                str = "google.product_id";
            } else {
                if (queue.size() >= 10) {
                    queue.remove();
                }
                queue.add(stringExtra2);
                stringExtra = intent.getStringExtra("message_type");
                if (stringExtra == null) {
                }
                switch (stringExtra.hashCode()) {
                    case -2062414158:
                        break;
                    case 102161:
                        break;
                    case 814694033:
                        break;
                    case 814800675:
                        break;
                }
                if (c == 0) {
                }
            }
        }
        if (this.b == null) {
            this.b = new dcdb(getApplicationContext());
        }
        dcdbVar = this.b;
        CloudMessage cloudMessage2 = new CloudMessage(intent);
        if (dcdbVar.e.a() >= 233700000) {
            degc.b(new IOException("SERVICE_NOT_AVAILABLE"));
            return;
        }
        Bundle bundle5 = new Bundle();
        bundle5.putString("google.message_id", cloudMessage2.b());
        Integer numA = cloudMessage2.a();
        if (numA != null) {
            bundle5.putInt(str, numA.intValue());
        }
        dccs.b(dcdbVar.d).c(3, bundle5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.esir
    protected final Intent g() {
        return (Intent) esjz.a().c.poll();
    }

    public void a(esju esjuVar) {
    }

    public void b(String str) {
    }
}
