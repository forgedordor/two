package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import j$.util.Collection;
import j$.util.Map;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import java.util.function.Predicate;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crfn extends fcyz implements fdat {
    int a;
    final /* synthetic */ crgd b;
    final /* synthetic */ List c;
    final /* synthetic */ MessageCoreData d;
    final /* synthetic */ ekfw e;
    Object f;
    Object g;
    private /* synthetic */ Object h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public crfn(fcxy fcxyVar, crgd crgdVar, List list, MessageCoreData messageCoreData, ekfw ekfwVar) {
        super(2, fcxyVar);
        this.b = crgdVar;
        this.c = list;
        this.d = messageCoreData;
        this.e = ekfwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((crfn) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[MOVE, CHECK_CAST, IGET, INVOKE]}, finally: {[MOVE, CHECK_CAST, IGET, INVOKE, SGET, INVOKE, CONST_STR, MOVE, CONST_STR, MOVE, CONST_STR, CONST, MOVE, MOVE, MOVE, INVOKE, SGET, INVOKE, IGET, CHECK_CAST, INVOKE, IPUT, CONSTRUCTOR, IF] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:419:0x0989 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:429:0x0997 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:456:0x01e0 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:524:0x034f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:532:0x02fc */
    /* JADX DEBUG: Type inference failed for r0v112. Raw type applied. Possible types: E */
    /* JADX DEBUG: Type inference failed for r0v36. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r12v0. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r13v46. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r15v1. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r1v14. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r1v22. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r1v28. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r1v33. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r1v36. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r1v39. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r1v43. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r1v45. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r24v1. Raw type applied. Possible types: E */
    /* JADX DEBUG: Type inference failed for r26v17. Raw type applied. Possible types: E */
    /* JADX DEBUG: Type inference failed for r2v78. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r2v89. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r2v9. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r3v3. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r3v77. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r4v32. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r4v9. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r5v4. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r6v15. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r6v18. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r6v22. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r9v45. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x037c A[Catch: all -> 0x037f, TRY_ENTER, TRY_LEAVE, TryCatch #18 {all -> 0x037f, blocks: (B:116:0x02ac, B:118:0x02b3, B:120:0x02bf, B:122:0x02d0, B:124:0x02ea, B:125:0x02f3, B:117:0x02b1, B:130:0x0305, B:137:0x034f, B:131:0x031c, B:135:0x032b, B:136:0x0343, B:138:0x035e, B:146:0x037c, B:152:0x038e, B:156:0x0396, B:158:0x039f, B:159:0x03a1, B:161:0x03af, B:200:0x0458, B:162:0x03b3, B:163:0x03b7, B:165:0x03bd, B:166:0x03ca, B:168:0x03d0, B:170:0x03d8, B:172:0x03dc, B:173:0x03de, B:175:0x03e6, B:176:0x03e8, B:178:0x03ee, B:179:0x03f2, B:181:0x03f9, B:183:0x0407, B:186:0x040e, B:188:0x0422, B:189:0x0426, B:191:0x042c, B:192:0x0431, B:194:0x0441, B:195:0x0446), top: B:477:0x02ac }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x038e A[Catch: all -> 0x037f, TRY_ENTER, TryCatch #18 {all -> 0x037f, blocks: (B:116:0x02ac, B:118:0x02b3, B:120:0x02bf, B:122:0x02d0, B:124:0x02ea, B:125:0x02f3, B:117:0x02b1, B:130:0x0305, B:137:0x034f, B:131:0x031c, B:135:0x032b, B:136:0x0343, B:138:0x035e, B:146:0x037c, B:152:0x038e, B:156:0x0396, B:158:0x039f, B:159:0x03a1, B:161:0x03af, B:200:0x0458, B:162:0x03b3, B:163:0x03b7, B:165:0x03bd, B:166:0x03ca, B:168:0x03d0, B:170:0x03d8, B:172:0x03dc, B:173:0x03de, B:175:0x03e6, B:176:0x03e8, B:178:0x03ee, B:179:0x03f2, B:181:0x03f9, B:183:0x0407, B:186:0x040e, B:188:0x0422, B:189:0x0426, B:191:0x042c, B:192:0x0431, B:194:0x0441, B:195:0x0446), top: B:477:0x02ac }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0392 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0458 A[Catch: all -> 0x037f, TRY_ENTER, TRY_LEAVE, TryCatch #18 {all -> 0x037f, blocks: (B:116:0x02ac, B:118:0x02b3, B:120:0x02bf, B:122:0x02d0, B:124:0x02ea, B:125:0x02f3, B:117:0x02b1, B:130:0x0305, B:137:0x034f, B:131:0x031c, B:135:0x032b, B:136:0x0343, B:138:0x035e, B:146:0x037c, B:152:0x038e, B:156:0x0396, B:158:0x039f, B:159:0x03a1, B:161:0x03af, B:200:0x0458, B:162:0x03b3, B:163:0x03b7, B:165:0x03bd, B:166:0x03ca, B:168:0x03d0, B:170:0x03d8, B:172:0x03dc, B:173:0x03de, B:175:0x03e6, B:176:0x03e8, B:178:0x03ee, B:179:0x03f2, B:181:0x03f9, B:183:0x0407, B:186:0x040e, B:188:0x0422, B:189:0x0426, B:191:0x042c, B:192:0x0431, B:194:0x0441, B:195:0x0446), top: B:477:0x02ac }] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0485 A[Catch: all -> 0x087b, TryCatch #14 {all -> 0x087b, blocks: (B:202:0x0475, B:204:0x0485, B:205:0x0487, B:207:0x048d, B:210:0x0495, B:211:0x04ba, B:213:0x04c0, B:215:0x04d2, B:217:0x04d8, B:218:0x04ed, B:220:0x04f3), top: B:469:0x0475 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057 A[Catch: Exception -> 0x09eb, PHI: r2 r5
      0x0057: PHI (r2v91 ezcy) = (r2v3 ezcy), (r2v94 ezcy) binds: [B:10:0x001f, B:20:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x0057: PHI (r5v15 java.lang.Object) = (r5v0 java.lang.Object), (r5v19 java.lang.Object) binds: [B:10:0x001f, B:20:0x0055] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {Exception -> 0x09eb, blocks: (B:436:0x09db, B:441:0x09e6, B:442:0x09e9, B:21:0x0057, B:19:0x0047, B:16:0x0035), top: B:454:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0077 A[Catch: all -> 0x09e3, TRY_LEAVE, TryCatch #3 {all -> 0x09e3, blocks: (B:24:0x0071, B:26:0x0077), top: B:452:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x05b4 A[Catch: all -> 0x0879, TryCatch #12 {all -> 0x0879, blocks: (B:225:0x0502, B:227:0x0506, B:228:0x0508, B:230:0x050c, B:231:0x050e, B:233:0x0516, B:235:0x051a, B:237:0x051e, B:239:0x0522, B:240:0x0524, B:243:0x052e, B:245:0x0532, B:247:0x053a, B:248:0x053c, B:252:0x0546, B:254:0x054b, B:256:0x054f, B:257:0x0551, B:259:0x0555, B:261:0x055a, B:263:0x055e, B:264:0x0560, B:266:0x0564, B:267:0x0566, B:269:0x0570, B:272:0x057f, B:274:0x058d, B:275:0x0597, B:276:0x05b4, B:281:0x05c6, B:282:0x05d2, B:284:0x05d8, B:285:0x05e2, B:287:0x05ea, B:288:0x05fc, B:290:0x0602, B:292:0x0610, B:293:0x0614, B:295:0x0626, B:297:0x062d, B:298:0x0636, B:300:0x063c, B:302:0x064c, B:304:0x0650, B:305:0x0652, B:307:0x0661, B:308:0x0667, B:309:0x066b, B:311:0x0671, B:313:0x0694, B:315:0x069a, B:316:0x069d, B:318:0x06b1, B:320:0x06b9, B:325:0x06c9, B:330:0x06d4, B:335:0x06df, B:341:0x06eb, B:343:0x0707, B:345:0x070e, B:348:0x0717, B:344:0x070c, B:350:0x0720, B:352:0x0728, B:365:0x077d, B:369:0x07ac, B:370:0x07b4, B:372:0x07ba, B:374:0x07ce, B:375:0x07d0, B:377:0x07e6, B:378:0x07e8, B:380:0x07f0, B:382:0x0815, B:383:0x083c, B:385:0x084b, B:386:0x0851, B:388:0x0862, B:366:0x078d, B:368:0x079d, B:354:0x072f, B:355:0x0738, B:357:0x073e, B:359:0x074e, B:361:0x0762, B:294:0x0619), top: B:466:0x0502 }] */
    /* JADX WARN: Removed duplicated region for block: B:349:0x071f  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0728 A[Catch: all -> 0x0879, TryCatch #12 {all -> 0x0879, blocks: (B:225:0x0502, B:227:0x0506, B:228:0x0508, B:230:0x050c, B:231:0x050e, B:233:0x0516, B:235:0x051a, B:237:0x051e, B:239:0x0522, B:240:0x0524, B:243:0x052e, B:245:0x0532, B:247:0x053a, B:248:0x053c, B:252:0x0546, B:254:0x054b, B:256:0x054f, B:257:0x0551, B:259:0x0555, B:261:0x055a, B:263:0x055e, B:264:0x0560, B:266:0x0564, B:267:0x0566, B:269:0x0570, B:272:0x057f, B:274:0x058d, B:275:0x0597, B:276:0x05b4, B:281:0x05c6, B:282:0x05d2, B:284:0x05d8, B:285:0x05e2, B:287:0x05ea, B:288:0x05fc, B:290:0x0602, B:292:0x0610, B:293:0x0614, B:295:0x0626, B:297:0x062d, B:298:0x0636, B:300:0x063c, B:302:0x064c, B:304:0x0650, B:305:0x0652, B:307:0x0661, B:308:0x0667, B:309:0x066b, B:311:0x0671, B:313:0x0694, B:315:0x069a, B:316:0x069d, B:318:0x06b1, B:320:0x06b9, B:325:0x06c9, B:330:0x06d4, B:335:0x06df, B:341:0x06eb, B:343:0x0707, B:345:0x070e, B:348:0x0717, B:344:0x070c, B:350:0x0720, B:352:0x0728, B:365:0x077d, B:369:0x07ac, B:370:0x07b4, B:372:0x07ba, B:374:0x07ce, B:375:0x07d0, B:377:0x07e6, B:378:0x07e8, B:380:0x07f0, B:382:0x0815, B:383:0x083c, B:385:0x084b, B:386:0x0851, B:388:0x0862, B:366:0x078d, B:368:0x079d, B:354:0x072f, B:355:0x0738, B:357:0x073e, B:359:0x074e, B:361:0x0762, B:294:0x0619), top: B:466:0x0502 }] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0775  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x077d A[Catch: all -> 0x0879, TryCatch #12 {all -> 0x0879, blocks: (B:225:0x0502, B:227:0x0506, B:228:0x0508, B:230:0x050c, B:231:0x050e, B:233:0x0516, B:235:0x051a, B:237:0x051e, B:239:0x0522, B:240:0x0524, B:243:0x052e, B:245:0x0532, B:247:0x053a, B:248:0x053c, B:252:0x0546, B:254:0x054b, B:256:0x054f, B:257:0x0551, B:259:0x0555, B:261:0x055a, B:263:0x055e, B:264:0x0560, B:266:0x0564, B:267:0x0566, B:269:0x0570, B:272:0x057f, B:274:0x058d, B:275:0x0597, B:276:0x05b4, B:281:0x05c6, B:282:0x05d2, B:284:0x05d8, B:285:0x05e2, B:287:0x05ea, B:288:0x05fc, B:290:0x0602, B:292:0x0610, B:293:0x0614, B:295:0x0626, B:297:0x062d, B:298:0x0636, B:300:0x063c, B:302:0x064c, B:304:0x0650, B:305:0x0652, B:307:0x0661, B:308:0x0667, B:309:0x066b, B:311:0x0671, B:313:0x0694, B:315:0x069a, B:316:0x069d, B:318:0x06b1, B:320:0x06b9, B:325:0x06c9, B:330:0x06d4, B:335:0x06df, B:341:0x06eb, B:343:0x0707, B:345:0x070e, B:348:0x0717, B:344:0x070c, B:350:0x0720, B:352:0x0728, B:365:0x077d, B:369:0x07ac, B:370:0x07b4, B:372:0x07ba, B:374:0x07ce, B:375:0x07d0, B:377:0x07e6, B:378:0x07e8, B:380:0x07f0, B:382:0x0815, B:383:0x083c, B:385:0x084b, B:386:0x0851, B:388:0x0862, B:366:0x078d, B:368:0x079d, B:354:0x072f, B:355:0x0738, B:357:0x073e, B:359:0x074e, B:361:0x0762, B:294:0x0619), top: B:466:0x0502 }] */
    /* JADX WARN: Removed duplicated region for block: B:366:0x078d A[Catch: all -> 0x0879, TryCatch #12 {all -> 0x0879, blocks: (B:225:0x0502, B:227:0x0506, B:228:0x0508, B:230:0x050c, B:231:0x050e, B:233:0x0516, B:235:0x051a, B:237:0x051e, B:239:0x0522, B:240:0x0524, B:243:0x052e, B:245:0x0532, B:247:0x053a, B:248:0x053c, B:252:0x0546, B:254:0x054b, B:256:0x054f, B:257:0x0551, B:259:0x0555, B:261:0x055a, B:263:0x055e, B:264:0x0560, B:266:0x0564, B:267:0x0566, B:269:0x0570, B:272:0x057f, B:274:0x058d, B:275:0x0597, B:276:0x05b4, B:281:0x05c6, B:282:0x05d2, B:284:0x05d8, B:285:0x05e2, B:287:0x05ea, B:288:0x05fc, B:290:0x0602, B:292:0x0610, B:293:0x0614, B:295:0x0626, B:297:0x062d, B:298:0x0636, B:300:0x063c, B:302:0x064c, B:304:0x0650, B:305:0x0652, B:307:0x0661, B:308:0x0667, B:309:0x066b, B:311:0x0671, B:313:0x0694, B:315:0x069a, B:316:0x069d, B:318:0x06b1, B:320:0x06b9, B:325:0x06c9, B:330:0x06d4, B:335:0x06df, B:341:0x06eb, B:343:0x0707, B:345:0x070e, B:348:0x0717, B:344:0x070c, B:350:0x0720, B:352:0x0728, B:365:0x077d, B:369:0x07ac, B:370:0x07b4, B:372:0x07ba, B:374:0x07ce, B:375:0x07d0, B:377:0x07e6, B:378:0x07e8, B:380:0x07f0, B:382:0x0815, B:383:0x083c, B:385:0x084b, B:386:0x0851, B:388:0x0862, B:366:0x078d, B:368:0x079d, B:354:0x072f, B:355:0x0738, B:357:0x073e, B:359:0x074e, B:361:0x0762, B:294:0x0619), top: B:466:0x0502 }] */
    /* JADX WARN: Removed duplicated region for block: B:372:0x07ba A[Catch: all -> 0x0879, TryCatch #12 {all -> 0x0879, blocks: (B:225:0x0502, B:227:0x0506, B:228:0x0508, B:230:0x050c, B:231:0x050e, B:233:0x0516, B:235:0x051a, B:237:0x051e, B:239:0x0522, B:240:0x0524, B:243:0x052e, B:245:0x0532, B:247:0x053a, B:248:0x053c, B:252:0x0546, B:254:0x054b, B:256:0x054f, B:257:0x0551, B:259:0x0555, B:261:0x055a, B:263:0x055e, B:264:0x0560, B:266:0x0564, B:267:0x0566, B:269:0x0570, B:272:0x057f, B:274:0x058d, B:275:0x0597, B:276:0x05b4, B:281:0x05c6, B:282:0x05d2, B:284:0x05d8, B:285:0x05e2, B:287:0x05ea, B:288:0x05fc, B:290:0x0602, B:292:0x0610, B:293:0x0614, B:295:0x0626, B:297:0x062d, B:298:0x0636, B:300:0x063c, B:302:0x064c, B:304:0x0650, B:305:0x0652, B:307:0x0661, B:308:0x0667, B:309:0x066b, B:311:0x0671, B:313:0x0694, B:315:0x069a, B:316:0x069d, B:318:0x06b1, B:320:0x06b9, B:325:0x06c9, B:330:0x06d4, B:335:0x06df, B:341:0x06eb, B:343:0x0707, B:345:0x070e, B:348:0x0717, B:344:0x070c, B:350:0x0720, B:352:0x0728, B:365:0x077d, B:369:0x07ac, B:370:0x07b4, B:372:0x07ba, B:374:0x07ce, B:375:0x07d0, B:377:0x07e6, B:378:0x07e8, B:380:0x07f0, B:382:0x0815, B:383:0x083c, B:385:0x084b, B:386:0x0851, B:388:0x0862, B:366:0x078d, B:368:0x079d, B:354:0x072f, B:355:0x0738, B:357:0x073e, B:359:0x074e, B:361:0x0762, B:294:0x0619), top: B:466:0x0502 }] */
    /* JADX WARN: Removed duplicated region for block: B:385:0x084b A[Catch: all -> 0x0879, TryCatch #12 {all -> 0x0879, blocks: (B:225:0x0502, B:227:0x0506, B:228:0x0508, B:230:0x050c, B:231:0x050e, B:233:0x0516, B:235:0x051a, B:237:0x051e, B:239:0x0522, B:240:0x0524, B:243:0x052e, B:245:0x0532, B:247:0x053a, B:248:0x053c, B:252:0x0546, B:254:0x054b, B:256:0x054f, B:257:0x0551, B:259:0x0555, B:261:0x055a, B:263:0x055e, B:264:0x0560, B:266:0x0564, B:267:0x0566, B:269:0x0570, B:272:0x057f, B:274:0x058d, B:275:0x0597, B:276:0x05b4, B:281:0x05c6, B:282:0x05d2, B:284:0x05d8, B:285:0x05e2, B:287:0x05ea, B:288:0x05fc, B:290:0x0602, B:292:0x0610, B:293:0x0614, B:295:0x0626, B:297:0x062d, B:298:0x0636, B:300:0x063c, B:302:0x064c, B:304:0x0650, B:305:0x0652, B:307:0x0661, B:308:0x0667, B:309:0x066b, B:311:0x0671, B:313:0x0694, B:315:0x069a, B:316:0x069d, B:318:0x06b1, B:320:0x06b9, B:325:0x06c9, B:330:0x06d4, B:335:0x06df, B:341:0x06eb, B:343:0x0707, B:345:0x070e, B:348:0x0717, B:344:0x070c, B:350:0x0720, B:352:0x0728, B:365:0x077d, B:369:0x07ac, B:370:0x07b4, B:372:0x07ba, B:374:0x07ce, B:375:0x07d0, B:377:0x07e6, B:378:0x07e8, B:380:0x07f0, B:382:0x0815, B:383:0x083c, B:385:0x084b, B:386:0x0851, B:388:0x0862, B:366:0x078d, B:368:0x079d, B:354:0x072f, B:355:0x0738, B:357:0x073e, B:359:0x074e, B:361:0x0762, B:294:0x0619), top: B:466:0x0502 }] */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0862 A[Catch: all -> 0x0879, TRY_LEAVE, TryCatch #12 {all -> 0x0879, blocks: (B:225:0x0502, B:227:0x0506, B:228:0x0508, B:230:0x050c, B:231:0x050e, B:233:0x0516, B:235:0x051a, B:237:0x051e, B:239:0x0522, B:240:0x0524, B:243:0x052e, B:245:0x0532, B:247:0x053a, B:248:0x053c, B:252:0x0546, B:254:0x054b, B:256:0x054f, B:257:0x0551, B:259:0x0555, B:261:0x055a, B:263:0x055e, B:264:0x0560, B:266:0x0564, B:267:0x0566, B:269:0x0570, B:272:0x057f, B:274:0x058d, B:275:0x0597, B:276:0x05b4, B:281:0x05c6, B:282:0x05d2, B:284:0x05d8, B:285:0x05e2, B:287:0x05ea, B:288:0x05fc, B:290:0x0602, B:292:0x0610, B:293:0x0614, B:295:0x0626, B:297:0x062d, B:298:0x0636, B:300:0x063c, B:302:0x064c, B:304:0x0650, B:305:0x0652, B:307:0x0661, B:308:0x0667, B:309:0x066b, B:311:0x0671, B:313:0x0694, B:315:0x069a, B:316:0x069d, B:318:0x06b1, B:320:0x06b9, B:325:0x06c9, B:330:0x06d4, B:335:0x06df, B:341:0x06eb, B:343:0x0707, B:345:0x070e, B:348:0x0717, B:344:0x070c, B:350:0x0720, B:352:0x0728, B:365:0x077d, B:369:0x07ac, B:370:0x07b4, B:372:0x07ba, B:374:0x07ce, B:375:0x07d0, B:377:0x07e6, B:378:0x07e8, B:380:0x07f0, B:382:0x0815, B:383:0x083c, B:385:0x084b, B:386:0x0851, B:388:0x0862, B:366:0x078d, B:368:0x079d, B:354:0x072f, B:355:0x0738, B:357:0x073e, B:359:0x074e, B:361:0x0762, B:294:0x0619), top: B:466:0x0502 }] */
    /* JADX WARN: Removed duplicated region for block: B:397:0x088b A[Catch: all -> 0x0989, TryCatch #7 {all -> 0x0989, blocks: (B:395:0x0880, B:397:0x088b, B:398:0x08b5, B:399:0x08ba, B:389:0x0871, B:401:0x08bc, B:403:0x08cb, B:404:0x08f5, B:405:0x08fa, B:409:0x08ff, B:411:0x0912, B:412:0x093b, B:413:0x0940, B:414:0x0941, B:201:0x0467, B:49:0x00e9), top: B:458:0x00ca, inners: #15, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x08b5 A[Catch: all -> 0x0989, TryCatch #7 {all -> 0x0989, blocks: (B:395:0x0880, B:397:0x088b, B:398:0x08b5, B:399:0x08ba, B:389:0x0871, B:401:0x08bc, B:403:0x08cb, B:404:0x08f5, B:405:0x08fa, B:409:0x08ff, B:411:0x0912, B:412:0x093b, B:413:0x0940, B:414:0x0941, B:201:0x0467, B:49:0x00e9), top: B:458:0x00ca, inners: #15, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:435:0x09ab A[Catch: all -> 0x09e1, TRY_LEAVE, TryCatch #0 {all -> 0x09e1, blocks: (B:417:0x0979, B:433:0x099e, B:434:0x09aa, B:435:0x09ab), top: B:448:0x0075 }] */
    /* JADX WARN: Type inference failed for: r25v0, types: [feav] */
    /* JADX WARN: Type inference failed for: r25v11 */
    /* JADX WARN: Type inference failed for: r25v17 */
    /* JADX WARN: Type inference failed for: r25v18 */
    /* JADX WARN: Type inference failed for: r25v19 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3, types: [feav] */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9 */
    /* JADX WARN: Type inference failed for: r26v20, types: [int] */
    /* JADX WARN: Type inference failed for: r3v43, types: [int] */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v47 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objD;
        ezcy ezcyVar;
        Object objG;
        Object obj2;
        ezcy ezcyVar2;
        Object obj3;
        ?? r25;
        ?? r252;
        ezda ezdaVar;
        aioz aiozVar;
        aioz aiozVar2;
        Throwable th;
        ezcz ezczVar;
        aioz aiozVar3;
        Object obj4;
        List<ezgi> listG;
        Object obj5;
        Object obj6;
        Iterator it;
        Object obj7;
        ekgb ekgbVarR;
        boolean z;
        boolean z2;
        aioz aiozVar4;
        ezgk ezgkVar;
        ejji ejjiVar;
        ejkh ejkhVar;
        List listG2;
        boolean zIsEmpty;
        boolean z3;
        ejjx ejjxVar;
        List arrayList;
        ArrayList arrayList2;
        int i;
        evtg evtgVar;
        ekhx ekhxVarO;
        Iterator it2;
        IllegalStateException illegalStateException;
        ekgb ekgbVar;
        Locale locale;
        ArrayList arrayList3;
        feav feavVar;
        crfn crfnVar = this;
        fcyl fcylVar = fcyl.a;
        int i2 = crfnVar.a;
        if (i2 == 0) {
            fctl.b(obj);
            try {
                crgd crgdVar = crfnVar.b;
                List list = crfnVar.c;
                MessageCoreData messageCoreData = crfnVar.d;
                ekfw ekfwVar = crfnVar.e;
                crfnVar.a = 1;
                objD = crgdVar.d(list, messageCoreData, ekfwVar, crfnVar);
                if (objD != fcylVar) {
                    ezcyVar = (ezcy) objD;
                    crgd crgdVar2 = crfnVar.b;
                    ekfw ekfwVar2 = crfnVar.e;
                    crfnVar.h = ezcyVar;
                    crfnVar.a = 2;
                    objG = crgdVar2.g(ekfwVar2, crfnVar);
                    if (objG != fcylVar) {
                    }
                }
                return fcylVar;
            } catch (Exception e) {
                e = e;
                crfnVar = this;
                crgd crgdVar3 = crfnVar.b;
                cqbd cqbdVarE = crgdVar3.n.e();
                cqbdVarE.I("Problem calling on device models.");
                cqbdVarE.s(e);
                crgdVar3.j(e);
                ezcz ezczVar2 = (ezcz) ezda.a.createBuilder();
                ezac ezacVar = ezac.SMART_REPLY_LIB_NOT_AVAILABLE;
                ezczVar2.copyOnWrite();
                ((ezda) ezczVar2.instance).f = ezacVar.a();
                evsn evsnVarBuild = ezczVar2.build();
                evsnVarBuild.getClass();
                return (ezda) evsnVarBuild;
            }
        }
        try {
            if (i2 == 1) {
                fctl.b(obj);
                objD = obj;
                ezcyVar = (ezcy) objD;
                crgd crgdVar22 = crfnVar.b;
                ekfw ekfwVar22 = crfnVar.e;
                crfnVar.h = ezcyVar;
                crfnVar.a = 2;
                objG = crgdVar22.g(ekfwVar22, crfnVar);
                if (objG != fcylVar) {
                    ejkp ejkpVar = (ejkp) objG;
                    feavVar = crfnVar.b.s;
                    crfnVar.h = ezcyVar;
                    crfnVar.f = ejkpVar;
                    crfnVar.g = feavVar;
                    crfnVar.a = 3;
                    if (feavVar.b(crfnVar) != fcylVar) {
                    }
                }
                return fcylVar;
            }
            if (i2 == 2) {
                ezcyVar = (ezcy) crfnVar.h;
                fctl.b(obj);
                objG = obj;
                ejkp ejkpVar2 = (ejkp) objG;
                feavVar = crfnVar.b.s;
                crfnVar.h = ezcyVar;
                crfnVar.f = ejkpVar2;
                crfnVar.g = feavVar;
                crfnVar.a = 3;
                if (feavVar.b(crfnVar) != fcylVar) {
                    ezcyVar2 = ezcyVar;
                    obj2 = ejkpVar2;
                    obj3 = feavVar;
                    crgd crgdVar4 = crfnVar.b;
                    ekfw ekfwVar3 = crfnVar.e;
                    if (obj2 == null) {
                    }
                    r252.d();
                    return ezdaVar;
                }
                return fcylVar;
            }
            Object obj8 = crfnVar.g;
            obj2 = crfnVar.f;
            ezcyVar2 = (ezcy) crfnVar.h;
            fctl.b(obj);
            obj3 = obj8;
            try {
                crgd crgdVar42 = crfnVar.b;
                ekfw ekfwVar32 = crfnVar.e;
                try {
                    if (obj2 == null) {
                        aioz aiozVarA = ((aioy) crgdVar42.g.b()).a();
                        try {
                            try {
                                eieu eieuVarH = eiiy.h("SmartSuggestionRequesterImpl#getSuggestions");
                                try {
                                    ezczVar = (ezcz) ezda.a.createBuilder();
                                    if (ezcyVar2 != null) {
                                        try {
                                            String str = ezcyVar2.i;
                                            ezczVar.copyOnWrite();
                                            ezda ezdaVar2 = (ezda) ezczVar.instance;
                                            str.getClass();
                                            ezdaVar2.d = str;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            aiozVar = aiozVarA;
                                            try {
                                                throw th;
                                            } catch (Throwable th3) {
                                                fczl.a(eieuVarH, th);
                                                throw th3;
                                            }
                                        }
                                    }
                                    ezczVar.copyOnWrite();
                                    ezda ezdaVar3 = (ezda) ezczVar.instance;
                                    evsx evsxVar = ezdaVar3.c;
                                    if (!evsxVar.c()) {
                                        ezdaVar3.c = evsn.mutableCopy(evsxVar);
                                    }
                                    ezdaVar3.c.h(20641280);
                                    try {
                                    } catch (Throwable th4) {
                                        th = th4;
                                        th = th;
                                        aiozVar = aiozVar2;
                                        throw th;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                                if (ezcyVar2 == null) {
                                    r252 = obj3;
                                    aiozVar3 = aiozVarA;
                                    ((ekrd) ((ekrd) ejkp.a.g()).h("com/google/chat/smartmessaging/smartreply/android/SmartReplyLib", "getSuggestions", 253, "SmartReplyLib.java")).q("request or config was null, or message list was empty.");
                                    ezac ezacVar2 = ezac.INVALID_INPUT;
                                    ezczVar.copyOnWrite();
                                    ((ezda) ezczVar.instance).f = ezacVar2.a();
                                    ezdaVar = (ezda) ezczVar.build();
                                    fczl.a(eieuVarH, null);
                                    ekfwVar32.h(crgd.k(6, aiozVar3.a()));
                                    ezdaVar.getClass();
                                } else {
                                    ezdx ezdxVar = ezcyVar2.f;
                                    if (ezdxVar == null) {
                                        ezdxVar = ezdx.a;
                                    }
                                    if (ezdxVar.b.isEmpty()) {
                                        r252 = obj3;
                                        aiozVar3 = aiozVarA;
                                        ((ekrd) ((ekrd) ejkp.a.g()).h("com/google/chat/smartmessaging/smartreply/android/SmartReplyLib", "getSuggestions", 253, "SmartReplyLib.java")).q("request or config was null, or message list was empty.");
                                        ezac ezacVar22 = ezac.INVALID_INPUT;
                                        ezczVar.copyOnWrite();
                                        ((ezda) ezczVar.instance).f = ezacVar22.a();
                                        ezdaVar = (ezda) ezczVar.build();
                                        fczl.a(eieuVarH, null);
                                        ekfwVar32.h(crgd.k(6, aiozVar3.a()));
                                        ezdaVar.getClass();
                                    } else {
                                        ejjv ejjvVar = ((ejkp) obj2).c;
                                        boolean z4 = ejjvVar.h;
                                        ejib ejibVar = ejjvVar.c;
                                        if (ejibVar == null) {
                                            ejibVar = ejib.a;
                                        }
                                        try {
                                            Locale localeA = ((ejkp) obj2).e.a(ezcyVar2, ejibVar);
                                            String language = localeA.getLanguage();
                                            ezczVar.copyOnWrite();
                                            ezda ezdaVar4 = (ezda) ezczVar.instance;
                                            language.getClass();
                                            ezdaVar4.e = language;
                                            evtg evtgVar2 = ejibVar.d;
                                            if ((!evtgVar2.isEmpty() || localeA.getLanguage().equals("en")) && (evtgVar2.isEmpty() || evtgVar2.contains(localeA.getLanguage()) || evtgVar2.contains(localeA.toLanguageTag()))) {
                                                ArrayList arrayList4 = new ArrayList();
                                                ekgb ekgbVar2 = ((ejkp) obj2).g;
                                                int i3 = ((ekoe) ekgbVar2).c;
                                                boolean z5 = true;
                                                int i4 = 0;
                                                while (i4 < i3) {
                                                    try {
                                                        arrayList4.addAll(((ejop) ekgbVar2.get(i4)).a(ezcyVar2, localeA));
                                                        locale = localeA;
                                                        arrayList3 = arrayList4;
                                                        ekgbVar = ekgbVar2;
                                                    } finally {
                                                        if (!z4) {
                                                            i4++;
                                                            arrayList4 = arrayList3;
                                                            localeA = locale;
                                                            ekgbVar2 = ekgbVar;
                                                        }
                                                    }
                                                    i4++;
                                                    arrayList4 = arrayList3;
                                                    localeA = locale;
                                                    ekgbVar2 = ekgbVar;
                                                }
                                                ArrayList arrayList5 = arrayList4;
                                                ekhx ekhxVar = ((ejkp) obj2).h;
                                                if (ejkw.a(arrayList5, ekhxVar) == 0) {
                                                    ezac ezacVar3 = ezac.NO_CONFIDENT_SUGGESTIONS_FROM_MODEL;
                                                    ezczVar.copyOnWrite();
                                                    ((ezda) ezczVar.instance).f = ezacVar3.a();
                                                }
                                                if (((ejkp) obj2).d.isPresent()) {
                                                    try {
                                                        Object obj9 = ((ejkp) obj2).d.get();
                                                        ((ejkq) obj9).e = 0;
                                                        if (((ejkq) obj9).d) {
                                                            obj4 = obj2;
                                                            r252 = obj3;
                                                            listG = arrayList5;
                                                            try {
                                                                ejjv ejjvVar2 = ((ejkp) obj4).c;
                                                                ejjiVar = ejjvVar2.i;
                                                                if (ejjiVar == null) {
                                                                    ejjiVar = ejji.b;
                                                                }
                                                                evsz evszVar = new evsz(ejjiVar.f, ejji.a);
                                                                ejkhVar = ejjvVar2.e;
                                                                if (ejkhVar == null) {
                                                                    ejkhVar = ejkh.a;
                                                                }
                                                                if (listG == null || ejkhVar == null) {
                                                                    listG2 = listG;
                                                                } else {
                                                                    ArrayList arrayList6 = new ArrayList();
                                                                    ezdx ezdxVar2 = ezcyVar2.f;
                                                                    if (ezdxVar2 == null) {
                                                                        ezdxVar2 = ezdx.a;
                                                                    }
                                                                    evtg<ezdv> evtgVar3 = ezdxVar2.b;
                                                                    if (((ezdv) ekis.j(evtgVar3)).b == 34) {
                                                                        listG2 = ekoe.a;
                                                                    } else {
                                                                        for (ezdv ezdvVar : evtgVar3) {
                                                                            evsz evszVar2 = evszVar;
                                                                            arrayList6.add(ezdvVar.b == 30 ? (String) ezdvVar.c : "");
                                                                            evszVar = evszVar2;
                                                                        }
                                                                        boolean zC = ejkr.c(arrayList6, ejkhVar);
                                                                        ekfw ekfwVar4 = new ekfw();
                                                                        for (ezgi ezgiVar : listG) {
                                                                            if (zC) {
                                                                                ezgg ezggVar = ezgiVar.e;
                                                                                if (ezggVar == null) {
                                                                                    ezggVar = ezgg.b;
                                                                                }
                                                                                ezan ezanVarB = ezan.b(ezggVar.l);
                                                                                if (ezanVarB == null) {
                                                                                    ezanVarB = ezan.UNRECOGNIZED;
                                                                                }
                                                                                if (evszVar.contains(ezanVarB)) {
                                                                                    ekfwVar4.h(ezgiVar);
                                                                                }
                                                                            } else {
                                                                                int i5 = ezgiVar.c;
                                                                                evsz evszVar3 = evszVar;
                                                                                if (i5 == 2) {
                                                                                    if (!ejkr.a(((ezgk) ezgiVar.d).c, ejkhVar.b)) {
                                                                                        ekfwVar4.h(ezgiVar);
                                                                                    }
                                                                                } else if (i5 == 7) {
                                                                                    ezbj ezbjVar = (ezbj) ezgiVar.d;
                                                                                    if (!ejkr.b(ekgb.s(ezbjVar.b, ezbjVar.c), ejkhVar.e)) {
                                                                                        ekfwVar4.h(ezgiVar);
                                                                                    }
                                                                                } else {
                                                                                    ekfwVar4.h(ezgiVar);
                                                                                }
                                                                                evszVar = evszVar3;
                                                                            }
                                                                        }
                                                                        listG2 = ekfwVar4.g();
                                                                    }
                                                                }
                                                                if (ejkw.a(listG2, ekhxVar) < ejkw.a(listG, ekhxVar)) {
                                                                    ezac ezacVar4 = ezac.FILTERED_BY_STOPLIST;
                                                                    ezczVar.copyOnWrite();
                                                                    ((ezda) ezczVar.instance).f = ezacVar4.a();
                                                                }
                                                                try {
                                                                    zIsEmpty = ((ejkp) obj4).f.a(ezcyVar2).isEmpty();
                                                                    try {
                                                                        ejpb ejpbVar = ((ejkp) obj4).b;
                                                                        ejjxVar = ((ejkp) obj4).c.k;
                                                                        if (ejjxVar == null) {
                                                                            ejjxVar = ejjx.a;
                                                                        }
                                                                        boolean z6 = ejjxVar.d;
                                                                        if (listG2 != null || listG2.isEmpty()) {
                                                                            aiozVar3 = aiozVarA;
                                                                            z3 = z4;
                                                                            arrayList = listG2;
                                                                        } else {
                                                                            List<ezgi> list2 = (List) Collection.EL.stream(listG2).filter(new Predicate() { // from class: ejpa
                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                public final /* synthetic */ Predicate and(Predicate predicate) {
                                                                                    return Predicate$CC.$default$and(this, predicate);
                                                                                }

                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                @Override // java.util.function.Predicate
                                                                                /* renamed from: negate */
                                                                                public final /* synthetic */ Predicate mo538negate() {
                                                                                    return Predicate$CC.$default$negate(this);
                                                                                }

                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                public final /* synthetic */ Predicate or(Predicate predicate) {
                                                                                    return Predicate$CC.$default$or(this, predicate);
                                                                                }

                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                @Override // java.util.function.Predicate
                                                                                public final boolean test(Object obj10) {
                                                                                    ezgi ezgiVar2 = (ezgi) obj10;
                                                                                    if (ezgiVar2.c != 2 || !((ezgk) ezgiVar2.d).c.isEmpty()) {
                                                                                        return true;
                                                                                    }
                                                                                    ekrd ekrdVar = (ekrd) ((ekrd) ejpb.a.j()).h("com/google/chat/smartmessaging/smartreply/android/rerank/Reranker", "isValidSuggestion", 218, "Reranker.java");
                                                                                    ezgg ezggVar2 = ezgiVar2.e;
                                                                                    if (ezggVar2 == null) {
                                                                                        ezggVar2 = ezgg.b;
                                                                                    }
                                                                                    ezal ezalVarB = ezal.b(ezggVar2.g);
                                                                                    if (ezalVarB == null) {
                                                                                        ezalVarB = ezal.UNRECOGNIZED;
                                                                                    }
                                                                                    ekrdVar.r("Found empty text suggestion from source: %d", ezalVarB.a());
                                                                                    return false;
                                                                                }
                                                                            }).collect(Collectors.toList());
                                                                            ArrayList arrayList7 = new ArrayList();
                                                                            HashSet hashSet = new HashSet();
                                                                            for (ezgi ezgiVar2 : list2) {
                                                                                boolean z7 = z6;
                                                                                if (hashSet.add(ejoy.a(ezgiVar2))) {
                                                                                    arrayList7.add(ezgiVar2);
                                                                                }
                                                                                z6 = z7;
                                                                            }
                                                                            boolean z8 = z6;
                                                                            ArrayList arrayList8 = new ArrayList();
                                                                            TreeMap treeMap = new TreeMap();
                                                                            HashMap map = new HashMap();
                                                                            for (Iterator it3 = arrayList7.iterator(); it3.hasNext(); it3 = it2) {
                                                                                ezgi ezgiVar3 = (ezgi) it3.next();
                                                                                aiozVar3 = aiozVarA;
                                                                                try {
                                                                                    z3 = z4;
                                                                                    if (ezgiVar3.c == 7) {
                                                                                        try {
                                                                                            ezgg ezggVar2 = ezgiVar3.e;
                                                                                            if (ezggVar2 == null) {
                                                                                                ezggVar2 = ezgg.b;
                                                                                            }
                                                                                            ezgs ezgsVar = ezggVar2.j;
                                                                                            if (ezgsVar == null) {
                                                                                                ezgsVar = ezgs.a;
                                                                                            }
                                                                                            if (ezgsVar.d.isEmpty()) {
                                                                                                it2 = it3;
                                                                                                arrayList8.add(ezgiVar3);
                                                                                            } else {
                                                                                                ezgg ezggVar3 = ezgiVar3.e;
                                                                                                ezgs ezgsVar2 = (ezggVar3 == null ? ezgg.b : ezggVar3).j;
                                                                                                if (ezgsVar2 == null) {
                                                                                                    ezgsVar2 = ezgs.a;
                                                                                                }
                                                                                                if ((ezgsVar2.b & 1) != 0) {
                                                                                                    ezal ezalVarB = ezal.b((ezggVar3 == null ? ezgg.b : ezggVar3).g);
                                                                                                    if (ezalVarB == null) {
                                                                                                        ezalVarB = ezal.UNRECOGNIZED;
                                                                                                    }
                                                                                                    if (ezalVarB == ezal.STICKY_PROVIDER) {
                                                                                                        it2 = it3;
                                                                                                        arrayList8.add(ezgiVar3);
                                                                                                    } else {
                                                                                                        ezgs ezgsVar3 = (ezggVar3 == null ? ezgg.b : ezggVar3).j;
                                                                                                        if (ezgsVar3 == null) {
                                                                                                            ezgsVar3 = ezgs.a;
                                                                                                        }
                                                                                                        String str2 = ezgsVar3.d;
                                                                                                        ezgs ezgsVar4 = (ezggVar3 == null ? ezgg.b : ezggVar3).j;
                                                                                                        if (ezgsVar4 == null) {
                                                                                                            ezgsVar4 = ezgs.a;
                                                                                                        }
                                                                                                        ezex ezexVar = ezgsVar4.e;
                                                                                                        if (ezexVar == null) {
                                                                                                            ezexVar = ezex.a;
                                                                                                        }
                                                                                                        it2 = it3;
                                                                                                        long j = ezexVar.b;
                                                                                                        if (map.containsKey(str2) && j <= ((Long) map.get(str2)).longValue()) {
                                                                                                            if (j == ((Long) map.get(str2)).longValue()) {
                                                                                                                ((List) treeMap.get(str2)).add(ezgiVar3);
                                                                                                            }
                                                                                                        }
                                                                                                        treeMap.put(str2, new ArrayList(Arrays.asList(ezgiVar3)));
                                                                                                        map.put(str2, Long.valueOf(j));
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } catch (Throwable th6) {
                                                                                            th = th6;
                                                                                            ((ejkp) obj4).i.a(th);
                                                                                            if (!z3) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    aiozVarA = aiozVar3;
                                                                                    z4 = z3;
                                                                                } catch (Throwable th7) {
                                                                                    th = th7;
                                                                                    z3 = z4;
                                                                                    ((ejkp) obj4).i.a(th);
                                                                                    if (!z3) {
                                                                                        throw new IllegalStateException(th);
                                                                                    }
                                                                                    ((ekrd) ((ekrd) ((ekrd) ejkp.a.i()).g(th)).h("com/google/chat/smartmessaging/smartreply/android/SmartReplyLib", "getSuggestions", (char) 375, "SmartReplyLib.java")).q("failure in reranker");
                                                                                    ezac ezacVar5 = ezac.EXCEPTION_THROWN;
                                                                                    ezczVar.copyOnWrite();
                                                                                    ((ezda) ezczVar.instance).f = ezacVar5.a();
                                                                                    ezdaVar = (ezda) ezczVar.build();
                                                                                    fczl.a(eieuVarH, null);
                                                                                    ekfwVar32.h(crgd.k(6, aiozVar3.a()));
                                                                                    ezdaVar.getClass();
                                                                                    r252.d();
                                                                                    return ezdaVar;
                                                                                }
                                                                            }
                                                                            aiozVar3 = aiozVarA;
                                                                            z3 = z4;
                                                                            Iterator it4 = treeMap.values().iterator();
                                                                            while (it4.hasNext()) {
                                                                                arrayList8.addAll((List) it4.next());
                                                                            }
                                                                            List<ezgi> listA = ejpbVar.c.a(ezcyVar2, arrayList8);
                                                                            if (zIsEmpty) {
                                                                                ekhxVarO = ekhx.o(new evsz(ezcyVar2.k, ezcy.a));
                                                                            } else {
                                                                                evsz<ezan> evszVar4 = new evsz(ezcyVar2.k, ezcy.a);
                                                                                ekhv ekhvVar = new ekhv();
                                                                                for (ezan ezanVar : evszVar4) {
                                                                                    if (ejpbVar.b.contains(ezanVar)) {
                                                                                        ekhvVar.c(ezanVar);
                                                                                    }
                                                                                }
                                                                                ekhxVarO = ekhvVar.g();
                                                                            }
                                                                            arrayList = new ArrayList();
                                                                            if (z8) {
                                                                                HashMap map2 = new HashMap();
                                                                                Iterator it5 = listA.iterator();
                                                                                while (it5.hasNext()) {
                                                                                    ezgi ezgiVar4 = (ezgi) it5.next();
                                                                                    ezan ezanVarB2 = ejkw.b(ezgiVar4);
                                                                                    if (ekhxVarO.contains(ezanVarB2)) {
                                                                                        ezgg ezggVar4 = ezgiVar4.e;
                                                                                        if (ezggVar4 == null) {
                                                                                            ezggVar4 = ezgg.b;
                                                                                        }
                                                                                        List evszVar5 = new evsz(ezggVar4.h, ezgg.a);
                                                                                        if (evszVar5.isEmpty()) {
                                                                                            evszVar5 = ekgb.r(ezar.SUGGESTION_TAG_UNSPECIFIED);
                                                                                        }
                                                                                        Iterator it6 = evszVar5.iterator();
                                                                                        while (it6.hasNext()) {
                                                                                            ejwj ejwjVar = new ejwj(ezanVarB2, (ezar) it6.next());
                                                                                            Integer num = (Integer) Map.EL.getOrDefault(map2, ejwjVar, 0);
                                                                                            Iterator it7 = it5;
                                                                                            ezan ezanVar2 = ezanVarB2;
                                                                                            if (num.intValue() < ezcyVar2.h) {
                                                                                                if (!arrayList.contains(ezgiVar4)) {
                                                                                                    arrayList.add(ezgiVar4);
                                                                                                }
                                                                                                map2.put(ejwjVar, Integer.valueOf(num.intValue() + 1));
                                                                                            }
                                                                                            it5 = it7;
                                                                                            ezanVarB2 = ezanVar2;
                                                                                        }
                                                                                    } else {
                                                                                        Iterator it8 = it5;
                                                                                        if (ezgiVar4.c == 30) {
                                                                                            int i6 = ((ezea) ezgiVar4.d).b;
                                                                                            int iB = ezdz.b(i6);
                                                                                            if (iB == 0 || iB != 6) {
                                                                                                int iB2 = ezdz.b(i6);
                                                                                                if (iB2 == 0 || iB2 != 5) {
                                                                                                    int iB3 = ezdz.b(i6);
                                                                                                    if (iB3 == 0 || iB3 != 7) {
                                                                                                        int iB4 = ezdz.b(i6);
                                                                                                        if (iB4 != 0 && iB4 == 4) {
                                                                                                        }
                                                                                                        ekrd ekrdVar = (ekrd) ((ekrd) ejpb.a.j()).h("com/google/chat/smartmessaging/smartreply/android/rerank/Reranker", "rerank", 118, "Reranker.java");
                                                                                                        int iB5 = ezdz.b((ezgiVar4.c == 30 ? (ezea) ezgiVar4.d : ezea.a).b);
                                                                                                        if (iB5 == 0) {
                                                                                                            iB5 = 1;
                                                                                                        }
                                                                                                        ekrdVar.r("Found unexpected mb classification type: %s", ezdz.a(iB5));
                                                                                                    }
                                                                                                }
                                                                                                if (!arrayList.contains(ezgiVar4)) {
                                                                                                }
                                                                                            } else if (!arrayList.contains(ezgiVar4)) {
                                                                                                arrayList.add(ezgiVar4);
                                                                                            }
                                                                                        }
                                                                                        it5 = it8;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                HashMap map3 = new HashMap();
                                                                                for (ezgi ezgiVar5 : listA) {
                                                                                    ezan ezanVarB3 = ejkw.b(ezgiVar5);
                                                                                    if (ekhxVarO.contains(ezanVarB3)) {
                                                                                        Integer num2 = (Integer) Map.EL.getOrDefault(map3, ezanVarB3, 0);
                                                                                        if (num2.intValue() < ezcyVar2.h) {
                                                                                            arrayList.add(ezgiVar5);
                                                                                            map3.put(ezanVarB3, Integer.valueOf(num2.intValue() + 1));
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        if (true == zIsEmpty) {
                                                                            ezac ezacVar6 = ezac.IS_SENSITIVE;
                                                                            ezczVar.copyOnWrite();
                                                                            ((ezda) ezczVar.instance).f = ezacVar6.a();
                                                                        } else {
                                                                            ekhx ekhxVar2 = ((ejkp) obj4).h;
                                                                            if (ejkw.a(arrayList, ekhxVar2) < ejkw.a(listG2, ekhxVar2)) {
                                                                                ezac ezacVar7 = ezac.REMOVED_BY_RERANKER;
                                                                                ezczVar.copyOnWrite();
                                                                                ((ezda) ezczVar.instance).f = ezacVar7.a();
                                                                            }
                                                                        }
                                                                        arrayList2 = new ArrayList();
                                                                        String str3 = ezcyVar2.m;
                                                                        for (i = 0; i < arrayList.size(); i++) {
                                                                            ezgi ezgiVar6 = (ezgi) arrayList.get(i);
                                                                            ezgh ezghVar = (ezgh) ezgiVar6.toBuilder();
                                                                            ezgg ezggVar5 = ((ezgi) ezghVar.instance).e;
                                                                            if (ezggVar5 == null) {
                                                                                ezggVar5 = ezgg.b;
                                                                            }
                                                                            ezgf ezgfVar = (ezgf) ezggVar5.toBuilder();
                                                                            ezgfVar.copyOnWrite();
                                                                            ezgg ezggVar6 = (ezgg) ezgfVar.instance;
                                                                            str3.getClass();
                                                                            ezggVar6.q = str3;
                                                                            ezgg ezggVar7 = ezgiVar6.e;
                                                                            if (ezggVar7 == null) {
                                                                                ezggVar7 = ezgg.b;
                                                                            }
                                                                            if (ezggVar7.k.isEmpty()) {
                                                                                String str4 = String.format("%s-%04d", str3, Integer.valueOf(i));
                                                                                ezgfVar.copyOnWrite();
                                                                                ezgg ezggVar8 = (ezgg) ezgfVar.instance;
                                                                                str4.getClass();
                                                                                ezggVar8.k = str4;
                                                                            }
                                                                            ezghVar.copyOnWrite();
                                                                            ezgi ezgiVar7 = (ezgi) ezghVar.instance;
                                                                            ezgg ezggVar9 = (ezgg) ezgfVar.build();
                                                                            ezggVar9.getClass();
                                                                            ezgiVar7.e = ezggVar9;
                                                                            ezgiVar7.b |= 1;
                                                                            arrayList2.add((ezgi) ezghVar.build());
                                                                        }
                                                                        ezczVar.copyOnWrite();
                                                                        ezda ezdaVar5 = (ezda) ezczVar.instance;
                                                                        evtgVar = ezdaVar5.b;
                                                                        if (!evtgVar.c()) {
                                                                            ezdaVar5.b = evsn.mutableCopy(evtgVar);
                                                                        }
                                                                        evpz.addAll(arrayList2, ezdaVar5.b);
                                                                        if (ejkw.a(arrayList2, ((ejkp) obj4).h) > 0) {
                                                                            ezac ezacVar8 = ezac.NOT_REJECTED;
                                                                            ezczVar.copyOnWrite();
                                                                            ((ezda) ezczVar.instance).f = ezacVar8.a();
                                                                        }
                                                                        ezdaVar = (ezda) ezczVar.build();
                                                                    } catch (Throwable th8) {
                                                                        th = th8;
                                                                        aiozVar3 = aiozVarA;
                                                                    }
                                                                } catch (Throwable th9) {
                                                                    aiozVar3 = aiozVarA;
                                                                    ((ejkp) obj4).i.a(th9);
                                                                    if (z4) {
                                                                        throw new IllegalStateException(th9);
                                                                    }
                                                                    ((ekrd) ((ekrd) ((ekrd) ejkp.a.i()).g(th9)).h("com/google/chat/smartmessaging/smartreply/android/SmartReplyLib", "getSuggestions", (char) 340, "SmartReplyLib.java")).q("failure in sensitive classifier");
                                                                    ezac ezacVar9 = ezac.EXCEPTION_THROWN;
                                                                    ezczVar.copyOnWrite();
                                                                    ((ezda) ezczVar.instance).f = ezacVar9.a();
                                                                    ezdaVar = (ezda) ezczVar.build();
                                                                }
                                                            } catch (Throwable th10) {
                                                                th = th10;
                                                                aiozVar2 = aiozVarA;
                                                                th = th;
                                                                aiozVar = aiozVar2;
                                                                throw th;
                                                            }
                                                        } else {
                                                            ekfw ekfwVar5 = new ekfw();
                                                            Iterator it9 = arrayList5.iterator();
                                                            obj3 = obj3;
                                                            while (it9.hasNext()) {
                                                                ezgi ezgiVar8 = (ezgi) it9.next();
                                                                if (ezgiVar8.c == 2) {
                                                                    ekhv ekhvVar2 = new ekhv();
                                                                    obj5 = obj2;
                                                                    obj6 = obj9;
                                                                    if (((ejkq) obj9).b.s((ezgiVar8.c == 2 ? (ezgk) ezgiVar8.d : ezgk.a).c)) {
                                                                        ekgb ekgbVarA = ((ejkq) obj6).b.a((ezgiVar8.c == 2 ? (ezgk) ezgiVar8.d : ezgk.a).c);
                                                                        int size = ekgbVarA.size();
                                                                        it = it9;
                                                                        int i7 = 0;
                                                                        z2 = false;
                                                                        aioz aiozVar5 = aiozVar2;
                                                                        while (i7 < size) {
                                                                            ekgb ekgbVar3 = ekgbVarA;
                                                                            ejjq ejjqVar = (ejjq) ekgbVarA.get(i7);
                                                                            int i8 = size;
                                                                            ?? r26 = i7;
                                                                            if (((ejkq) obj6).a(ejjqVar.e)) {
                                                                                ekhvVar2.j(ejkq.b(ezgiVar8, ejkq.a, ejjqVar));
                                                                                z2 = z5;
                                                                            }
                                                                            i7 = r26 + 1;
                                                                            size = i8;
                                                                            ekgbVarA = ekgbVar3;
                                                                            aiozVar5 = r26;
                                                                        }
                                                                        z = z5;
                                                                        aiozVar4 = aiozVar5;
                                                                    } else {
                                                                        it = it9;
                                                                        z = false;
                                                                        z2 = false;
                                                                        aiozVar4 = aiozVar2;
                                                                    }
                                                                    ekqg ekqgVarListIterator = ((ejkq) obj6).c.x().listIterator();
                                                                    Object obj10 = obj3;
                                                                    aiozVar2 = aiozVar4;
                                                                    while (ekqgVarListIterator.hasNext()) {
                                                                        Pattern pattern = (Pattern) ekqgVarListIterator.next();
                                                                        ekqg ekqgVar = ekqgVarListIterator;
                                                                        Object obj11 = obj10;
                                                                        if (ezgiVar8.c == 2) {
                                                                            try {
                                                                                ezgkVar = (ezgk) ezgiVar8.d;
                                                                            } catch (Throwable th11) {
                                                                                th = th11;
                                                                                th = th;
                                                                                aiozVar = aiozVarA;
                                                                                throw th;
                                                                            }
                                                                        } else {
                                                                            ezgkVar = ezgk.a;
                                                                        }
                                                                        if (pattern.matcher(ezgkVar.c).matches()) {
                                                                            ekgb ekgbVarA2 = ((ejkq) obj6).c.a(pattern);
                                                                            ?? size2 = ekgbVarA2.size();
                                                                            int i9 = 0;
                                                                            aiozVar2 = aiozVar2;
                                                                            while (i9 < size2) {
                                                                                ekgb ekgbVar4 = ekgbVarA2;
                                                                                ejjq ejjqVar2 = (ejjq) ekgbVarA2.get(i9);
                                                                                aioz aiozVar6 = size2;
                                                                                int i10 = i9;
                                                                                if (((ejkq) obj6).a(ejjqVar2.e)) {
                                                                                    ekhvVar2.j(ejkq.b(ezgiVar8, pattern, ejjqVar2));
                                                                                    z2 = z5;
                                                                                }
                                                                                i9 = i10 + 1;
                                                                                size2 = aiozVar6;
                                                                                ekgbVarA2 = ekgbVar4;
                                                                                aiozVar2 = aiozVar6;
                                                                            }
                                                                            z = z5;
                                                                        }
                                                                        ekqgVarListIterator = ekqgVar;
                                                                        obj10 = obj11;
                                                                        aiozVar2 = aiozVar2;
                                                                    }
                                                                    obj7 = obj10;
                                                                    if (z2) {
                                                                        ((ejkq) obj6).e++;
                                                                        ekgbVarR = ekhvVar2.g().g();
                                                                    } else {
                                                                        ezgh ezghVar2 = (ezgh) ezgi.a.createBuilder(ezgiVar8);
                                                                        int i11 = z5 != z ? 5 : 4;
                                                                        ezghVar2.copyOnWrite();
                                                                        ((ezgi) ezghVar2.instance).f = ezaf.a(i11);
                                                                        ekgbVarR = ekgb.r((ezgi) ezghVar2.build());
                                                                    }
                                                                } else {
                                                                    obj5 = obj2;
                                                                    obj6 = obj9;
                                                                    it = it9;
                                                                    obj7 = obj3;
                                                                    ekgbVarR = ekgb.r(ezgiVar8);
                                                                }
                                                                ekfwVar5.j(ekgbVarR);
                                                                obj2 = obj5;
                                                                obj9 = obj6;
                                                                it9 = it;
                                                                obj3 = obj7;
                                                                z5 = true;
                                                            }
                                                            obj4 = obj2;
                                                            r252 = obj3;
                                                            listG = ekfwVar5.g();
                                                            ejjv ejjvVar22 = ((ejkp) obj4).c;
                                                            ejjiVar = ejjvVar22.i;
                                                            if (ejjiVar == null) {
                                                            }
                                                            evsz evszVar6 = new evsz(ejjiVar.f, ejji.a);
                                                            ejkhVar = ejjvVar22.e;
                                                            if (ejkhVar == null) {
                                                            }
                                                            if (listG == null) {
                                                                listG2 = listG;
                                                                if (ejkw.a(listG2, ekhxVar) < ejkw.a(listG, ekhxVar)) {
                                                                }
                                                                zIsEmpty = ((ejkp) obj4).f.a(ezcyVar2).isEmpty();
                                                                ejpb ejpbVar2 = ((ejkp) obj4).b;
                                                                ejjxVar = ((ejkp) obj4).c.k;
                                                                if (ejjxVar == null) {
                                                                }
                                                                boolean z62 = ejjxVar.d;
                                                                if (listG2 != null) {
                                                                    aiozVar3 = aiozVarA;
                                                                    z3 = z4;
                                                                    arrayList = listG2;
                                                                    if (true == zIsEmpty) {
                                                                    }
                                                                    arrayList2 = new ArrayList();
                                                                    String str32 = ezcyVar2.m;
                                                                    while (i < arrayList.size()) {
                                                                    }
                                                                    ezczVar.copyOnWrite();
                                                                    ezda ezdaVar52 = (ezda) ezczVar.instance;
                                                                    evtgVar = ezdaVar52.b;
                                                                    if (!evtgVar.c()) {
                                                                    }
                                                                    evpz.addAll(arrayList2, ezdaVar52.b);
                                                                    if (ejkw.a(arrayList2, ((ejkp) obj4).h) > 0) {
                                                                    }
                                                                    ezdaVar = (ezda) ezczVar.build();
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th12) {
                                                        th = th12;
                                                        th = th;
                                                        aiozVar = aiozVarA;
                                                        throw th;
                                                    }
                                                } else {
                                                    obj4 = obj2;
                                                    r252 = obj3;
                                                    listG = arrayList5;
                                                    ejjv ejjvVar222 = ((ejkp) obj4).c;
                                                    ejjiVar = ejjvVar222.i;
                                                    if (ejjiVar == null) {
                                                    }
                                                    evsz evszVar62 = new evsz(ejjiVar.f, ejji.a);
                                                    ejkhVar = ejjvVar222.e;
                                                    if (ejkhVar == null) {
                                                    }
                                                    if (listG == null) {
                                                    }
                                                }
                                                throw th;
                                            }
                                            ezac ezacVar10 = ezac.LANGUAGE_MISMATCH;
                                            ezczVar.copyOnWrite();
                                            ((ezda) ezczVar.instance).f = ezacVar10.a();
                                            ezdaVar = (ezda) ezczVar.build();
                                            r252 = obj3;
                                            aiozVar3 = aiozVarA;
                                        } catch (Throwable th13) {
                                            r252 = obj3;
                                            aiozVar3 = aiozVarA;
                                            ((ejkp) obj2).i.a(th13);
                                            if (z4) {
                                                throw new IllegalStateException(th13);
                                            }
                                            ((ekrd) ((ekrd) ((ekrd) ejkp.a.i()).g(th13)).h("com/google/chat/smartmessaging/smartreply/android/SmartReplyLib", "getSuggestions", (char) 269, "SmartReplyLib.java")).q("Failed to detect language");
                                            ezac ezacVar11 = ezac.EXCEPTION_THROWN;
                                            ezczVar.copyOnWrite();
                                            ((ezda) ezczVar.instance).f = ezacVar11.a();
                                            ezdaVar = (ezda) ezczVar.build();
                                        }
                                        fczl.a(eieuVarH, null);
                                        ekfwVar32.h(crgd.k(6, aiozVar3.a()));
                                        ezdaVar.getClass();
                                    }
                                }
                            } catch (Throwable th14) {
                                th = th14;
                                ekfwVar32.h(crgd.k(6, aiozVar.a()));
                                throw th;
                            }
                        } catch (Throwable th15) {
                            th = th15;
                            aiozVar = aiozVarA;
                            ekfwVar32.h(crgd.k(6, aiozVar.a()));
                            throw th;
                        }
                    } else {
                        r252 = obj3;
                        cqbd cqbdVarE2 = crgdVar42.n.e();
                        cqbdVarE2.I("SmartReplyLib is null.");
                        cqbdVarE2.r();
                        ezcz ezczVar3 = (ezcz) ezda.a.createBuilder();
                        ezac ezacVar12 = ezac.SMART_REPLY_LIB_NOT_AVAILABLE;
                        ezczVar3.copyOnWrite();
                        ((ezda) ezczVar3.instance).f = ezacVar12.a();
                        evsn evsnVarBuild2 = ezczVar3.build();
                        evsnVarBuild2.getClass();
                        ezdaVar = (ezda) evsnVarBuild2;
                    }
                    r252.d();
                    return ezdaVar;
                } catch (Throwable th16) {
                    th = th16;
                    r25.d();
                    throw th;
                }
            } catch (Throwable th17) {
                th = th17;
                r25 = obj3;
            }
        } catch (Exception e2) {
            e = e2;
            crgd crgdVar32 = crfnVar.b;
            cqbd cqbdVarE3 = crgdVar32.n.e();
            cqbdVarE3.I("Problem calling on device models.");
            cqbdVarE3.s(e);
            crgdVar32.j(e);
            ezcz ezczVar22 = (ezcz) ezda.a.createBuilder();
            ezac ezacVar13 = ezac.SMART_REPLY_LIB_NOT_AVAILABLE;
            ezczVar22.copyOnWrite();
            ((ezda) ezczVar22.instance).f = ezacVar13.a();
            evsn evsnVarBuild3 = ezczVar22.build();
            evsnVarBuild3.getClass();
            return (ezda) evsnVarBuild3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        crfn crfnVar = new crfn(fcxyVar, this.b, this.c, this.d, this.e);
        crfnVar.h = obj;
        return crfnVar;
    }
}
