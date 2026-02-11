package defpackage;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import j$.util.Map;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bxmd extends ContentProvider {
    private static final cqce a = cqce.g("Bugle", "SharedStorageProvider");

    /* compiled from: PG */
    public interface a {
        bxmb bJ();

        eibu ex();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x029a A[Catch: all -> 0x0b75, TryCatch #7 {all -> 0x0b75, blocks: (B:7:0x0033, B:9:0x003f, B:432:0x0ae8, B:449:0x0b39, B:451:0x0b3f, B:453:0x0b47, B:458:0x0b51, B:460:0x0b55, B:461:0x0b5c, B:435:0x0b00, B:440:0x0b11, B:445:0x0b1b, B:447:0x0b1f, B:448:0x0b26, B:438:0x0b09, B:10:0x004c, B:12:0x005e, B:13:0x0064, B:15:0x006b, B:16:0x0071, B:28:0x00b9, B:50:0x00fd, B:51:0x0116, B:53:0x011e, B:54:0x0134, B:56:0x013c, B:57:0x0165, B:59:0x016d, B:62:0x0177, B:82:0x01b0, B:83:0x01c9, B:96:0x01f1, B:97:0x01f7, B:98:0x0217, B:99:0x022d, B:112:0x0255, B:113:0x025b, B:115:0x026b, B:117:0x028d, B:116:0x0282, B:118:0x029a, B:119:0x02b0, B:138:0x02eb, B:139:0x02f1, B:140:0x02f9, B:142:0x0301, B:146:0x034a, B:143:0x0320, B:145:0x033f, B:147:0x0357, B:149:0x0367, B:150:0x036f, B:227:0x05ce, B:152:0x037d, B:153:0x038a, B:155:0x0392, B:156:0x039a, B:158:0x03a8, B:159:0x03b5, B:161:0x03bd, B:162:0x03e8, B:163:0x03f0, B:164:0x0423, B:165:0x0430, B:167:0x0438, B:170:0x0453, B:172:0x045b, B:175:0x0465, B:204:0x04b7, B:206:0x04c4, B:208:0x04e4, B:210:0x04f1, B:212:0x0511, B:214:0x051e, B:216:0x053e, B:218:0x054b, B:220:0x056a, B:221:0x0576, B:222:0x058d, B:224:0x05a4, B:226:0x05c3, B:169:0x0446, B:228:0x05db, B:229:0x05f1, B:242:0x0619, B:243:0x061f, B:245:0x062f, B:247:0x0651, B:246:0x0646, B:248:0x065e, B:249:0x0674, B:251:0x067c, B:252:0x0682, B:272:0x06bb, B:273:0x06d4, B:286:0x06fc, B:287:0x0702, B:288:0x0722, B:289:0x073e, B:302:0x0766, B:303:0x076c, B:305:0x077c, B:307:0x0797, B:306:0x078c, B:308:0x07a4, B:309:0x07c0, B:329:0x07ff, B:382:0x09af, B:330:0x080c, B:332:0x081c, B:333:0x082f, B:334:0x0854, B:336:0x085c, B:337:0x0862, B:338:0x087d, B:340:0x088d, B:341:0x089e, B:343:0x08a6, B:346:0x08b0, B:348:0x08b8, B:349:0x08c9, B:351:0x08d1, B:352:0x08e2, B:354:0x08ea, B:355:0x090a, B:375:0x0943, B:376:0x094f, B:377:0x095f, B:378:0x096f, B:379:0x097f, B:380:0x098f, B:381:0x099f, B:383:0x09bc, B:410:0x0a0c, B:411:0x0a12, B:413:0x0a22, B:415:0x0a3d, B:414:0x0a32, B:416:0x0a4a, B:418:0x0a52, B:419:0x0a62, B:421:0x0a6a, B:422:0x0a79, B:423:0x0a7e, B:425:0x0a86, B:426:0x0aa1, B:427:0x0aa6, B:429:0x0aae, B:430:0x0ac9, B:431:0x0ace, B:19:0x0089, B:20:0x008b, B:27:0x00a0, B:466:0x0b74, B:21:0x008c, B:23:0x0090, B:24:0x0093, B:25:0x009d), top: B:487:0x0033, inners: #1, #2, #3, #4, #5, #9, #10, #11, #14, #16, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x05db A[Catch: all -> 0x0b75, TryCatch #7 {all -> 0x0b75, blocks: (B:7:0x0033, B:9:0x003f, B:432:0x0ae8, B:449:0x0b39, B:451:0x0b3f, B:453:0x0b47, B:458:0x0b51, B:460:0x0b55, B:461:0x0b5c, B:435:0x0b00, B:440:0x0b11, B:445:0x0b1b, B:447:0x0b1f, B:448:0x0b26, B:438:0x0b09, B:10:0x004c, B:12:0x005e, B:13:0x0064, B:15:0x006b, B:16:0x0071, B:28:0x00b9, B:50:0x00fd, B:51:0x0116, B:53:0x011e, B:54:0x0134, B:56:0x013c, B:57:0x0165, B:59:0x016d, B:62:0x0177, B:82:0x01b0, B:83:0x01c9, B:96:0x01f1, B:97:0x01f7, B:98:0x0217, B:99:0x022d, B:112:0x0255, B:113:0x025b, B:115:0x026b, B:117:0x028d, B:116:0x0282, B:118:0x029a, B:119:0x02b0, B:138:0x02eb, B:139:0x02f1, B:140:0x02f9, B:142:0x0301, B:146:0x034a, B:143:0x0320, B:145:0x033f, B:147:0x0357, B:149:0x0367, B:150:0x036f, B:227:0x05ce, B:152:0x037d, B:153:0x038a, B:155:0x0392, B:156:0x039a, B:158:0x03a8, B:159:0x03b5, B:161:0x03bd, B:162:0x03e8, B:163:0x03f0, B:164:0x0423, B:165:0x0430, B:167:0x0438, B:170:0x0453, B:172:0x045b, B:175:0x0465, B:204:0x04b7, B:206:0x04c4, B:208:0x04e4, B:210:0x04f1, B:212:0x0511, B:214:0x051e, B:216:0x053e, B:218:0x054b, B:220:0x056a, B:221:0x0576, B:222:0x058d, B:224:0x05a4, B:226:0x05c3, B:169:0x0446, B:228:0x05db, B:229:0x05f1, B:242:0x0619, B:243:0x061f, B:245:0x062f, B:247:0x0651, B:246:0x0646, B:248:0x065e, B:249:0x0674, B:251:0x067c, B:252:0x0682, B:272:0x06bb, B:273:0x06d4, B:286:0x06fc, B:287:0x0702, B:288:0x0722, B:289:0x073e, B:302:0x0766, B:303:0x076c, B:305:0x077c, B:307:0x0797, B:306:0x078c, B:308:0x07a4, B:309:0x07c0, B:329:0x07ff, B:382:0x09af, B:330:0x080c, B:332:0x081c, B:333:0x082f, B:334:0x0854, B:336:0x085c, B:337:0x0862, B:338:0x087d, B:340:0x088d, B:341:0x089e, B:343:0x08a6, B:346:0x08b0, B:348:0x08b8, B:349:0x08c9, B:351:0x08d1, B:352:0x08e2, B:354:0x08ea, B:355:0x090a, B:375:0x0943, B:376:0x094f, B:377:0x095f, B:378:0x096f, B:379:0x097f, B:380:0x098f, B:381:0x099f, B:383:0x09bc, B:410:0x0a0c, B:411:0x0a12, B:413:0x0a22, B:415:0x0a3d, B:414:0x0a32, B:416:0x0a4a, B:418:0x0a52, B:419:0x0a62, B:421:0x0a6a, B:422:0x0a79, B:423:0x0a7e, B:425:0x0a86, B:426:0x0aa1, B:427:0x0aa6, B:429:0x0aae, B:430:0x0ac9, B:431:0x0ace, B:19:0x0089, B:20:0x008b, B:27:0x00a0, B:466:0x0b74, B:21:0x008c, B:23:0x0090, B:24:0x0093, B:25:0x009d), top: B:487:0x0033, inners: #1, #2, #3, #4, #5, #9, #10, #11, #14, #16, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x065e A[Catch: all -> 0x0b75, TryCatch #7 {all -> 0x0b75, blocks: (B:7:0x0033, B:9:0x003f, B:432:0x0ae8, B:449:0x0b39, B:451:0x0b3f, B:453:0x0b47, B:458:0x0b51, B:460:0x0b55, B:461:0x0b5c, B:435:0x0b00, B:440:0x0b11, B:445:0x0b1b, B:447:0x0b1f, B:448:0x0b26, B:438:0x0b09, B:10:0x004c, B:12:0x005e, B:13:0x0064, B:15:0x006b, B:16:0x0071, B:28:0x00b9, B:50:0x00fd, B:51:0x0116, B:53:0x011e, B:54:0x0134, B:56:0x013c, B:57:0x0165, B:59:0x016d, B:62:0x0177, B:82:0x01b0, B:83:0x01c9, B:96:0x01f1, B:97:0x01f7, B:98:0x0217, B:99:0x022d, B:112:0x0255, B:113:0x025b, B:115:0x026b, B:117:0x028d, B:116:0x0282, B:118:0x029a, B:119:0x02b0, B:138:0x02eb, B:139:0x02f1, B:140:0x02f9, B:142:0x0301, B:146:0x034a, B:143:0x0320, B:145:0x033f, B:147:0x0357, B:149:0x0367, B:150:0x036f, B:227:0x05ce, B:152:0x037d, B:153:0x038a, B:155:0x0392, B:156:0x039a, B:158:0x03a8, B:159:0x03b5, B:161:0x03bd, B:162:0x03e8, B:163:0x03f0, B:164:0x0423, B:165:0x0430, B:167:0x0438, B:170:0x0453, B:172:0x045b, B:175:0x0465, B:204:0x04b7, B:206:0x04c4, B:208:0x04e4, B:210:0x04f1, B:212:0x0511, B:214:0x051e, B:216:0x053e, B:218:0x054b, B:220:0x056a, B:221:0x0576, B:222:0x058d, B:224:0x05a4, B:226:0x05c3, B:169:0x0446, B:228:0x05db, B:229:0x05f1, B:242:0x0619, B:243:0x061f, B:245:0x062f, B:247:0x0651, B:246:0x0646, B:248:0x065e, B:249:0x0674, B:251:0x067c, B:252:0x0682, B:272:0x06bb, B:273:0x06d4, B:286:0x06fc, B:287:0x0702, B:288:0x0722, B:289:0x073e, B:302:0x0766, B:303:0x076c, B:305:0x077c, B:307:0x0797, B:306:0x078c, B:308:0x07a4, B:309:0x07c0, B:329:0x07ff, B:382:0x09af, B:330:0x080c, B:332:0x081c, B:333:0x082f, B:334:0x0854, B:336:0x085c, B:337:0x0862, B:338:0x087d, B:340:0x088d, B:341:0x089e, B:343:0x08a6, B:346:0x08b0, B:348:0x08b8, B:349:0x08c9, B:351:0x08d1, B:352:0x08e2, B:354:0x08ea, B:355:0x090a, B:375:0x0943, B:376:0x094f, B:377:0x095f, B:378:0x096f, B:379:0x097f, B:380:0x098f, B:381:0x099f, B:383:0x09bc, B:410:0x0a0c, B:411:0x0a12, B:413:0x0a22, B:415:0x0a3d, B:414:0x0a32, B:416:0x0a4a, B:418:0x0a52, B:419:0x0a62, B:421:0x0a6a, B:422:0x0a79, B:423:0x0a7e, B:425:0x0a86, B:426:0x0aa1, B:427:0x0aa6, B:429:0x0aae, B:430:0x0ac9, B:431:0x0ace, B:19:0x0089, B:20:0x008b, B:27:0x00a0, B:466:0x0b74, B:21:0x008c, B:23:0x0090, B:24:0x0093, B:25:0x009d), top: B:487:0x0033, inners: #1, #2, #3, #4, #5, #9, #10, #11, #14, #16, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x06f7  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0722 A[Catch: all -> 0x0b75, TryCatch #7 {all -> 0x0b75, blocks: (B:7:0x0033, B:9:0x003f, B:432:0x0ae8, B:449:0x0b39, B:451:0x0b3f, B:453:0x0b47, B:458:0x0b51, B:460:0x0b55, B:461:0x0b5c, B:435:0x0b00, B:440:0x0b11, B:445:0x0b1b, B:447:0x0b1f, B:448:0x0b26, B:438:0x0b09, B:10:0x004c, B:12:0x005e, B:13:0x0064, B:15:0x006b, B:16:0x0071, B:28:0x00b9, B:50:0x00fd, B:51:0x0116, B:53:0x011e, B:54:0x0134, B:56:0x013c, B:57:0x0165, B:59:0x016d, B:62:0x0177, B:82:0x01b0, B:83:0x01c9, B:96:0x01f1, B:97:0x01f7, B:98:0x0217, B:99:0x022d, B:112:0x0255, B:113:0x025b, B:115:0x026b, B:117:0x028d, B:116:0x0282, B:118:0x029a, B:119:0x02b0, B:138:0x02eb, B:139:0x02f1, B:140:0x02f9, B:142:0x0301, B:146:0x034a, B:143:0x0320, B:145:0x033f, B:147:0x0357, B:149:0x0367, B:150:0x036f, B:227:0x05ce, B:152:0x037d, B:153:0x038a, B:155:0x0392, B:156:0x039a, B:158:0x03a8, B:159:0x03b5, B:161:0x03bd, B:162:0x03e8, B:163:0x03f0, B:164:0x0423, B:165:0x0430, B:167:0x0438, B:170:0x0453, B:172:0x045b, B:175:0x0465, B:204:0x04b7, B:206:0x04c4, B:208:0x04e4, B:210:0x04f1, B:212:0x0511, B:214:0x051e, B:216:0x053e, B:218:0x054b, B:220:0x056a, B:221:0x0576, B:222:0x058d, B:224:0x05a4, B:226:0x05c3, B:169:0x0446, B:228:0x05db, B:229:0x05f1, B:242:0x0619, B:243:0x061f, B:245:0x062f, B:247:0x0651, B:246:0x0646, B:248:0x065e, B:249:0x0674, B:251:0x067c, B:252:0x0682, B:272:0x06bb, B:273:0x06d4, B:286:0x06fc, B:287:0x0702, B:288:0x0722, B:289:0x073e, B:302:0x0766, B:303:0x076c, B:305:0x077c, B:307:0x0797, B:306:0x078c, B:308:0x07a4, B:309:0x07c0, B:329:0x07ff, B:382:0x09af, B:330:0x080c, B:332:0x081c, B:333:0x082f, B:334:0x0854, B:336:0x085c, B:337:0x0862, B:338:0x087d, B:340:0x088d, B:341:0x089e, B:343:0x08a6, B:346:0x08b0, B:348:0x08b8, B:349:0x08c9, B:351:0x08d1, B:352:0x08e2, B:354:0x08ea, B:355:0x090a, B:375:0x0943, B:376:0x094f, B:377:0x095f, B:378:0x096f, B:379:0x097f, B:380:0x098f, B:381:0x099f, B:383:0x09bc, B:410:0x0a0c, B:411:0x0a12, B:413:0x0a22, B:415:0x0a3d, B:414:0x0a32, B:416:0x0a4a, B:418:0x0a52, B:419:0x0a62, B:421:0x0a6a, B:422:0x0a79, B:423:0x0a7e, B:425:0x0a86, B:426:0x0aa1, B:427:0x0aa6, B:429:0x0aae, B:430:0x0ac9, B:431:0x0ace, B:19:0x0089, B:20:0x008b, B:27:0x00a0, B:466:0x0b74, B:21:0x008c, B:23:0x0090, B:24:0x0093, B:25:0x009d), top: B:487:0x0033, inners: #1, #2, #3, #4, #5, #9, #10, #11, #14, #16, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x07a4 A[Catch: all -> 0x0b75, TryCatch #7 {all -> 0x0b75, blocks: (B:7:0x0033, B:9:0x003f, B:432:0x0ae8, B:449:0x0b39, B:451:0x0b3f, B:453:0x0b47, B:458:0x0b51, B:460:0x0b55, B:461:0x0b5c, B:435:0x0b00, B:440:0x0b11, B:445:0x0b1b, B:447:0x0b1f, B:448:0x0b26, B:438:0x0b09, B:10:0x004c, B:12:0x005e, B:13:0x0064, B:15:0x006b, B:16:0x0071, B:28:0x00b9, B:50:0x00fd, B:51:0x0116, B:53:0x011e, B:54:0x0134, B:56:0x013c, B:57:0x0165, B:59:0x016d, B:62:0x0177, B:82:0x01b0, B:83:0x01c9, B:96:0x01f1, B:97:0x01f7, B:98:0x0217, B:99:0x022d, B:112:0x0255, B:113:0x025b, B:115:0x026b, B:117:0x028d, B:116:0x0282, B:118:0x029a, B:119:0x02b0, B:138:0x02eb, B:139:0x02f1, B:140:0x02f9, B:142:0x0301, B:146:0x034a, B:143:0x0320, B:145:0x033f, B:147:0x0357, B:149:0x0367, B:150:0x036f, B:227:0x05ce, B:152:0x037d, B:153:0x038a, B:155:0x0392, B:156:0x039a, B:158:0x03a8, B:159:0x03b5, B:161:0x03bd, B:162:0x03e8, B:163:0x03f0, B:164:0x0423, B:165:0x0430, B:167:0x0438, B:170:0x0453, B:172:0x045b, B:175:0x0465, B:204:0x04b7, B:206:0x04c4, B:208:0x04e4, B:210:0x04f1, B:212:0x0511, B:214:0x051e, B:216:0x053e, B:218:0x054b, B:220:0x056a, B:221:0x0576, B:222:0x058d, B:224:0x05a4, B:226:0x05c3, B:169:0x0446, B:228:0x05db, B:229:0x05f1, B:242:0x0619, B:243:0x061f, B:245:0x062f, B:247:0x0651, B:246:0x0646, B:248:0x065e, B:249:0x0674, B:251:0x067c, B:252:0x0682, B:272:0x06bb, B:273:0x06d4, B:286:0x06fc, B:287:0x0702, B:288:0x0722, B:289:0x073e, B:302:0x0766, B:303:0x076c, B:305:0x077c, B:307:0x0797, B:306:0x078c, B:308:0x07a4, B:309:0x07c0, B:329:0x07ff, B:382:0x09af, B:330:0x080c, B:332:0x081c, B:333:0x082f, B:334:0x0854, B:336:0x085c, B:337:0x0862, B:338:0x087d, B:340:0x088d, B:341:0x089e, B:343:0x08a6, B:346:0x08b0, B:348:0x08b8, B:349:0x08c9, B:351:0x08d1, B:352:0x08e2, B:354:0x08ea, B:355:0x090a, B:375:0x0943, B:376:0x094f, B:377:0x095f, B:378:0x096f, B:379:0x097f, B:380:0x098f, B:381:0x099f, B:383:0x09bc, B:410:0x0a0c, B:411:0x0a12, B:413:0x0a22, B:415:0x0a3d, B:414:0x0a32, B:416:0x0a4a, B:418:0x0a52, B:419:0x0a62, B:421:0x0a6a, B:422:0x0a79, B:423:0x0a7e, B:425:0x0a86, B:426:0x0aa1, B:427:0x0aa6, B:429:0x0aae, B:430:0x0ac9, B:431:0x0ace, B:19:0x0089, B:20:0x008b, B:27:0x00a0, B:466:0x0b74, B:21:0x008c, B:23:0x0090, B:24:0x0093, B:25:0x009d), top: B:487:0x0033, inners: #1, #2, #3, #4, #5, #9, #10, #11, #14, #16, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:324:0x07f6  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x093a  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x09fc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0217 A[Catch: all -> 0x0b75, TryCatch #7 {all -> 0x0b75, blocks: (B:7:0x0033, B:9:0x003f, B:432:0x0ae8, B:449:0x0b39, B:451:0x0b3f, B:453:0x0b47, B:458:0x0b51, B:460:0x0b55, B:461:0x0b5c, B:435:0x0b00, B:440:0x0b11, B:445:0x0b1b, B:447:0x0b1f, B:448:0x0b26, B:438:0x0b09, B:10:0x004c, B:12:0x005e, B:13:0x0064, B:15:0x006b, B:16:0x0071, B:28:0x00b9, B:50:0x00fd, B:51:0x0116, B:53:0x011e, B:54:0x0134, B:56:0x013c, B:57:0x0165, B:59:0x016d, B:62:0x0177, B:82:0x01b0, B:83:0x01c9, B:96:0x01f1, B:97:0x01f7, B:98:0x0217, B:99:0x022d, B:112:0x0255, B:113:0x025b, B:115:0x026b, B:117:0x028d, B:116:0x0282, B:118:0x029a, B:119:0x02b0, B:138:0x02eb, B:139:0x02f1, B:140:0x02f9, B:142:0x0301, B:146:0x034a, B:143:0x0320, B:145:0x033f, B:147:0x0357, B:149:0x0367, B:150:0x036f, B:227:0x05ce, B:152:0x037d, B:153:0x038a, B:155:0x0392, B:156:0x039a, B:158:0x03a8, B:159:0x03b5, B:161:0x03bd, B:162:0x03e8, B:163:0x03f0, B:164:0x0423, B:165:0x0430, B:167:0x0438, B:170:0x0453, B:172:0x045b, B:175:0x0465, B:204:0x04b7, B:206:0x04c4, B:208:0x04e4, B:210:0x04f1, B:212:0x0511, B:214:0x051e, B:216:0x053e, B:218:0x054b, B:220:0x056a, B:221:0x0576, B:222:0x058d, B:224:0x05a4, B:226:0x05c3, B:169:0x0446, B:228:0x05db, B:229:0x05f1, B:242:0x0619, B:243:0x061f, B:245:0x062f, B:247:0x0651, B:246:0x0646, B:248:0x065e, B:249:0x0674, B:251:0x067c, B:252:0x0682, B:272:0x06bb, B:273:0x06d4, B:286:0x06fc, B:287:0x0702, B:288:0x0722, B:289:0x073e, B:302:0x0766, B:303:0x076c, B:305:0x077c, B:307:0x0797, B:306:0x078c, B:308:0x07a4, B:309:0x07c0, B:329:0x07ff, B:382:0x09af, B:330:0x080c, B:332:0x081c, B:333:0x082f, B:334:0x0854, B:336:0x085c, B:337:0x0862, B:338:0x087d, B:340:0x088d, B:341:0x089e, B:343:0x08a6, B:346:0x08b0, B:348:0x08b8, B:349:0x08c9, B:351:0x08d1, B:352:0x08e2, B:354:0x08ea, B:355:0x090a, B:375:0x0943, B:376:0x094f, B:377:0x095f, B:378:0x096f, B:379:0x097f, B:380:0x098f, B:381:0x099f, B:383:0x09bc, B:410:0x0a0c, B:411:0x0a12, B:413:0x0a22, B:415:0x0a3d, B:414:0x0a32, B:416:0x0a4a, B:418:0x0a52, B:419:0x0a62, B:421:0x0a6a, B:422:0x0a79, B:423:0x0a7e, B:425:0x0a86, B:426:0x0aa1, B:427:0x0aa6, B:429:0x0aae, B:430:0x0ac9, B:431:0x0ace, B:19:0x0089, B:20:0x008b, B:27:0x00a0, B:466:0x0b74, B:21:0x008c, B:23:0x0090, B:24:0x0093, B:25:0x009d), top: B:487:0x0033, inners: #1, #2, #3, #4, #5, #9, #10, #11, #14, #16, #17 }] */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bundle call(String str, String str2, Bundle bundle) {
        boolean zContains;
        eiju eijuVarA;
        char c;
        char c2;
        char c3;
        char c4;
        eiju eijuVarE;
        char c5;
        char c6;
        char c7;
        char c8;
        char c9;
        char c10;
        eiju eijuVarD;
        char c11;
        eiju eijuVarD2;
        char c12;
        char c13;
        Bundle bundle2;
        Context context = getContext();
        if (context == null) {
            a.n("Context in SharedStorageProvider is null, can not access Shared Storage");
            Bundle bundle3 = new Bundle();
            bundle3.putInt("result_error_key", 7);
            return bundle3;
        }
        a aVar = (a) ehli.a(context, a.class);
        eifp eifpVarA = aVar.ex().a("SharedStorageProvider", "call");
        try {
            bxmb bxmbVarBJ = aVar.bJ();
            final Bundle bundle4 = new Bundle();
            if (bundle == null) {
                bxmb.a.n("extras Bundle is missing");
                eijuVarA = bxma.a(3);
            } else {
                final String string = bundle.getString("preference_key");
                String string2 = bundle.getString("storage_file_name");
                if (TextUtils.isEmpty(string)) {
                    eijuVarA = bxma.a(3);
                } else if (TextUtils.isEmpty(string2)) {
                    eijuVarA = bxma.a(6);
                } else {
                    fcsu fcsuVar = bxmbVarBJ.b;
                    int callingUid = Binder.getCallingUid();
                    crss crssVar = (crss) fcsuVar.b();
                    int callingUid2 = Binder.getCallingUid();
                    if (callingUid2 != Process.myUid()) {
                        synchronized (crssVar.b) {
                            if (!crssVar.c) {
                                crssVar.a();
                            }
                            zContains = crssVar.d.contains(Integer.valueOf(callingUid2));
                        }
                        if (!zContains) {
                            cqbd cqbdVarB = bxmb.a.b();
                            cqbdVarB.I("Security error,calling app is not whitelisted to access Bugle's data");
                            cqbdVarB.y("uid", callingUid);
                            cqbdVarB.r();
                            eijuVarA = bxma.a(2);
                        }
                    }
                    int iHashCode = str.hashCode();
                    if (iHashCode == -1881281404) {
                        if (str.equals("REMOVE")) {
                            c = 2;
                        }
                        if (c != 0) {
                        }
                    } else if (iHashCode != 70454) {
                        c = (iHashCode == 79599 && str.equals("PUT")) ? (char) 1 : (char) 65535;
                        if (c != 0) {
                            if (c != 1) {
                                if (c != 2) {
                                    cqbd cqbdVarB2 = bxmb.a.b();
                                    cqbdVarB2.I("Unsupported operation");
                                    cqbdVarB2.A("method", str);
                                    cqbdVarB2.r();
                                    eijuVarA = bxma.a(6);
                                } else if ("bugle".equals(string2)) {
                                    ((crqv) bxmbVarBJ.c.b()).n(string);
                                    bundle4.putBoolean("result_success_key", true);
                                    eijuVarA = eijx.e(bundle4);
                                } else if ("bugle_mobile_configuration".equals(string2)) {
                                    eiju eijuVarJ = ((cebb) bxmbVarBJ.g.b()).a.j(new ejvr() { // from class: cear
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj) {
                                            digi digiVar = (digi) ((digk) obj).toBuilder();
                                            String str3 = string;
                                            str3.getClass();
                                            digiVar.copyOnWrite();
                                            ((digk) digiVar.instance).a().remove(str3);
                                            return (digk) digiVar.build();
                                        }
                                    });
                                    ejvr ejvrVar = new ejvr() { // from class: ceat
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj) {
                                            return null;
                                        }
                                    };
                                    eoqg eoqgVar = eoqg.a;
                                    eijuVarA = eijuVarJ.h(ejvrVar, eoqgVar).h(new ejvr() { // from class: bxlx
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj) {
                                            Bundle bundle5 = bundle4;
                                            bundle5.putBoolean("result_success_key", true);
                                            return bundle5;
                                        }
                                    }, eoqgVar);
                                } else {
                                    eijuVarA = bxma.a(6);
                                }
                            } else if (str2 == null || !bundle.containsKey("preference_value")) {
                                eijuVarA = bxma.a(5);
                            } else {
                                switch (str2.hashCode()) {
                                    case -1838656495:
                                        if (!str2.equals("STRING")) {
                                            c8 = 65535;
                                            break;
                                        } else {
                                            c8 = 1;
                                            break;
                                        }
                                    case -1618932450:
                                        if (str2.equals("INTEGER")) {
                                            c8 = 2;
                                            break;
                                        }
                                        break;
                                    case 2342524:
                                        if (str2.equals("LONG")) {
                                            c8 = 3;
                                            break;
                                        }
                                        break;
                                    case 782694408:
                                        if (str2.equals("BOOLEAN")) {
                                            c8 = 0;
                                            break;
                                        }
                                        break;
                                }
                                if (c8 == 0) {
                                    final boolean z = bundle.getBoolean("preference_value");
                                    int iHashCode2 = string2.hashCode();
                                    if (iHashCode2 != -148509576) {
                                        c9 = (iHashCode2 == 94093037 && string2.equals("bugle")) ? (char) 0 : (char) 65535;
                                        if (c9 != 0) {
                                            ((crqv) bxmbVarBJ.c.b()).h(string, z);
                                            bundle4.putBoolean("result_success_key", true);
                                            eijuVarA = eijx.e(bundle4);
                                        } else if (c9 != 1) {
                                            eijuVarA = bxma.a(6);
                                        } else {
                                            eijuVarA = (string.startsWith("configuration_terms_and_conditions_consent_") ? ((cjxi) bxmbVarBJ.d.b()).d.j(new ejvr() { // from class: cjwf
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.ejvr
                                                public final Object apply(Object obj) {
                                                    cjub cjubVar = (cjub) ((cjuu) obj).toBuilder();
                                                    String str3 = string;
                                                    str3.getClass();
                                                    cjubVar.copyOnWrite();
                                                    cjuu cjuuVar = (cjuu) cjubVar.instance;
                                                    evub evubVar = cjuuVar.d;
                                                    if (!evubVar.b) {
                                                        cjuuVar.d = evubVar.a();
                                                    }
                                                    cjuuVar.d.put(str3, Boolean.valueOf(z));
                                                    return (cjuu) cjubVar.build();
                                                }
                                            }).h(new ejvr() { // from class: cjwm
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.ejvr
                                                public final Object apply(Object obj) {
                                                    return null;
                                                }
                                            }, eoqg.a) : eijx.d(new IllegalArgumentException("Not an allowed key."))).h(new ejvr() { // from class: bxlv
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.ejvr
                                                public final Object apply(Object obj) {
                                                    Bundle bundle5 = bundle4;
                                                    bundle5.putBoolean("result_success_key", true);
                                                    return bundle5;
                                                }
                                            }, eoqg.a);
                                        }
                                    } else {
                                        if (string2.equals("RcsApplicationData")) {
                                            c9 = 1;
                                        }
                                        if (c9 != 0) {
                                        }
                                    }
                                } else if (c8 == 1) {
                                    final String string3 = bundle.getString("preference_value", "");
                                    int iHashCode3 = string2.hashCode();
                                    if (iHashCode3 == -1807682005) {
                                        if (string2.equals("bugle_mobile_configuration")) {
                                            c10 = 2;
                                        }
                                        if (c10 == 0) {
                                        }
                                    } else if (iHashCode3 != -148509576) {
                                        c10 = (iHashCode3 == 94093037 && string2.equals("bugle")) ? (char) 0 : (char) 65535;
                                        if (c10 == 0) {
                                            bundle4.putBoolean("result_success_key", true);
                                            ((crqv) bxmbVarBJ.c.b()).l(string, string3);
                                            eijuVarA = eijx.e(bundle4);
                                        } else if (c10 == 1) {
                                            cjxi cjxiVar = (cjxi) bxmbVarBJ.d.b();
                                            if (string.startsWith("phone_number_input_ui_event_key_for_sim_")) {
                                                try {
                                                    eijuVarD = cjxiVar.b(string.replaceFirst("phone_number_input_ui_event_key_for_sim_", ""), (cjsb) bxme.a(string3, cjsb.a));
                                                } catch (evtj unused) {
                                                    eijuVarD = eijx.d(new IllegalArgumentException("Not a valid PhoneNumberInputUIEvent string."));
                                                }
                                            } else if (string.startsWith("phone_number_record_for_sim_")) {
                                                try {
                                                    eijuVarD = cjxiVar.e(string.replaceFirst("phone_number_record_for_sim_", ""), (cjtu) bxme.a(string3, cjtu.a));
                                                } catch (evtj unused2) {
                                                    eijuVarD = eijx.d(new IllegalArgumentException("Invalid phone number record proto"));
                                                }
                                            } else if (string.startsWith("phone_number_record_by_sim_and_msisdn_source_")) {
                                                List listI = ejxk.d("_").i(string.replaceFirst("phone_number_record_by_sim_and_msisdn_source_", ""));
                                                final cjqm cjqmVar = new cjqm((String) listI.get(0), ewpa.b(Integer.parseInt((String) listI.get(1))));
                                                try {
                                                    final cjtu cjtuVar = (cjtu) bxme.a(string3, cjtu.a);
                                                    eiju eijuVarJ2 = cjxiVar.d.j(new ejvr() { // from class: cjvj
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.ejvr
                                                        public final Object apply(Object obj) {
                                                            cjub cjubVar = (cjub) ((cjuu) obj).toBuilder();
                                                            String string4 = cjqmVar.toString();
                                                            cjtu cjtuVar2 = cjtuVar;
                                                            cjtuVar2.getClass();
                                                            cjubVar.copyOnWrite();
                                                            cjuu cjuuVar = (cjuu) cjubVar.instance;
                                                            evub evubVar = cjuuVar.i;
                                                            if (!evubVar.b) {
                                                                cjuuVar.i = evubVar.a();
                                                            }
                                                            cjuuVar.i.put(string4, cjtuVar2);
                                                            return (cjuu) cjubVar.build();
                                                        }
                                                    });
                                                    egzg egzgVar = cjxiVar.f;
                                                    egxy egxyVar = new egxy();
                                                    egxyVar.b(eijuVarJ2);
                                                    egxyVar.c("phone_number_record_data_source_key");
                                                    eijuVarD = eiju.g(egzgVar.a(egxyVar.a())).h(new ejvr() { // from class: cjvl
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.ejvr
                                                        public final Object apply(Object obj) {
                                                            return null;
                                                        }
                                                    }, eoqg.a);
                                                } catch (evtj unused3) {
                                                    eijuVarD = eijx.d(new IllegalArgumentException("Invalid phone number record proto"));
                                                }
                                            } else if (string.startsWith("provisioning_otp_sms")) {
                                                try {
                                                    eijuVarD = cjxiVar.f(string, (cjty) bxme.a(string3, cjty.a));
                                                } catch (evtj unused4) {
                                                    eijuVarD = eijx.d(new IllegalArgumentException("Invalid Otp proto"));
                                                }
                                            } else if (string.startsWith("provisioning_success_data_for_sim_") || string.startsWith("provisioning_success_data_for_imsi_")) {
                                                try {
                                                    final cjua cjuaVar = (cjua) bxme.a(string3, cjua.a);
                                                    eijuVarD = cjxiVar.d.j(new ejvr() { // from class: cjwt
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.ejvr
                                                        public final Object apply(Object obj) {
                                                            cjub cjubVar = (cjub) ((cjuu) obj).toBuilder();
                                                            String str3 = string;
                                                            str3.getClass();
                                                            cjua cjuaVar2 = cjuaVar;
                                                            cjuaVar2.getClass();
                                                            cjubVar.copyOnWrite();
                                                            cjuu cjuuVar = (cjuu) cjubVar.instance;
                                                            evub evubVar = cjuuVar.m;
                                                            if (!evubVar.b) {
                                                                cjuuVar.m = evubVar.a();
                                                            }
                                                            cjuuVar.m.put(str3, cjuaVar2);
                                                            return (cjuu) cjubVar.build();
                                                        }
                                                    }).h(new ejvr() { // from class: cjwu
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.ejvr
                                                        public final Object apply(Object obj) {
                                                            return null;
                                                        }
                                                    }, eoqg.a);
                                                } catch (evtj unused5) {
                                                    eijuVarD = eijx.d(new IllegalArgumentException("Invalid ProvisioningSuccessData proto"));
                                                }
                                            } else {
                                                switch (string.hashCode()) {
                                                    case -1495894887:
                                                        if (!string.equals("currentActiveMsisdn")) {
                                                            c11 = 65535;
                                                            break;
                                                        } else {
                                                            c11 = 0;
                                                            break;
                                                        }
                                                    case -459593146:
                                                        if (string.equals("rcsProvisioningGoogleToSConfiguration")) {
                                                            c11 = 2;
                                                            break;
                                                        }
                                                        break;
                                                    case 24910871:
                                                        if (string.equals("rcs_provisioning_rcs_default_on_server_update_time_key")) {
                                                            c11 = 5;
                                                            break;
                                                        }
                                                        break;
                                                    case 486608777:
                                                        if (string.equals("rcsProvisioningGoogleToSServerUpdateTime")) {
                                                            c11 = 4;
                                                            break;
                                                        }
                                                        break;
                                                    case 1228908193:
                                                        if (string.equals("gmscoreIidToken")) {
                                                            c11 = 1;
                                                            break;
                                                        }
                                                        break;
                                                    case 2043901574:
                                                        if (string.equals("rcs_provisioning_rcs_default_on_configuration")) {
                                                            c11 = 3;
                                                            break;
                                                        }
                                                        break;
                                                }
                                                if (c11 == 0) {
                                                    eijuVarD = cjxiVar.d.j(new ejvr() { // from class: cjvx
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.ejvr
                                                        public final Object apply(Object obj) {
                                                            cjub cjubVar = (cjub) ((cjuu) obj).toBuilder();
                                                            cjubVar.copyOnWrite();
                                                            cjuu cjuuVar = (cjuu) cjubVar.instance;
                                                            String str3 = string3;
                                                            str3.getClass();
                                                            cjuuVar.c = str3;
                                                            return (cjuu) cjubVar.build();
                                                        }
                                                    }).h(new ejvr() { // from class: cjvy
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.ejvr
                                                        public final Object apply(Object obj) {
                                                            return null;
                                                        }
                                                    }, eoqg.a);
                                                } else if (c11 == 1) {
                                                    eijuVarD = cjxiVar.d.j(new ejvr() { // from class: cjxb
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.ejvr
                                                        public final Object apply(Object obj) {
                                                            cjub cjubVar = (cjub) ((cjuu) obj).toBuilder();
                                                            cjubVar.copyOnWrite();
                                                            cjuu cjuuVar = (cjuu) cjubVar.instance;
                                                            String str3 = string3;
                                                            str3.getClass();
                                                            cjuuVar.e = str3;
                                                            return (cjuu) cjubVar.build();
                                                        }
                                                    }).h(new ejvr() { // from class: cjxc
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.ejvr
                                                        public final Object apply(Object obj) {
                                                            return null;
                                                        }
                                                    }, eoqg.a);
                                                } else if (c11 == 2) {
                                                    try {
                                                        final cjxn cjxnVar = (cjxn) bxme.a(string3, cjxn.a);
                                                        eijuVarD = cjxiVar.d.j(new ejvr() { // from class: cjvz
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.ejvr
                                                            public final Object apply(Object obj) {
                                                                cjub cjubVar = (cjub) ((cjuu) obj).toBuilder();
                                                                cjubVar.copyOnWrite();
                                                                cjuu cjuuVar = (cjuu) cjubVar.instance;
                                                                cjxn cjxnVar2 = cjxnVar;
                                                                cjxnVar2.getClass();
                                                                cjuuVar.f = cjxnVar2;
                                                                cjuuVar.b |= 1;
                                                                return (cjuu) cjubVar.build();
                                                            }
                                                        }).h(new ejvr() { // from class: cjwa
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.ejvr
                                                            public final Object apply(Object obj) {
                                                                return null;
                                                            }
                                                        }, eoqg.a);
                                                    } catch (evtj unused6) {
                                                        eijuVarD = eijx.d(new IllegalArgumentException("Not an valid RcsProvisioningGoogleTosConfiguration string."));
                                                    }
                                                } else if (c11 == 3) {
                                                    try {
                                                        final cjxn cjxnVar2 = (cjxn) bxme.a(string3, cjxn.a);
                                                        eijuVarD = cjxiVar.d.j(new ejvr() { // from class: cjuy
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.ejvr
                                                            public final Object apply(Object obj) {
                                                                cjub cjubVar = (cjub) ((cjuu) obj).toBuilder();
                                                                cjubVar.copyOnWrite();
                                                                cjuu cjuuVar = (cjuu) cjubVar.instance;
                                                                cjxn cjxnVar3 = cjxnVar2;
                                                                cjxnVar3.getClass();
                                                                cjuuVar.q = cjxnVar3;
                                                                cjuuVar.b |= 2;
                                                                return (cjuu) cjubVar.build();
                                                            }
                                                        }).h(new ejvr() { // from class: cjuz
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.ejvr
                                                            public final Object apply(Object obj) {
                                                                return null;
                                                            }
                                                        }, eoqg.a);
                                                    } catch (evtj unused7) {
                                                        eijuVarD = eijx.d(new IllegalArgumentException("Not a valid RcsProvisioningGoogleTosConfiguration string."));
                                                    }
                                                } else if (c11 == 4) {
                                                    try {
                                                        final evvp evvpVar = (evvp) bxme.a(string3, evvp.a);
                                                        eijuVarD = cjxiVar.d.j(new ejvr() { // from class: cjwx
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.ejvr
                                                            public final Object apply(Object obj) {
                                                                cjuu cjuuVar = (cjuu) obj;
                                                                cjub cjubVar = (cjub) cjuuVar.toBuilder();
                                                                cjxn cjxnVar3 = cjuuVar.f;
                                                                if (cjxnVar3 == null) {
                                                                    cjxnVar3 = cjxn.a;
                                                                }
                                                                evvp evvpVar2 = evvpVar;
                                                                cjxm cjxmVar = (cjxm) cjxnVar3.toBuilder();
                                                                cjxmVar.copyOnWrite();
                                                                cjxn cjxnVar4 = (cjxn) cjxmVar.instance;
                                                                evvpVar2.getClass();
                                                                cjxnVar4.g = evvpVar2;
                                                                cjxnVar4.b |= 2;
                                                                cjxn cjxnVar5 = (cjxn) cjxmVar.build();
                                                                cjubVar.copyOnWrite();
                                                                cjuu cjuuVar2 = (cjuu) cjubVar.instance;
                                                                cjxnVar5.getClass();
                                                                cjuuVar2.f = cjxnVar5;
                                                                cjuuVar2.b |= 1;
                                                                return (cjuu) cjubVar.build();
                                                            }
                                                        }).h(new ejvr() { // from class: cjwy
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.ejvr
                                                            public final Object apply(Object obj) {
                                                                return null;
                                                            }
                                                        }, eoqg.a);
                                                    } catch (evtj unused8) {
                                                        eijuVarD = eijx.d(new IllegalArgumentException("Not an valid server update time string."));
                                                    }
                                                } else if (c11 != 5) {
                                                    eijuVarD = eijx.d(new IllegalArgumentException("Not an allowed key."));
                                                } else {
                                                    try {
                                                        final evvp evvpVar2 = (evvp) bxme.a(string3, evvp.a);
                                                        eijuVarD = cjxiVar.d.j(new ejvr() { // from class: cjwk
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.ejvr
                                                            public final Object apply(Object obj) {
                                                                cjuu cjuuVar = (cjuu) obj;
                                                                cjub cjubVar = (cjub) cjuuVar.toBuilder();
                                                                cjxn cjxnVar3 = cjuuVar.q;
                                                                if (cjxnVar3 == null) {
                                                                    cjxnVar3 = cjxn.a;
                                                                }
                                                                evvp evvpVar3 = evvpVar2;
                                                                cjxm cjxmVar = (cjxm) cjxnVar3.toBuilder();
                                                                cjxmVar.copyOnWrite();
                                                                cjxn cjxnVar4 = (cjxn) cjxmVar.instance;
                                                                evvpVar3.getClass();
                                                                cjxnVar4.g = evvpVar3;
                                                                cjxnVar4.b |= 2;
                                                                cjxn cjxnVar5 = (cjxn) cjxmVar.build();
                                                                cjubVar.copyOnWrite();
                                                                cjuu cjuuVar2 = (cjuu) cjubVar.instance;
                                                                cjxnVar5.getClass();
                                                                cjuuVar2.q = cjxnVar5;
                                                                cjuuVar2.b |= 2;
                                                                return (cjuu) cjubVar.build();
                                                            }
                                                        }).h(new ejvr() { // from class: cjwl
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.ejvr
                                                            public final Object apply(Object obj) {
                                                                return null;
                                                            }
                                                        }, eoqg.a);
                                                    } catch (evtj unused9) {
                                                        eijuVarD = eijx.d(new IllegalArgumentException("Not a valid server update time string."));
                                                    }
                                                }
                                            }
                                            eijuVarA = eijuVarD.h(new ejvr() { // from class: bxlr
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.ejvr
                                                public final Object apply(Object obj) {
                                                    Bundle bundle5 = bundle4;
                                                    bundle5.putBoolean("result_success_key", true);
                                                    return bundle5;
                                                }
                                            }, eoqg.a);
                                        } else if (c10 != 2) {
                                            eijuVarA = bxma.a(6);
                                        } else {
                                            cebb cebbVar = (cebb) bxmbVarBJ.g.b();
                                            try {
                                                if ("bugle_all_mobile_configurations".equals(string)) {
                                                    final digk digkVar = (digk) bxme.a(string3, digk.a);
                                                    eijuVarD2 = cebbVar.a.j(new ejvr() { // from class: ceau
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.ejvr
                                                        public final Object apply(Object obj) {
                                                            return digkVar;
                                                        }
                                                    }).h(new ejvr() { // from class: ceav
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.ejvr
                                                        public final Object apply(Object obj) {
                                                            return null;
                                                        }
                                                    }, eoqg.a);
                                                } else {
                                                    final digh dighVar = (digh) bxme.a(string3, digh.a);
                                                    eijuVarD2 = cebbVar.a.j(new ejvr() { // from class: ceaw
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.ejvr
                                                        public final Object apply(Object obj) {
                                                            digi digiVar = (digi) ((digk) obj).toBuilder();
                                                            String str3 = string;
                                                            str3.getClass();
                                                            digh dighVar2 = dighVar;
                                                            dighVar2.getClass();
                                                            digiVar.copyOnWrite();
                                                            ((digk) digiVar.instance).a().put(str3, dighVar2);
                                                            return (digk) digiVar.build();
                                                        }
                                                    }).h(new ejvr() { // from class: ceax
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // defpackage.ejvr
                                                        public final Object apply(Object obj) {
                                                            return null;
                                                        }
                                                    }, eoqg.a);
                                                }
                                            } catch (evtj unused10) {
                                                eijuVarD2 = eijx.d(new IllegalArgumentException("Not a valid MobileConfigurationData string."));
                                            }
                                            eijuVarA = eijuVarD2.h(new ejvr() { // from class: bxls
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.ejvr
                                                public final Object apply(Object obj) {
                                                    Bundle bundle5 = bundle4;
                                                    bundle5.putBoolean("result_success_key", true);
                                                    return bundle5;
                                                }
                                            }, eoqg.a);
                                        }
                                    } else {
                                        if (string2.equals("RcsApplicationData")) {
                                            c10 = 1;
                                        }
                                        if (c10 == 0) {
                                        }
                                    }
                                } else if (c8 == 2) {
                                    final int i = bundle.getInt("preference_value");
                                    int iHashCode4 = string2.hashCode();
                                    if (iHashCode4 != -148509576) {
                                        c12 = (iHashCode4 == 94093037 && string2.equals("bugle")) ? (char) 0 : (char) 65535;
                                        if (c12 != 0) {
                                            bundle4.putBoolean("result_success_key", true);
                                            ((crqv) bxmbVarBJ.c.b()).j(string, i);
                                            eijuVarA = eijx.e(bundle4);
                                        } else if (c12 != 1) {
                                            eijuVarA = bxma.a(6);
                                        } else {
                                            eijuVarA = (string.startsWith("upiAttemptsCount") ? ((cjxi) bxmbVarBJ.d.b()).d.j(new ejvr() { // from class: cjvb
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.ejvr
                                                public final Object apply(Object obj) {
                                                    cjub cjubVar = (cjub) ((cjuu) obj).toBuilder();
                                                    String str3 = string;
                                                    str3.getClass();
                                                    cjubVar.copyOnWrite();
                                                    cjuu cjuuVar = (cjuu) cjubVar.instance;
                                                    evub evubVar = cjuuVar.k;
                                                    if (!evubVar.b) {
                                                        cjuuVar.k = evubVar.a();
                                                    }
                                                    cjuuVar.k.put(str3, Integer.valueOf(i));
                                                    return (cjuu) cjubVar.build();
                                                }
                                            }).h(new ejvr() { // from class: cjvc
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.ejvr
                                                public final Object apply(Object obj) {
                                                    return null;
                                                }
                                            }, eoqg.a) : eijx.d(new IllegalArgumentException("Not an allowed key."))).h(new ejvr() { // from class: bxly
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.ejvr
                                                public final Object apply(Object obj) {
                                                    Bundle bundle5 = bundle4;
                                                    bundle5.putBoolean("result_success_key", true);
                                                    return bundle5;
                                                }
                                            }, eoqg.a);
                                        }
                                    } else {
                                        if (string2.equals("RcsApplicationData")) {
                                            c12 = 1;
                                        }
                                        if (c12 != 0) {
                                        }
                                    }
                                } else if (c8 != 3) {
                                    cqbd cqbdVarB3 = bxmb.a.b();
                                    cqbdVarB3.I("Unsupported operation, value type unknown");
                                    cqbdVarB3.A("valueType", str2);
                                    cqbdVarB3.r();
                                    eijuVarA = bxma.a(5);
                                } else {
                                    long j = bundle.getLong("preference_value");
                                    int iHashCode5 = string2.hashCode();
                                    if (iHashCode5 != -148509576) {
                                        c13 = (iHashCode5 == 94093037 && string2.equals("bugle")) ? (char) 0 : (char) 65535;
                                        if (c13 != 0) {
                                            ((crqv) bxmbVarBJ.c.b()).k(string, j);
                                            bundle4.putBoolean("result_success_key", true);
                                            eijuVarA = eijx.e(bundle4);
                                        } else if (c13 != 1) {
                                            eijuVarA = bxma.a(6);
                                        } else {
                                            eijuVarA = eijx.d(new IllegalArgumentException("Not an allowed key.")).h(new ejvr() { // from class: bxlt
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.ejvr
                                                public final Object apply(Object obj) {
                                                    Bundle bundle5 = bundle4;
                                                    bundle5.putBoolean("result_success_key", true);
                                                    return bundle5;
                                                }
                                            }, eoqg.a);
                                        }
                                    } else {
                                        if (string2.equals("RcsApplicationData")) {
                                            c13 = 1;
                                        }
                                        if (c13 != 0) {
                                        }
                                    }
                                }
                            }
                        } else if (str2 == null) {
                            eijuVarA = bxma.a(5);
                        } else {
                            switch (str2.hashCode()) {
                                case -1838656495:
                                    if (!str2.equals("STRING")) {
                                        c2 = 65535;
                                        break;
                                    } else {
                                        c2 = 1;
                                        break;
                                    }
                                case -1618932450:
                                    if (str2.equals("INTEGER")) {
                                        c2 = 2;
                                        break;
                                    }
                                    break;
                                case 2342524:
                                    if (str2.equals("LONG")) {
                                        c2 = 3;
                                        break;
                                    }
                                    break;
                                case 782694408:
                                    if (str2.equals("BOOLEAN")) {
                                        c2 = 0;
                                        break;
                                    }
                                    break;
                            }
                            if (c2 == 0) {
                                boolean z2 = bundle.getBoolean("preference_value");
                                switch (string2.hashCode()) {
                                    case -2117022075:
                                        if (!string2.equals("BuglePhenotypeFlagsRelay")) {
                                            c3 = 65535;
                                            break;
                                        } else {
                                            c3 = 3;
                                            break;
                                        }
                                    case -1633608313:
                                        if (string2.equals("BuglePhoneNumberUtils")) {
                                            c3 = 2;
                                            break;
                                        }
                                        break;
                                    case -148509576:
                                        if (string2.equals("RcsApplicationData")) {
                                            c3 = 4;
                                            break;
                                        }
                                        break;
                                    case 94093037:
                                        if (string2.equals("bugle")) {
                                            c3 = 0;
                                            break;
                                        }
                                        break;
                                    case 805343129:
                                        if (string2.equals("BuglePermissionChecker")) {
                                            c3 = 1;
                                            break;
                                        }
                                        break;
                                }
                                if (c3 == 0) {
                                    bundle4.putBoolean("result_success_key", true);
                                    bundle4.putBoolean("preference_key", ((crqv) bxmbVarBJ.c.b()).q(string, z2));
                                    eijuVarA = eijx.e(bundle4);
                                } else if (c3 != 1) {
                                    if (c3 != 2) {
                                        if (c3 != 3) {
                                            if (c3 != 4) {
                                                eijuVarA = bxma.a(6);
                                            } else {
                                                eijuVarA = (string.startsWith("configuration_terms_and_conditions_consent_") ? ((cjxi) bxmbVarBJ.d.b()).d().h(new ejvr() { // from class: cjvu
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.ejvr
                                                    public final Object apply(Object obj) {
                                                        return (Boolean) Map.EL.getOrDefault(DesugarCollections.unmodifiableMap(((cjuu) obj).d), string, false);
                                                    }
                                                }, eoqg.a) : eijx.d(new IllegalArgumentException("Not an allowed key."))).h(new ejvr() { // from class: bxlw
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.ejvr
                                                    public final Object apply(Object obj) {
                                                        Bundle bundle5 = bundle4;
                                                        bundle5.putBoolean("result_success_key", true);
                                                        bundle5.putBoolean("preference_key", ((Boolean) obj).booleanValue());
                                                        return bundle5;
                                                    }
                                                }, eoqg.a);
                                            }
                                        } else if ("enable_simplified_messaging_api".equals(string) || "enable_chat_api_for_groups".equals(string)) {
                                            bundle4.putBoolean("preference_key", true);
                                            bundle4.putBoolean("result_success_key", true);
                                            eijuVarA = eijx.e(bundle4);
                                        } else {
                                            eijuVarA = bxma.a(9);
                                        }
                                    } else if ("com.google.android.ims.provisioning.engine.bugle_default_sms_app".equals(string)) {
                                        bundle4.putBoolean("result_success_key", true);
                                        bundle4.putBoolean("preference_key", ((crmx) bxmbVarBJ.f.b()).G());
                                        eijuVarA = eijx.e(bundle4);
                                    } else {
                                        eijuVarA = bxma.a(9);
                                    }
                                } else if ("com.google.android.ims.provisioning.engine.bugle_has_required_permission".equals(string)) {
                                    bundle4.putBoolean("result_success_key", true);
                                    bundle4.putBoolean("preference_key", ((crma) bxmbVarBJ.e.b()).j());
                                    eijuVarA = eijx.e(bundle4);
                                } else {
                                    eijuVarA = bxma.a(9);
                                }
                            } else if (c2 == 1) {
                                final String string4 = bundle.getString("preference_value");
                                switch (string2.hashCode()) {
                                    case -1807682005:
                                        if (!string2.equals("bugle_mobile_configuration")) {
                                            c4 = 65535;
                                            break;
                                        } else {
                                            c4 = 3;
                                            break;
                                        }
                                    case -148509576:
                                        if (string2.equals("RcsApplicationData")) {
                                            c4 = 1;
                                            break;
                                        }
                                        break;
                                    case 94093037:
                                        if (string2.equals("bugle")) {
                                            c4 = 0;
                                            break;
                                        }
                                        break;
                                    case 1578560546:
                                        if (string2.equals("sim_state_tracker")) {
                                            c4 = 2;
                                            break;
                                        }
                                        break;
                                }
                                if (c4 == 0) {
                                    eijuVarE = eijx.e(((crqv) bxmbVarBJ.c.b()).f(string, string4));
                                } else if (c4 == 1) {
                                    cjxi cjxiVar2 = (cjxi) bxmbVarBJ.d.b();
                                    if (string.startsWith("provisioning_otp_sms")) {
                                        eijuVarE = cjxiVar2.d().h(new ejvr() { // from class: cjwc
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj) {
                                                return bxme.b((cjty) Map.EL.getOrDefault(DesugarCollections.unmodifiableMap(((cjuu) obj).l), string, cjty.a));
                                            }
                                        }, eoqg.a);
                                    } else if (string.startsWith("provisioning_success_data_for_sim_") || string.startsWith("provisioning_success_data_for_imsi_")) {
                                        eijuVarE = cjxiVar2.d().h(new ejvr() { // from class: cjva
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj) {
                                                return bxme.b((cjua) Map.EL.getOrDefault(DesugarCollections.unmodifiableMap(((cjuu) obj).m), string, cjua.a));
                                            }
                                        }, eoqg.a);
                                    } else if (string.startsWith("phone_number_record_for_sim_")) {
                                        eijuVarE = cjxiVar2.d().h(new ejvr() { // from class: cjwh
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj) {
                                                return bxme.b((cjtu) Map.EL.getOrDefault(DesugarCollections.unmodifiableMap(((cjuu) obj).h), string, cjtu.a));
                                            }
                                        }, eoqg.a);
                                    } else if (string.startsWith("phone_number_record_by_sim_and_msisdn_source_")) {
                                        eijuVarE = cjxiVar2.d().h(new ejvr() { // from class: cjwd
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj) {
                                                return bxme.b((cjtu) Map.EL.getOrDefault(DesugarCollections.unmodifiableMap(((cjuu) obj).i), string, cjtu.a));
                                            }
                                        }, eoqg.a);
                                    } else if (string.startsWith("rcs_provisioning_carrier_tos_configuration_")) {
                                        ejwl.a(string.startsWith("rcs_provisioning_carrier_tos_configuration_"));
                                        final String strReplaceFirst = string.replaceFirst("rcs_provisioning_carrier_tos_configuration_", "");
                                        eijuVarE = cjxiVar2.d().h(new ejvr() { // from class: cjxd
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj) {
                                                return bxme.b((cjxl) Map.EL.getOrDefault(DesugarCollections.unmodifiableMap(((cjuu) obj).n), strReplaceFirst, cjxl.a));
                                            }
                                        }, eoqg.a);
                                    } else {
                                        switch (string.hashCode()) {
                                            case -1495894887:
                                                if (!string.equals("currentActiveMsisdn")) {
                                                    c5 = 65535;
                                                    break;
                                                } else {
                                                    c5 = 0;
                                                    break;
                                                }
                                            case -459593146:
                                                if (string.equals("rcsProvisioningGoogleToSConfiguration")) {
                                                    c5 = 2;
                                                    break;
                                                }
                                                break;
                                            case 1228908193:
                                                if (string.equals("gmscoreIidToken")) {
                                                    c5 = 1;
                                                    break;
                                                }
                                                break;
                                            case 2043901574:
                                                if (string.equals("rcs_provisioning_rcs_default_on_configuration")) {
                                                    c5 = 3;
                                                    break;
                                                }
                                                break;
                                        }
                                        eijuVarE = c5 != 0 ? c5 != 1 ? c5 != 2 ? c5 != 3 ? eijx.d(new IllegalArgumentException("Not an allowed key.")) : cjxiVar2.d().h(new ejvr() { // from class: cjvs
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj) {
                                                cjxn cjxnVar3 = ((cjuu) obj).q;
                                                if (cjxnVar3 == null) {
                                                    cjxnVar3 = cjxn.a;
                                                }
                                                return bxme.b(cjxnVar3);
                                            }
                                        }, eoqg.a) : cjxiVar2.d().h(new ejvr() { // from class: cjwn
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj) {
                                                cjxn cjxnVar3 = ((cjuu) obj).f;
                                                if (cjxnVar3 == null) {
                                                    cjxnVar3 = cjxn.a;
                                                }
                                                return bxme.b(cjxnVar3);
                                            }
                                        }, eoqg.a) : cjxiVar2.d().h(new ejvr() { // from class: cjxa
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj) {
                                                return ((cjuu) obj).e;
                                            }
                                        }, eoqg.a) : cjxiVar2.d().h(new ejvr() { // from class: cjvn
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj) {
                                                return ((cjuu) obj).c;
                                            }
                                        }, eoqg.a);
                                    }
                                } else if (c4 == 2) {
                                    eijuVarE = !string.equals("sim_id") ? eijx.e(string4) : ((cmlb) bxmbVarBJ.h.b()).e(cmla.a).h(new ejvr() { // from class: bxlu
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj) {
                                            Optional map = ((Optional) obj).map(new Function() { // from class: bxlo
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj2) {
                                                    return ((cmmh) obj2).c;
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            });
                                            String str3 = string4;
                                            if (str3 == null) {
                                                str3 = "";
                                            }
                                            return (String) map.orElse(str3);
                                        }
                                    }, eoqg.a);
                                } else if (c4 != 3) {
                                    eijuVarE = eijx.d(new bxma(6));
                                } else {
                                    cebb cebbVar2 = (cebb) bxmbVarBJ.g.b();
                                    if ("bugle_all_mobile_configurations".equals(string)) {
                                        eijuVarE = cebbVar2.a.h().h(new ejvr() { // from class: ceay
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj) {
                                                return bxme.b((digk) obj);
                                            }
                                        }, eoqg.a);
                                    } else {
                                        eiju eijuVarH = cebbVar2.a.h();
                                        ejvr ejvrVar2 = new ejvr() { // from class: ceba
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj) {
                                                return DesugarCollections.unmodifiableMap(((digk) obj).b);
                                            }
                                        };
                                        eoqg eoqgVar2 = eoqg.a;
                                        eijuVarE = eijuVarH.h(ejvrVar2, eoqgVar2).h(new ejvr() { // from class: ceas
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj) {
                                                return (digh) Map.EL.getOrDefault((java.util.Map) obj, string, digh.a);
                                            }
                                        }, eoqgVar2).h(new ejvr() { // from class: ceaz
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj) {
                                                return bxme.b((digh) obj);
                                            }
                                        }, eoqgVar2);
                                    }
                                }
                                eijuVarA = eijuVarE.h(new ejvr() { // from class: bxlp
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj) {
                                        Bundle bundle5 = bundle4;
                                        bundle5.putBoolean("result_success_key", true);
                                        bundle5.putString("preference_key", (String) obj);
                                        return bundle5;
                                    }
                                }, eoqg.a);
                            } else if (c2 == 2) {
                                final int i2 = bundle.getInt("preference_value");
                                int iHashCode6 = string2.hashCode();
                                if (iHashCode6 != -148509576) {
                                    c6 = (iHashCode6 == 94093037 && string2.equals("bugle")) ? (char) 0 : (char) 65535;
                                    if (c6 != 0) {
                                        bundle4.putBoolean("result_success_key", true);
                                        bundle4.putInt("preference_key", ((crqv) bxmbVarBJ.c.b()).d(string, i2));
                                        eijuVarA = eijx.e(bundle4);
                                    } else if (c6 != 1) {
                                        eijuVarA = bxma.a(6);
                                    } else {
                                        eijuVarA = (string.startsWith("upiAttemptsCount") ? ((cjxi) bxmbVarBJ.d.b()).d().h(new ejvr() { // from class: cjws
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj) {
                                                return (Integer) Map.EL.getOrDefault(DesugarCollections.unmodifiableMap(((cjuu) obj).k), string, Integer.valueOf(i2));
                                            }
                                        }, eoqg.a) : eijx.d(new IllegalArgumentException("Not an allowed key."))).h(new ejvr() { // from class: bxlz
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj) {
                                                Bundle bundle5 = bundle4;
                                                bundle5.putBoolean("result_success_key", true);
                                                bundle5.putInt("preference_key", ((Integer) obj).intValue());
                                                return bundle5;
                                            }
                                        }, eoqg.a);
                                    }
                                } else {
                                    if (string2.equals("RcsApplicationData")) {
                                        c6 = 1;
                                    }
                                    if (c6 != 0) {
                                    }
                                }
                            } else if (c2 != 3) {
                                cqbd cqbdVarB4 = bxmb.a.b();
                                cqbdVarB4.I("Unsupported operation");
                                cqbdVarB4.A("valueType", str2);
                                cqbdVarB4.r();
                                eijuVarA = bxma.a(5);
                            } else {
                                long j2 = bundle.getLong("preference_value");
                                int iHashCode7 = string2.hashCode();
                                if (iHashCode7 != -148509576) {
                                    c7 = (iHashCode7 == 94093037 && string2.equals("bugle")) ? (char) 0 : (char) 65535;
                                    if (c7 != 0) {
                                        bundle4.putBoolean("result_success_key", true);
                                        bundle4.putLong("preference_key", ((crqv) bxmbVarBJ.c.b()).e(string, j2));
                                        eijuVarA = eijx.e(bundle4);
                                    } else if (c7 != 1) {
                                        eijuVarA = bxma.a(6);
                                    } else {
                                        eijuVarA = eijx.d(new IllegalArgumentException("Not an allowed key.")).h(new ejvr() { // from class: bxlq
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj) {
                                                Long l = (Long) obj;
                                                boolean z3 = l != null;
                                                Bundle bundle5 = bundle4;
                                                bundle5.putBoolean("result_success_key", z3);
                                                bundle5.putLong("preference_key", l != null ? l.longValue() : 0L);
                                                return bundle5;
                                            }
                                        }, eoqg.a);
                                    }
                                } else {
                                    if (string2.equals("RcsApplicationData")) {
                                        c7 = 1;
                                    }
                                    if (c7 != 0) {
                                    }
                                }
                            }
                        }
                    } else {
                        if (str.equals("GET")) {
                            c = 0;
                        }
                        if (c != 0) {
                        }
                    }
                }
            }
            eiju eijuVarE2 = eijuVarA.e(bxma.class, new ejvr() { // from class: bxmc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    Bundle bundle5 = new Bundle();
                    int i3 = ((bxma) obj).a;
                    int i4 = i3 - 1;
                    if (i3 == 0) {
                        throw null;
                    }
                    bundle5.putInt("result_error_key", i4);
                    return bundle5;
                }
            }, eoqg.a);
            String name = Thread.currentThread().getName();
            if (name != null && ("Firebase-Messaging-Intent-Handle".equals(name) || name.startsWith("AsyncTask #"))) {
                try {
                    bundle2 = (Bundle) eijuVarE2.get();
                } catch (InterruptedException | ExecutionException e) {
                    if (e instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    a.s("Call to Future inside SharedStorageProvider BinderThread failed: ", e);
                    bundle2 = new Bundle();
                    bundle2.putInt("result_error_key", 7);
                }
            } else if (ecem.g()) {
                try {
                    bundle2 = (Bundle) eork.q(eijuVarE2);
                } catch (ExecutionException unused11) {
                }
            } else {
                try {
                    bundle2 = (Bundle) dqle.a(eijuVarE2);
                } catch (InterruptedException | ExecutionException e2) {
                    if (e2 instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    a.s("Call to Future inside SharedStorageProvider BinderThread failed: ", e2);
                    bundle2 = new Bundle();
                    bundle2.putInt("result_error_key", 7);
                }
            }
            eifpVarA.close();
            return bundle2;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        throw new UnsupportedOperationException(String.format("delete not supported: %s", uri));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        throw new UnsupportedOperationException(String.format("getType not supported: %s", uri));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException(String.format("insert not supported: %s", uri));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        throw new UnsupportedOperationException(String.format("query not supported: %s", uri));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException(String.format("update not supported: %s", uri));
    }
}
