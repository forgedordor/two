package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.format.Formatter;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import j$.time.Instant;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class alxp extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    final /* synthetic */ alxr f;
    final /* synthetic */ ajlt g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public alxp(alxr alxrVar, ajlt ajltVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.f = alxrVar;
        this.g = ajltVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((alxp) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:443:? */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v136, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v17, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r7v30, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r8v52, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0278 A[Catch: all -> 0x0d35, TryCatch #17 {all -> 0x0d35, blocks: (B:38:0x0126, B:40:0x012c, B:42:0x014a, B:44:0x0150, B:50:0x0183, B:52:0x018f, B:53:0x01a3, B:54:0x01b1, B:55:0x01b4, B:59:0x01d9, B:60:0x01db, B:62:0x01ea, B:63:0x01fe, B:65:0x0204, B:67:0x0210, B:73:0x022c, B:79:0x0234, B:80:0x0237, B:104:0x0278, B:105:0x0291, B:107:0x02a0, B:108:0x0318, B:110:0x031c, B:112:0x0343, B:113:0x035d, B:115:0x0386, B:117:0x0394, B:120:0x03bf, B:122:0x03c4, B:125:0x03ca, B:172:0x056c, B:126:0x03de, B:128:0x03e7, B:129:0x03f7, B:131:0x0404, B:132:0x0414, B:134:0x0421, B:135:0x0431, B:136:0x0447, B:138:0x044d, B:139:0x046f, B:145:0x048f, B:146:0x0492, B:147:0x0493, B:150:0x04d7, B:152:0x04dc, B:154:0x04e0, B:157:0x04e8, B:159:0x04ec, B:161:0x04f6, B:163:0x04fa, B:165:0x0504, B:166:0x0518, B:168:0x051e, B:169:0x053e, B:171:0x055a, B:178:0x0574, B:179:0x0577, B:82:0x023b, B:84:0x023f, B:86:0x0247, B:93:0x0264, B:99:0x026c, B:100:0x026f, B:56:0x01b8, B:57:0x01c3, B:58:0x01ce, B:45:0x015b, B:46:0x0166, B:48:0x016e, B:49:0x0179, B:87:0x0256, B:89:0x025c, B:97:0x026a, B:118:0x03b5, B:143:0x048d, B:148:0x04cd, B:68:0x021f, B:70:0x0225, B:176:0x0572, B:77:0x0232), top: B:435:0x0126, outer: #6, inners: #2, #4, #5, #9, #12, #13, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02a0 A[Catch: all -> 0x0d35, TryCatch #17 {all -> 0x0d35, blocks: (B:38:0x0126, B:40:0x012c, B:42:0x014a, B:44:0x0150, B:50:0x0183, B:52:0x018f, B:53:0x01a3, B:54:0x01b1, B:55:0x01b4, B:59:0x01d9, B:60:0x01db, B:62:0x01ea, B:63:0x01fe, B:65:0x0204, B:67:0x0210, B:73:0x022c, B:79:0x0234, B:80:0x0237, B:104:0x0278, B:105:0x0291, B:107:0x02a0, B:108:0x0318, B:110:0x031c, B:112:0x0343, B:113:0x035d, B:115:0x0386, B:117:0x0394, B:120:0x03bf, B:122:0x03c4, B:125:0x03ca, B:172:0x056c, B:126:0x03de, B:128:0x03e7, B:129:0x03f7, B:131:0x0404, B:132:0x0414, B:134:0x0421, B:135:0x0431, B:136:0x0447, B:138:0x044d, B:139:0x046f, B:145:0x048f, B:146:0x0492, B:147:0x0493, B:150:0x04d7, B:152:0x04dc, B:154:0x04e0, B:157:0x04e8, B:159:0x04ec, B:161:0x04f6, B:163:0x04fa, B:165:0x0504, B:166:0x0518, B:168:0x051e, B:169:0x053e, B:171:0x055a, B:178:0x0574, B:179:0x0577, B:82:0x023b, B:84:0x023f, B:86:0x0247, B:93:0x0264, B:99:0x026c, B:100:0x026f, B:56:0x01b8, B:57:0x01c3, B:58:0x01ce, B:45:0x015b, B:46:0x0166, B:48:0x016e, B:49:0x0179, B:87:0x0256, B:89:0x025c, B:97:0x026a, B:118:0x03b5, B:143:0x048d, B:148:0x04cd, B:68:0x021f, B:70:0x0225, B:176:0x0572, B:77:0x0232), top: B:435:0x0126, outer: #6, inners: #2, #4, #5, #9, #12, #13, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0318 A[Catch: all -> 0x0d35, TryCatch #17 {all -> 0x0d35, blocks: (B:38:0x0126, B:40:0x012c, B:42:0x014a, B:44:0x0150, B:50:0x0183, B:52:0x018f, B:53:0x01a3, B:54:0x01b1, B:55:0x01b4, B:59:0x01d9, B:60:0x01db, B:62:0x01ea, B:63:0x01fe, B:65:0x0204, B:67:0x0210, B:73:0x022c, B:79:0x0234, B:80:0x0237, B:104:0x0278, B:105:0x0291, B:107:0x02a0, B:108:0x0318, B:110:0x031c, B:112:0x0343, B:113:0x035d, B:115:0x0386, B:117:0x0394, B:120:0x03bf, B:122:0x03c4, B:125:0x03ca, B:172:0x056c, B:126:0x03de, B:128:0x03e7, B:129:0x03f7, B:131:0x0404, B:132:0x0414, B:134:0x0421, B:135:0x0431, B:136:0x0447, B:138:0x044d, B:139:0x046f, B:145:0x048f, B:146:0x0492, B:147:0x0493, B:150:0x04d7, B:152:0x04dc, B:154:0x04e0, B:157:0x04e8, B:159:0x04ec, B:161:0x04f6, B:163:0x04fa, B:165:0x0504, B:166:0x0518, B:168:0x051e, B:169:0x053e, B:171:0x055a, B:178:0x0574, B:179:0x0577, B:82:0x023b, B:84:0x023f, B:86:0x0247, B:93:0x0264, B:99:0x026c, B:100:0x026f, B:56:0x01b8, B:57:0x01c3, B:58:0x01ce, B:45:0x015b, B:46:0x0166, B:48:0x016e, B:49:0x0179, B:87:0x0256, B:89:0x025c, B:97:0x026a, B:118:0x03b5, B:143:0x048d, B:148:0x04cd, B:68:0x021f, B:70:0x0225, B:176:0x0572, B:77:0x0232), top: B:435:0x0126, outer: #6, inners: #2, #4, #5, #9, #12, #13, #15, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0591 A[Catch: all -> 0x0d4c, TRY_LEAVE, TryCatch #6 {all -> 0x0d4c, blocks: (B:37:0x0114, B:181:0x0579, B:183:0x0591, B:380:0x0d1f, B:386:0x0d31, B:387:0x0d34, B:392:0x0d39, B:393:0x0d3c, B:10:0x003a, B:12:0x0040, B:14:0x004e, B:16:0x005f, B:18:0x0075, B:17:0x006a, B:184:0x05cd, B:186:0x05d3, B:190:0x062b, B:192:0x0635, B:197:0x0652, B:200:0x065f, B:202:0x0677, B:203:0x067c, B:208:0x0699, B:211:0x06a4, B:216:0x06c1, B:219:0x06cc, B:221:0x06e4, B:222:0x06e9, B:227:0x071a, B:229:0x0728, B:231:0x079c, B:232:0x07ac, B:237:0x07d7, B:240:0x07e2, B:243:0x07ff, B:252:0x0823, B:257:0x0840, B:260:0x084b, B:262:0x0863, B:263:0x0868, B:265:0x087c, B:266:0x0892, B:268:0x0898, B:269:0x08ad, B:270:0x08be, B:275:0x0921, B:285:0x09af, B:295:0x0a7f, B:297:0x0a8b, B:299:0x0ab4, B:300:0x0ab7, B:305:0x0ac5, B:307:0x0acd, B:309:0x0ad9, B:312:0x0ae0, B:314:0x0aef, B:316:0x0b14, B:317:0x0b19, B:333:0x0bb9, B:335:0x0bbf, B:338:0x0c07, B:339:0x0c19, B:341:0x0c1f, B:342:0x0cae, B:343:0x0cbc, B:345:0x0cc2, B:346:0x0ccf, B:348:0x0cd5, B:349:0x0ce4, B:350:0x0cea, B:352:0x0cf0, B:353:0x0cf3, B:359:0x0d02, B:360:0x0d05, B:320:0x0b34, B:321:0x0b70, B:323:0x0b76, B:325:0x0b88, B:327:0x0b8e, B:329:0x0b94, B:331:0x0b9c, B:332:0x0bb5, B:365:0x0d0a, B:366:0x0d0d, B:371:0x0d12, B:372:0x0d15, B:377:0x0d1a, B:378:0x0d1d, B:259:0x0846, B:246:0x080d, B:248:0x0811, B:251:0x081e, B:239:0x07dd, B:228:0x0723, B:218:0x06c7, B:210:0x069f, B:199:0x065a, B:191:0x0630, B:384:0x0d2f, B:38:0x0126, B:40:0x012c, B:42:0x014a, B:44:0x0150, B:50:0x0183, B:52:0x018f, B:53:0x01a3, B:54:0x01b1, B:55:0x01b4, B:59:0x01d9, B:60:0x01db, B:62:0x01ea, B:63:0x01fe, B:65:0x0204, B:67:0x0210, B:73:0x022c, B:79:0x0234, B:80:0x0237, B:104:0x0278, B:105:0x0291, B:107:0x02a0, B:108:0x0318, B:110:0x031c, B:112:0x0343, B:113:0x035d, B:115:0x0386, B:117:0x0394, B:120:0x03bf, B:122:0x03c4, B:125:0x03ca, B:172:0x056c, B:126:0x03de, B:128:0x03e7, B:129:0x03f7, B:131:0x0404, B:132:0x0414, B:134:0x0421, B:135:0x0431, B:136:0x0447, B:138:0x044d, B:139:0x046f, B:145:0x048f, B:146:0x0492, B:147:0x0493, B:150:0x04d7, B:152:0x04dc, B:154:0x04e0, B:157:0x04e8, B:159:0x04ec, B:161:0x04f6, B:163:0x04fa, B:165:0x0504, B:166:0x0518, B:168:0x051e, B:169:0x053e, B:171:0x055a, B:178:0x0574, B:179:0x0577, B:82:0x023b, B:84:0x023f, B:86:0x0247, B:93:0x0264, B:99:0x026c, B:100:0x026f, B:56:0x01b8, B:57:0x01c3, B:58:0x01ce, B:45:0x015b, B:46:0x0166, B:48:0x016e, B:49:0x0179, B:390:0x0d37), top: B:416:0x003a, inners: #7, #11, #17, #19 }] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x083d  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0846 A[Catch: all -> 0x0d2d, TryCatch #7 {all -> 0x0d2d, blocks: (B:184:0x05cd, B:186:0x05d3, B:190:0x062b, B:192:0x0635, B:197:0x0652, B:200:0x065f, B:202:0x0677, B:203:0x067c, B:208:0x0699, B:211:0x06a4, B:216:0x06c1, B:219:0x06cc, B:221:0x06e4, B:222:0x06e9, B:227:0x071a, B:229:0x0728, B:231:0x079c, B:232:0x07ac, B:237:0x07d7, B:240:0x07e2, B:243:0x07ff, B:252:0x0823, B:257:0x0840, B:260:0x084b, B:262:0x0863, B:263:0x0868, B:265:0x087c, B:266:0x0892, B:268:0x0898, B:269:0x08ad, B:270:0x08be, B:275:0x0921, B:285:0x09af, B:295:0x0a7f, B:297:0x0a8b, B:299:0x0ab4, B:300:0x0ab7, B:305:0x0ac5, B:307:0x0acd, B:309:0x0ad9, B:312:0x0ae0, B:314:0x0aef, B:316:0x0b14, B:317:0x0b19, B:333:0x0bb9, B:335:0x0bbf, B:338:0x0c07, B:339:0x0c19, B:341:0x0c1f, B:342:0x0cae, B:343:0x0cbc, B:345:0x0cc2, B:346:0x0ccf, B:348:0x0cd5, B:349:0x0ce4, B:350:0x0cea, B:352:0x0cf0, B:353:0x0cf3, B:359:0x0d02, B:360:0x0d05, B:320:0x0b34, B:321:0x0b70, B:323:0x0b76, B:325:0x0b88, B:327:0x0b8e, B:329:0x0b94, B:331:0x0b9c, B:332:0x0bb5, B:365:0x0d0a, B:366:0x0d0d, B:371:0x0d12, B:372:0x0d15, B:377:0x0d1a, B:378:0x0d1d, B:259:0x0846, B:246:0x080d, B:248:0x0811, B:251:0x081e, B:239:0x07dd, B:228:0x0723, B:218:0x06c7, B:210:0x069f, B:199:0x065a, B:191:0x0630, B:357:0x0d00, B:286:0x09e1, B:288:0x09e7, B:290:0x0a62, B:292:0x0a76, B:293:0x0a7b, B:363:0x0d08, B:276:0x0957, B:278:0x095d, B:282:0x097a, B:283:0x0983, B:369:0x0d10, B:271:0x08f0, B:273:0x08f6, B:375:0x0d18, B:336:0x0be9), top: B:417:0x05cd, outer: #6, inners: #0, #1, #3, #8, #14, #18, #20, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0863 A[Catch: all -> 0x0d2d, TryCatch #7 {all -> 0x0d2d, blocks: (B:184:0x05cd, B:186:0x05d3, B:190:0x062b, B:192:0x0635, B:197:0x0652, B:200:0x065f, B:202:0x0677, B:203:0x067c, B:208:0x0699, B:211:0x06a4, B:216:0x06c1, B:219:0x06cc, B:221:0x06e4, B:222:0x06e9, B:227:0x071a, B:229:0x0728, B:231:0x079c, B:232:0x07ac, B:237:0x07d7, B:240:0x07e2, B:243:0x07ff, B:252:0x0823, B:257:0x0840, B:260:0x084b, B:262:0x0863, B:263:0x0868, B:265:0x087c, B:266:0x0892, B:268:0x0898, B:269:0x08ad, B:270:0x08be, B:275:0x0921, B:285:0x09af, B:295:0x0a7f, B:297:0x0a8b, B:299:0x0ab4, B:300:0x0ab7, B:305:0x0ac5, B:307:0x0acd, B:309:0x0ad9, B:312:0x0ae0, B:314:0x0aef, B:316:0x0b14, B:317:0x0b19, B:333:0x0bb9, B:335:0x0bbf, B:338:0x0c07, B:339:0x0c19, B:341:0x0c1f, B:342:0x0cae, B:343:0x0cbc, B:345:0x0cc2, B:346:0x0ccf, B:348:0x0cd5, B:349:0x0ce4, B:350:0x0cea, B:352:0x0cf0, B:353:0x0cf3, B:359:0x0d02, B:360:0x0d05, B:320:0x0b34, B:321:0x0b70, B:323:0x0b76, B:325:0x0b88, B:327:0x0b8e, B:329:0x0b94, B:331:0x0b9c, B:332:0x0bb5, B:365:0x0d0a, B:366:0x0d0d, B:371:0x0d12, B:372:0x0d15, B:377:0x0d1a, B:378:0x0d1d, B:259:0x0846, B:246:0x080d, B:248:0x0811, B:251:0x081e, B:239:0x07dd, B:228:0x0723, B:218:0x06c7, B:210:0x069f, B:199:0x065a, B:191:0x0630, B:357:0x0d00, B:286:0x09e1, B:288:0x09e7, B:290:0x0a62, B:292:0x0a76, B:293:0x0a7b, B:363:0x0d08, B:276:0x0957, B:278:0x095d, B:282:0x097a, B:283:0x0983, B:369:0x0d10, B:271:0x08f0, B:273:0x08f6, B:375:0x0d18, B:336:0x0be9), top: B:417:0x05cd, outer: #6, inners: #0, #1, #3, #8, #14, #18, #20, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x087c A[Catch: all -> 0x0d2d, TryCatch #7 {all -> 0x0d2d, blocks: (B:184:0x05cd, B:186:0x05d3, B:190:0x062b, B:192:0x0635, B:197:0x0652, B:200:0x065f, B:202:0x0677, B:203:0x067c, B:208:0x0699, B:211:0x06a4, B:216:0x06c1, B:219:0x06cc, B:221:0x06e4, B:222:0x06e9, B:227:0x071a, B:229:0x0728, B:231:0x079c, B:232:0x07ac, B:237:0x07d7, B:240:0x07e2, B:243:0x07ff, B:252:0x0823, B:257:0x0840, B:260:0x084b, B:262:0x0863, B:263:0x0868, B:265:0x087c, B:266:0x0892, B:268:0x0898, B:269:0x08ad, B:270:0x08be, B:275:0x0921, B:285:0x09af, B:295:0x0a7f, B:297:0x0a8b, B:299:0x0ab4, B:300:0x0ab7, B:305:0x0ac5, B:307:0x0acd, B:309:0x0ad9, B:312:0x0ae0, B:314:0x0aef, B:316:0x0b14, B:317:0x0b19, B:333:0x0bb9, B:335:0x0bbf, B:338:0x0c07, B:339:0x0c19, B:341:0x0c1f, B:342:0x0cae, B:343:0x0cbc, B:345:0x0cc2, B:346:0x0ccf, B:348:0x0cd5, B:349:0x0ce4, B:350:0x0cea, B:352:0x0cf0, B:353:0x0cf3, B:359:0x0d02, B:360:0x0d05, B:320:0x0b34, B:321:0x0b70, B:323:0x0b76, B:325:0x0b88, B:327:0x0b8e, B:329:0x0b94, B:331:0x0b9c, B:332:0x0bb5, B:365:0x0d0a, B:366:0x0d0d, B:371:0x0d12, B:372:0x0d15, B:377:0x0d1a, B:378:0x0d1d, B:259:0x0846, B:246:0x080d, B:248:0x0811, B:251:0x081e, B:239:0x07dd, B:228:0x0723, B:218:0x06c7, B:210:0x069f, B:199:0x065a, B:191:0x0630, B:357:0x0d00, B:286:0x09e1, B:288:0x09e7, B:290:0x0a62, B:292:0x0a76, B:293:0x0a7b, B:363:0x0d08, B:276:0x0957, B:278:0x095d, B:282:0x097a, B:283:0x0983, B:369:0x0d10, B:271:0x08f0, B:273:0x08f6, B:375:0x0d18, B:336:0x0be9), top: B:417:0x05cd, outer: #6, inners: #0, #1, #3, #8, #14, #18, #20, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x08f6 A[Catch: all -> 0x0d16, TRY_LEAVE, TryCatch #18 {all -> 0x0d16, blocks: (B:271:0x08f0, B:273:0x08f6), top: B:436:0x08f0, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x095d A[Catch: all -> 0x0d0e, TryCatch #8 {all -> 0x0d0e, blocks: (B:276:0x0957, B:278:0x095d, B:282:0x097a, B:283:0x0983), top: B:418:0x0957, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x09e7 A[Catch: all -> 0x0d06, TryCatch #1 {all -> 0x0d06, blocks: (B:286:0x09e1, B:288:0x09e7, B:290:0x0a62, B:292:0x0a76, B:293:0x0a7b), top: B:406:0x09e1, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0a8b A[Catch: all -> 0x0d2d, TryCatch #7 {all -> 0x0d2d, blocks: (B:184:0x05cd, B:186:0x05d3, B:190:0x062b, B:192:0x0635, B:197:0x0652, B:200:0x065f, B:202:0x0677, B:203:0x067c, B:208:0x0699, B:211:0x06a4, B:216:0x06c1, B:219:0x06cc, B:221:0x06e4, B:222:0x06e9, B:227:0x071a, B:229:0x0728, B:231:0x079c, B:232:0x07ac, B:237:0x07d7, B:240:0x07e2, B:243:0x07ff, B:252:0x0823, B:257:0x0840, B:260:0x084b, B:262:0x0863, B:263:0x0868, B:265:0x087c, B:266:0x0892, B:268:0x0898, B:269:0x08ad, B:270:0x08be, B:275:0x0921, B:285:0x09af, B:295:0x0a7f, B:297:0x0a8b, B:299:0x0ab4, B:300:0x0ab7, B:305:0x0ac5, B:307:0x0acd, B:309:0x0ad9, B:312:0x0ae0, B:314:0x0aef, B:316:0x0b14, B:317:0x0b19, B:333:0x0bb9, B:335:0x0bbf, B:338:0x0c07, B:339:0x0c19, B:341:0x0c1f, B:342:0x0cae, B:343:0x0cbc, B:345:0x0cc2, B:346:0x0ccf, B:348:0x0cd5, B:349:0x0ce4, B:350:0x0cea, B:352:0x0cf0, B:353:0x0cf3, B:359:0x0d02, B:360:0x0d05, B:320:0x0b34, B:321:0x0b70, B:323:0x0b76, B:325:0x0b88, B:327:0x0b8e, B:329:0x0b94, B:331:0x0b9c, B:332:0x0bb5, B:365:0x0d0a, B:366:0x0d0d, B:371:0x0d12, B:372:0x0d15, B:377:0x0d1a, B:378:0x0d1d, B:259:0x0846, B:246:0x080d, B:248:0x0811, B:251:0x081e, B:239:0x07dd, B:228:0x0723, B:218:0x06c7, B:210:0x069f, B:199:0x065a, B:191:0x0630, B:357:0x0d00, B:286:0x09e1, B:288:0x09e7, B:290:0x0a62, B:292:0x0a76, B:293:0x0a7b, B:363:0x0d08, B:276:0x0957, B:278:0x095d, B:282:0x097a, B:283:0x0983, B:369:0x0d10, B:271:0x08f0, B:273:0x08f6, B:375:0x0d18, B:336:0x0be9), top: B:417:0x05cd, outer: #6, inners: #0, #1, #3, #8, #14, #18, #20, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0bbd  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0c1f A[Catch: all -> 0x0d2d, LOOP:9: B:339:0x0c19->B:341:0x0c1f, LOOP_END, TryCatch #7 {all -> 0x0d2d, blocks: (B:184:0x05cd, B:186:0x05d3, B:190:0x062b, B:192:0x0635, B:197:0x0652, B:200:0x065f, B:202:0x0677, B:203:0x067c, B:208:0x0699, B:211:0x06a4, B:216:0x06c1, B:219:0x06cc, B:221:0x06e4, B:222:0x06e9, B:227:0x071a, B:229:0x0728, B:231:0x079c, B:232:0x07ac, B:237:0x07d7, B:240:0x07e2, B:243:0x07ff, B:252:0x0823, B:257:0x0840, B:260:0x084b, B:262:0x0863, B:263:0x0868, B:265:0x087c, B:266:0x0892, B:268:0x0898, B:269:0x08ad, B:270:0x08be, B:275:0x0921, B:285:0x09af, B:295:0x0a7f, B:297:0x0a8b, B:299:0x0ab4, B:300:0x0ab7, B:305:0x0ac5, B:307:0x0acd, B:309:0x0ad9, B:312:0x0ae0, B:314:0x0aef, B:316:0x0b14, B:317:0x0b19, B:333:0x0bb9, B:335:0x0bbf, B:338:0x0c07, B:339:0x0c19, B:341:0x0c1f, B:342:0x0cae, B:343:0x0cbc, B:345:0x0cc2, B:346:0x0ccf, B:348:0x0cd5, B:349:0x0ce4, B:350:0x0cea, B:352:0x0cf0, B:353:0x0cf3, B:359:0x0d02, B:360:0x0d05, B:320:0x0b34, B:321:0x0b70, B:323:0x0b76, B:325:0x0b88, B:327:0x0b8e, B:329:0x0b94, B:331:0x0b9c, B:332:0x0bb5, B:365:0x0d0a, B:366:0x0d0d, B:371:0x0d12, B:372:0x0d15, B:377:0x0d1a, B:378:0x0d1d, B:259:0x0846, B:246:0x080d, B:248:0x0811, B:251:0x081e, B:239:0x07dd, B:228:0x0723, B:218:0x06c7, B:210:0x069f, B:199:0x065a, B:191:0x0630, B:357:0x0d00, B:286:0x09e1, B:288:0x09e7, B:290:0x0a62, B:292:0x0a76, B:293:0x0a7b, B:363:0x0d08, B:276:0x0957, B:278:0x095d, B:282:0x097a, B:283:0x0983, B:369:0x0d10, B:271:0x08f0, B:273:0x08f6, B:375:0x0d18, B:336:0x0be9), top: B:417:0x05cd, outer: #6, inners: #0, #1, #3, #8, #14, #18, #20, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0cc2 A[Catch: all -> 0x0d2d, TryCatch #7 {all -> 0x0d2d, blocks: (B:184:0x05cd, B:186:0x05d3, B:190:0x062b, B:192:0x0635, B:197:0x0652, B:200:0x065f, B:202:0x0677, B:203:0x067c, B:208:0x0699, B:211:0x06a4, B:216:0x06c1, B:219:0x06cc, B:221:0x06e4, B:222:0x06e9, B:227:0x071a, B:229:0x0728, B:231:0x079c, B:232:0x07ac, B:237:0x07d7, B:240:0x07e2, B:243:0x07ff, B:252:0x0823, B:257:0x0840, B:260:0x084b, B:262:0x0863, B:263:0x0868, B:265:0x087c, B:266:0x0892, B:268:0x0898, B:269:0x08ad, B:270:0x08be, B:275:0x0921, B:285:0x09af, B:295:0x0a7f, B:297:0x0a8b, B:299:0x0ab4, B:300:0x0ab7, B:305:0x0ac5, B:307:0x0acd, B:309:0x0ad9, B:312:0x0ae0, B:314:0x0aef, B:316:0x0b14, B:317:0x0b19, B:333:0x0bb9, B:335:0x0bbf, B:338:0x0c07, B:339:0x0c19, B:341:0x0c1f, B:342:0x0cae, B:343:0x0cbc, B:345:0x0cc2, B:346:0x0ccf, B:348:0x0cd5, B:349:0x0ce4, B:350:0x0cea, B:352:0x0cf0, B:353:0x0cf3, B:359:0x0d02, B:360:0x0d05, B:320:0x0b34, B:321:0x0b70, B:323:0x0b76, B:325:0x0b88, B:327:0x0b8e, B:329:0x0b94, B:331:0x0b9c, B:332:0x0bb5, B:365:0x0d0a, B:366:0x0d0d, B:371:0x0d12, B:372:0x0d15, B:377:0x0d1a, B:378:0x0d1d, B:259:0x0846, B:246:0x080d, B:248:0x0811, B:251:0x081e, B:239:0x07dd, B:228:0x0723, B:218:0x06c7, B:210:0x069f, B:199:0x065a, B:191:0x0630, B:357:0x0d00, B:286:0x09e1, B:288:0x09e7, B:290:0x0a62, B:292:0x0a76, B:293:0x0a7b, B:363:0x0d08, B:276:0x0957, B:278:0x095d, B:282:0x097a, B:283:0x0983, B:369:0x0d10, B:271:0x08f0, B:273:0x08f6, B:375:0x0d18, B:336:0x0be9), top: B:417:0x05cd, outer: #6, inners: #0, #1, #3, #8, #14, #18, #20, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0cf0 A[Catch: all -> 0x0d2d, TryCatch #7 {all -> 0x0d2d, blocks: (B:184:0x05cd, B:186:0x05d3, B:190:0x062b, B:192:0x0635, B:197:0x0652, B:200:0x065f, B:202:0x0677, B:203:0x067c, B:208:0x0699, B:211:0x06a4, B:216:0x06c1, B:219:0x06cc, B:221:0x06e4, B:222:0x06e9, B:227:0x071a, B:229:0x0728, B:231:0x079c, B:232:0x07ac, B:237:0x07d7, B:240:0x07e2, B:243:0x07ff, B:252:0x0823, B:257:0x0840, B:260:0x084b, B:262:0x0863, B:263:0x0868, B:265:0x087c, B:266:0x0892, B:268:0x0898, B:269:0x08ad, B:270:0x08be, B:275:0x0921, B:285:0x09af, B:295:0x0a7f, B:297:0x0a8b, B:299:0x0ab4, B:300:0x0ab7, B:305:0x0ac5, B:307:0x0acd, B:309:0x0ad9, B:312:0x0ae0, B:314:0x0aef, B:316:0x0b14, B:317:0x0b19, B:333:0x0bb9, B:335:0x0bbf, B:338:0x0c07, B:339:0x0c19, B:341:0x0c1f, B:342:0x0cae, B:343:0x0cbc, B:345:0x0cc2, B:346:0x0ccf, B:348:0x0cd5, B:349:0x0ce4, B:350:0x0cea, B:352:0x0cf0, B:353:0x0cf3, B:359:0x0d02, B:360:0x0d05, B:320:0x0b34, B:321:0x0b70, B:323:0x0b76, B:325:0x0b88, B:327:0x0b8e, B:329:0x0b94, B:331:0x0b9c, B:332:0x0bb5, B:365:0x0d0a, B:366:0x0d0d, B:371:0x0d12, B:372:0x0d15, B:377:0x0d1a, B:378:0x0d1d, B:259:0x0846, B:246:0x080d, B:248:0x0811, B:251:0x081e, B:239:0x07dd, B:228:0x0723, B:218:0x06c7, B:210:0x069f, B:199:0x065a, B:191:0x0630, B:357:0x0d00, B:286:0x09e1, B:288:0x09e7, B:290:0x0a62, B:292:0x0a76, B:293:0x0a7b, B:363:0x0d08, B:276:0x0957, B:278:0x095d, B:282:0x097a, B:283:0x0983, B:369:0x0d10, B:271:0x08f0, B:273:0x08f6, B:375:0x0d18, B:336:0x0be9), top: B:417:0x05cd, outer: #6, inners: #0, #1, #3, #8, #14, #18, #20, #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x012c A[Catch: all -> 0x0d35, TryCatch #17 {all -> 0x0d35, blocks: (B:38:0x0126, B:40:0x012c, B:42:0x014a, B:44:0x0150, B:50:0x0183, B:52:0x018f, B:53:0x01a3, B:54:0x01b1, B:55:0x01b4, B:59:0x01d9, B:60:0x01db, B:62:0x01ea, B:63:0x01fe, B:65:0x0204, B:67:0x0210, B:73:0x022c, B:79:0x0234, B:80:0x0237, B:104:0x0278, B:105:0x0291, B:107:0x02a0, B:108:0x0318, B:110:0x031c, B:112:0x0343, B:113:0x035d, B:115:0x0386, B:117:0x0394, B:120:0x03bf, B:122:0x03c4, B:125:0x03ca, B:172:0x056c, B:126:0x03de, B:128:0x03e7, B:129:0x03f7, B:131:0x0404, B:132:0x0414, B:134:0x0421, B:135:0x0431, B:136:0x0447, B:138:0x044d, B:139:0x046f, B:145:0x048f, B:146:0x0492, B:147:0x0493, B:150:0x04d7, B:152:0x04dc, B:154:0x04e0, B:157:0x04e8, B:159:0x04ec, B:161:0x04f6, B:163:0x04fa, B:165:0x0504, B:166:0x0518, B:168:0x051e, B:169:0x053e, B:171:0x055a, B:178:0x0574, B:179:0x0577, B:82:0x023b, B:84:0x023f, B:86:0x0247, B:93:0x0264, B:99:0x026c, B:100:0x026f, B:56:0x01b8, B:57:0x01c3, B:58:0x01ce, B:45:0x015b, B:46:0x0166, B:48:0x016e, B:49:0x0179, B:87:0x0256, B:89:0x025c, B:97:0x026a, B:118:0x03b5, B:143:0x048d, B:148:0x04cd, B:68:0x021f, B:70:0x0225, B:176:0x0572, B:77:0x0232), top: B:435:0x0126, outer: #6, inners: #2, #4, #5, #9, #12, #13, #15, #16 }] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.io.Closeable] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object sb;
        ajlt ajltVar;
        brap brapVarA;
        eiju eijuVarE;
        Object objC;
        ajlt ajltVar2;
        brap brapVar;
        ?? r9;
        Throwable th;
        brap brapVar2;
        Object obj2;
        brap brapVarA2;
        String str;
        String strK;
        String strE;
        String strJ;
        String strP;
        brap brapVar3;
        Object objQ;
        bgvb bgvbVar;
        bopr boprVar;
        bsgt bsgtVar;
        ajmc ajmcVar;
        Object obj3;
        StringBuilder sb2;
        ekgb ekgbVarA;
        ekqh it;
        bvds[] bvdsVarArr;
        List list;
        String string;
        String string2;
        long j;
        long jE;
        final ajmc ajmcVar2;
        alxn alxnVar;
        bkva bkvaVar;
        long[] jArrF;
        long[] jArr;
        long[] jArr2;
        alxn alxnVar2;
        Object obj4;
        fcyl fcylVar = fcyl.a;
        try {
            if (this.e == 0) {
                fctl.b(obj);
                sb = new StringBuilder();
                alxr alxrVar = this.f;
                ajltVar = this.g;
                MessageId messageId = ((alwv) ajltVar).a;
                brapVarA = amgb.a(alxr.d(messageId));
                try {
                    if (brapVarA.moveToFirst()) {
                        boolean zBooleanValue = ((Boolean) alxrVar.h.b()).booleanValue();
                        obj2 = alxrVar;
                        if (zBooleanValue) {
                            Optional optional = (Optional) ((alwv) ajltVar).f.b();
                            if (optional.isPresent()) {
                                eijuVarE = ((angg) optional.get()).a(messageId);
                            } else {
                                int i = ekgb.d;
                                eijuVarE = eijx.e(ekoe.a);
                                eijuVarE.getClass();
                            }
                            this.a = sb;
                            this.b = brapVarA;
                            this.c = alxrVar;
                            this.d = ajltVar;
                            this.e = 1;
                            objC = fdxs.c(eijuVarE, this);
                            if (objC == fcylVar) {
                                return fcylVar;
                            }
                            ajltVar2 = ajltVar;
                            brapVar = brapVarA;
                            obj4 = alxrVar;
                        }
                        final StringBuilder sb3 = new StringBuilder();
                        brapVarA2 = amgb.a(alxr.d(((alwv) ajltVar).a));
                        if (brapVarA2.moveToFirst()) {
                            Context context = ((alxr) obj2).a;
                            sb3.append(context.getString(R.string.message_type_label));
                            ajltVar.getClass();
                            String strS = ajltVar.s();
                            if (fdbq.f(strS, "RCS")) {
                                if (ajltVar.w()) {
                                    string = context.getString(R.string.encrypted_rcs_message_label);
                                    string.getClass();
                                } else {
                                    string = context.getString(R.string.rcs_message_label);
                                    string.getClass();
                                }
                            } else if (fdbq.f(strS, "MMS")) {
                                string = context.getString(R.string.mms_message_label);
                                string.getClass();
                            } else {
                                string = context.getString(R.string.text_message_label);
                                string.getClass();
                            }
                            sb3.append(string);
                            sb3.append('\n');
                            if (brapVarA2.H() != null) {
                                sb3.append(context.getString(R.string.subject_label));
                                sb3.append(brapVarA2.H());
                                sb3.append('\n');
                            }
                            sb3.append(context.getString(R.string.priority_label));
                            switch (brapVarA2.h()) {
                                case 128:
                                    string2 = context.getString(R.string.low_priority);
                                    string2.getClass();
                                    break;
                                case 129:
                                    string2 = context.getString(R.string.normal_priority);
                                    string2.getClass();
                                    break;
                                case 130:
                                    string2 = context.getString(R.string.high_priority);
                                    string2.getClass();
                                    break;
                                default:
                                    string2 = ((alxr) obj2).m;
                                    break;
                            }
                            sb3.append(string2);
                            sb3.append('\n');
                            amvr amvrVar = ((alwv) ajltVar).d;
                            if (amvrVar instanceof amvw) {
                                ekqh it2 = ((amvw) ((alwv) ajltVar).d).a().iterator();
                                it2.getClass();
                                jE = 0;
                                while (it2.hasNext()) {
                                    amsv amsvVar = (amsv) it2.next();
                                    if (amsvVar.e() != null) {
                                        Uri uriE = amsvVar.e();
                                        uriE.getClass();
                                        bsgt bsgtVarB = amgb.b(uriE, brapVarA2.q());
                                        try {
                                            if (bsgtVarB.moveToFirst()) {
                                                jE += bsgtVarB.e();
                                            }
                                            fczl.a(bsgtVarB, null);
                                        } finally {
                                        }
                                    }
                                }
                            } else {
                                if (amvrVar instanceof amsv) {
                                    amsv amsvVar2 = (amsv) amvrVar;
                                    if (amsvVar2.e() != null) {
                                        Uri uriE2 = amsvVar2.e();
                                        uriE2.getClass();
                                        bsgt bsgtVarB2 = amgb.b(uriE2, brapVarA2.q());
                                        try {
                                            jE = bsgtVarB2.moveToFirst() ? bsgtVarB2.e() : 0L;
                                            fczl.a(bsgtVarB2, null);
                                        } finally {
                                            try {
                                                throw th;
                                            } finally {
                                            }
                                        }
                                    }
                                }
                                j = 0;
                                if (j > 0) {
                                    Context context2 = ((alxr) obj2).a;
                                    sb3.append(context2.getString(R.string.size_label));
                                    sb3.append(Formatter.formatShortFileSize(context2, j));
                                    sb3.append('\n');
                                }
                                ajmcVar2 = ((alwv) ajltVar).c;
                                if (!(ajmcVar2 instanceof ajlr)) {
                                    Context context3 = ((alxr) obj2).a;
                                    sb3.append(context3.getString(R.string.from_label));
                                    ajlr ajlrVar = (ajlr) ajmcVar2;
                                    sb3.append(ajlrVar.a().g().G(true));
                                    sb3.append('\n');
                                    sb3.append(context3.getString(R.string.to_address_label));
                                    sb3.append(ajlrVar.b().p());
                                    sb3.append('\n');
                                    sb3.append(context3.getString(R.string.sent_label));
                                    Instant instantOfEpochMilli = Instant.ofEpochMilli(brapVarA2.m());
                                    instantOfEpochMilli.getClass();
                                    sb3.append(((alxr) obj2).c(instantOfEpochMilli));
                                    sb3.append('\n');
                                    sb3.append(context3.getString(R.string.received_label));
                                    Instant instantOfEpochMilli2 = Instant.ofEpochMilli(brapVarA2.l());
                                    instantOfEpochMilli2.getClass();
                                    sb3.append(((alxr) obj2).c(instantOfEpochMilli2));
                                } else if (ajmcVar2 instanceof ajmq) {
                                    Optional optionalO = ((ajmq) ajmcVar2).c().o();
                                    final alxr alxrVar2 = (alxr) obj2;
                                    final fdap fdapVar = new fdap() { // from class: alxi
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj5) {
                                            Context context4 = alxrVar2.a;
                                            StringBuilder sb4 = sb3;
                                            sb4.append(context4.getString(R.string.from_label));
                                            sb4.append(((alqm) obj5).n());
                                            sb4.append('\n');
                                            return fctx.a;
                                        }
                                    };
                                    final alxr alxrVar3 = (alxr) obj2;
                                    optionalO.ifPresentOrElse(new Consumer() { // from class: alxj
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Consumer
                                        /* renamed from: accept */
                                        public final void z(Object obj5) {
                                            fdapVar.invoke(obj5);
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                            return Consumer$CC.$default$andThen(this, consumer);
                                        }
                                    }, new Runnable() { // from class: alxk
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            Context context4 = alxrVar3.a;
                                            StringBuilder sb4 = sb3;
                                            sb4.append(context4.getString(R.string.from_label));
                                            sb4.append(((ajmq) ajmcVar2).c().p());
                                            sb4.append('\n');
                                        }
                                    });
                                    if (ajltVar instanceof alwv) {
                                        sb3.append(((alxr) obj2).a.getString(R.string.to_address_label));
                                        sb3.append(alxr.e((alwv) ajltVar, false));
                                        sb3.append('\n');
                                    }
                                    sb3.append(((alxr) obj2).a.getString(R.string.sent_label));
                                    Instant instantOfEpochMilli3 = Instant.ofEpochMilli(brapVarA2.m());
                                    instantOfEpochMilli3.getClass();
                                    sb3.append(((alxr) obj2).c(instantOfEpochMilli3));
                                    if (ajltVar.a() == ajls.b) {
                                        ajltVar.getClass();
                                        if (((alxr) obj2).k.a()) {
                                            dqqj dqqjVarP = ((alxr) obj2).e.c(new MessageIdType[]{alxr.d(((alwv) ajltVar).a)}).b().p();
                                            try {
                                                bdxm bdxmVar = (bdxm) ((bfrj) dqqjVarP).cS();
                                                fczl.a(dqqjVarP, null);
                                                btai[] btaiVarArr = bdxmVar != null ? bdxmVar.bs : null;
                                                if (btaiVarArr == null) {
                                                    int i2 = ekgb.d;
                                                    ekgb ekgbVar = ekoe.a;
                                                    ekgbVar.getClass();
                                                    ekgbVar.getClass();
                                                    alxnVar = new alxn((alxr) obj2, ekgbVar, ekgbVar);
                                                    sb3.append(alxnVar);
                                                } else {
                                                    ArrayList arrayList = new ArrayList(btaiVarArr.length);
                                                    for (btai btaiVar : btaiVarArr) {
                                                        arrayList.add(Long.valueOf(btaiVar.k()));
                                                    }
                                                    long[] jArrAD = fcva.aD(arrayList);
                                                    ArrayList arrayList2 = new ArrayList(btaiVarArr.length);
                                                    for (btai btaiVar2 : btaiVarArr) {
                                                        arrayList2.add(Long.valueOf(btaiVar2.n()));
                                                    }
                                                    long[] jArrAD2 = fcva.aD(arrayList2);
                                                    ArrayList arrayList3 = new ArrayList(btaiVarArr.length);
                                                    for (btai btaiVar3 : btaiVarArr) {
                                                        arrayList3.add(Long.valueOf(btaiVar3.m()));
                                                    }
                                                    long[] jArrAD3 = fcva.aD(arrayList3);
                                                    ekgb<ResolvedRecipient> ekgbVar2 = ((alwv) ajltVar).e;
                                                    ArrayList arrayList4 = new ArrayList(fcva.p(ekgbVar2, 10));
                                                    for (ResolvedRecipient resolvedRecipient : ekgbVar2) {
                                                        String str2 = resolvedRecipient.F().a;
                                                        str2.getClass();
                                                        arrayList4.add(new fcti(Long.valueOf(Long.parseLong(str2)), resolvedRecipient));
                                                    }
                                                    ekgp ekgpVarD = ekfv.d(arrayList4);
                                                    alxnVar2 = new alxn((alxr) obj2, ((alxr) obj2).b(ekgpVarD, jArrAD, jArrAD2), ((alxr) obj2).b(ekgpVarD, jArrAD, jArrAD3));
                                                    alxnVar = alxnVar2;
                                                    sb3.append(alxnVar);
                                                }
                                            } finally {
                                            }
                                        } else {
                                            bgvg bgvgVarA = ((alxr) obj2).e.a();
                                            bgvgVarA.A("BugleMessageDetailsFactory#getReadTimesBindData");
                                            String[] strArr = bgvl.a;
                                            bgvk bgvkVar = new bgvk();
                                            bgvkVar.c(alxr.d(((alwv) ajltVar).a));
                                            bgvgVarA.e(bgvkVar);
                                            bgvgVarA.w(bgvl.c.a);
                                            dqqj dqqjVarP2 = bgvgVarA.b().p();
                                            try {
                                                bfsb bfsbVar = (bfsb) ((bgvb) dqqjVarP2).cS();
                                                fczl.a(dqqjVarP2, null);
                                                if (bfsbVar != null && (bkvaVar = bfsbVar.bo) != null && (jArrF = bkvaVar.f()) != null) {
                                                    bkva bkvaVar2 = bfsbVar.bo;
                                                    if (bkvaVar2 != null) {
                                                        bkvaVar2.aA(3, "receive_time");
                                                        jArr = bkvaVar2.d;
                                                    } else {
                                                        jArr = null;
                                                    }
                                                    bkva bkvaVar3 = bfsbVar.bo;
                                                    if (bkvaVar3 != null) {
                                                        bkvaVar3.aA(4, "read_time");
                                                        jArr2 = bkvaVar3.e;
                                                    } else {
                                                        jArr2 = null;
                                                    }
                                                    ekgb<ResolvedRecipient> ekgbVar3 = ((alwv) ajltVar).e;
                                                    ArrayList arrayList5 = new ArrayList(fcva.p(ekgbVar3, 10));
                                                    for (ResolvedRecipient resolvedRecipient2 : ekgbVar3) {
                                                        String str3 = resolvedRecipient2.F().a;
                                                        str3.getClass();
                                                        arrayList5.add(new fcti(Long.valueOf(Long.parseLong(str3)), resolvedRecipient2));
                                                    }
                                                    ekgp ekgpVarD2 = ekfv.d(arrayList5);
                                                    alxnVar2 = new alxn((alxr) obj2, ((alxr) obj2).b(ekgpVarD2, jArrF, jArr), ((alxr) obj2).b(ekgpVarD2, jArrF, jArr2));
                                                    alxnVar = alxnVar2;
                                                    sb3.append(alxnVar);
                                                }
                                                int i3 = ekgb.d;
                                                ekgb ekgbVar4 = ekoe.a;
                                                ekgbVar4.getClass();
                                                ekgbVar4.getClass();
                                                alxnVar = new alxn((alxr) obj2, ekgbVar4, ekgbVar4);
                                                sb3.append(alxnVar);
                                            } finally {
                                                try {
                                                    throw th;
                                                } finally {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            j = jE;
                            if (j > 0) {
                            }
                            ajmcVar2 = ((alwv) ajltVar).c;
                            if (!(ajmcVar2 instanceof ajlr)) {
                            }
                        }
                        fczl.a(brapVarA2, null);
                        ((StringBuilder) sb).append(sb3.toString());
                        if (((alxr) obj2).b.q()) {
                            ((StringBuilder) sb).append("\n\n");
                            final StringBuilder sb4 = new StringBuilder();
                            MessageId messageId2 = ((alwv) ajltVar).a;
                            MessageIdType messageIdTypeD = alxr.d(messageId2);
                            brdr brdrVarD = MessagesTable.d();
                            brdrVarD.e(new Function() { // from class: amfu
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj5) {
                                    bran branVar = (bran) obj5;
                                    branVar.getClass();
                                    brao braoVar = branVar.af;
                                    return new brao[]{branVar.a, branVar.k, branVar.J, branVar.d, branVar.i, branVar.O, branVar.M, branVar.ae, branVar.an, branVar.C, branVar.x, braoVar, branVar.I, branVar.e, braoVar, branVar.t, branVar.o, branVar.ar, branVar.aq};
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            brdrVarD.A("MessageQueryHelper.getDebugMessageDetailsData");
                            brec brecVar = new brec();
                            brecVar.p(messageIdTypeD);
                            brdrVarD.g(brecVar);
                            brap brapVar4 = (brap) brdrVarD.b().p();
                            try {
                                if (brapVar4.moveToFirst()) {
                                    Context context4 = ((alxr) obj2).a;
                                    sb4.append(context4.getString(R.string.debug_label));
                                    sb4.append('\n');
                                    sb4.append(context4.getString(R.string.message_id_label));
                                    sb4.append(messageId2.a());
                                    sb4.append('\n');
                                    sb4.append("Encryption Protocol: " + brapVar4.t());
                                    sb4.append('\n');
                                    sb4.append("Bugle Message Persistence id: ");
                                    Optional optionalC = brapVar4.C();
                                    if (true != optionalC.isPresent()) {
                                        optionalC = null;
                                    }
                                    sb4.append(optionalC != null ? optionalC.get() : ((alxr) obj2).m);
                                    sb4.append('\n');
                                    sb4.append(context4.getString(R.string.rcs_message_id_label));
                                    brap brapVar5 = brapVar4.getCount() > 0 ? brapVar4 : null;
                                    if (brapVar5 == null || (str = brapVar5.r().b) == null) {
                                        str = ((alxr) obj2).m;
                                    }
                                    sb4.append(str);
                                    sb4.append('\n');
                                    sb4.append(context4.getString(R.string.xms_transport_label));
                                    Object objS = brapVar4.s();
                                    if (objS == null) {
                                        objS = ((alxr) obj2).m;
                                    }
                                    sb4.append(objS);
                                    sb4.append('\n');
                                    sb4.append(context4.getString(R.string.web_id_label));
                                    brap brapVar6 = brapVar4.getCount() > 0 ? brapVar4 : null;
                                    if (brapVar6 == null || (strK = brapVar6.K()) == null) {
                                        strK = ((alxr) obj2).m;
                                    }
                                    sb4.append(strK);
                                    sb4.append('\n');
                                    sb4.append(context4.getString(R.string.cms_id_label));
                                    brap brapVar7 = brapVar4.getCount() > 0 ? brapVar4 : null;
                                    if (brapVar7 == null || (strE = brapVar7.E()) == null) {
                                        strE = ((alxr) obj2).m;
                                    }
                                    sb4.append(strE);
                                    sb4.append('\n');
                                    sb4.append(context4.getString(R.string.cms_lifecycle_label));
                                    Object objU = brapVar4.u();
                                    if (objU == null) {
                                        objU = ((alxr) obj2).m;
                                    }
                                    sb4.append(objU);
                                    sb4.append('\n');
                                    sb4.append(context4.getString(R.string.status_label));
                                    sb4.append(brapVar4.i());
                                    sb4.append('\n');
                                    sb4.append(context4.getString(R.string.result_code_label));
                                    brap brapVar8 = brapVar4.getCount() > 0 ? brapVar4 : null;
                                    sb4.append(brapVar8 != null ? Integer.valueOf(brapVar8.f()) : ((alxr) obj2).m);
                                    sb4.append('\n');
                                    sb4.append(context4.getString(R.string.error_code_label));
                                    sb4.append(brapVar4.g());
                                    sb4.append('\n');
                                    sb4.append(context4.getString(R.string.content_type_label));
                                    sb4.append(((alwv) ajltVar).d.b());
                                    sb4.append('\n');
                                    sb4.append(context4.getString(R.string.telephony_uri_label));
                                    sb4.append(brapVar4.e());
                                    sb4.append('\n');
                                    sb4.append(context4.getString(R.string.conversation_id_label));
                                    ConversationId conversationId = ((alwv) ajltVar).b;
                                    sb4.append(conversationId.b());
                                    sb4.append('\n');
                                    sb4.append(context4.getString(R.string.conversation_participants_label));
                                    boolean z = ajltVar instanceof alwv;
                                    if (z) {
                                        sb4.append(alxr.e((alwv) ajltVar, true));
                                        sb4.append('\n');
                                    }
                                    sb4.append(context4.getString(R.string.rcs_session_id));
                                    sb4.append(brapVar4.k());
                                    sb4.append('\n');
                                    sb4.append(context4.getString(R.string.rcs_msisdn));
                                    brap brapVar9 = brapVar4.getCount() > 0 ? brapVar4 : null;
                                    if (brapVar9 == null || (strJ = brapVar9.J()) == null) {
                                        strJ = ((alxr) obj2).m;
                                    }
                                    sb4.append(strJ);
                                    sb4.append('\n');
                                    sb4.append(context4.getString(R.string.self_participant_label));
                                    ajmc ajmcVar3 = ((alwv) ajltVar).c;
                                    String string3 = "";
                                    if (ajmcVar3 instanceof ajmq) {
                                        strP = ((ajmq) ajmcVar3).c().p();
                                        if (strP == null) {
                                            strP = "";
                                        }
                                        sb4.append(strP);
                                        sb4.append('\n');
                                        sb4.append(context4.getString(R.string.content_location_uri));
                                        brapVar3 = brapVar4.getCount() <= 0 ? brapVar4 : null;
                                        if (brapVar3 != null || (strF = brapVar3.F()) == null) {
                                            String strF = ((alxr) obj2).m;
                                        }
                                        sb4.append(strF);
                                        sb4.append('\n');
                                        sb4.append(context4.getString(R.string.logging_id));
                                        objQ = ajltVar.q();
                                        if (objQ == null) {
                                            objQ = ((alxr) obj2).m;
                                        }
                                        sb4.append(objQ);
                                        sb4.append('\n');
                                        sb4.append(context4.getString(R.string.participants_recipient_ids));
                                        if (z) {
                                            StringBuilder sb5 = new StringBuilder();
                                            sb5.append("[");
                                            ekqh it3 = ((alwv) ajltVar).e.iterator();
                                            it3.getClass();
                                            while (it3.hasNext()) {
                                                ResolvedRecipient resolvedRecipient3 = (ResolvedRecipient) it3.next();
                                                sb5.append(" ");
                                                sb5.append(resolvedRecipient3.F().a);
                                            }
                                            sb5.append(" ]");
                                            sb4.append(sb5.toString());
                                            sb4.append('\n');
                                        }
                                        bael baelVar = ((alxr) obj2).c;
                                        final ConversationIdType conversationIdTypeB = barn.b(conversationId.b());
                                        bgvg bgvgVarA2 = baelVar.a.a();
                                        bgvgVarA2.A("+getExtraConversationData");
                                        bgvgVarA2.d(new Function() { // from class: baef
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj5) {
                                                bguz bguzVar = (bguz) obj5;
                                                return new bgva[]{bguzVar.n, bguzVar.m, bguzVar.g, bguzVar.k, bguzVar.j};
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        });
                                        bgvgVarA2.f(new Function() { // from class: baeg
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj5) {
                                                bgvk bgvkVar2 = (bgvk) obj5;
                                                bgvkVar2.ap(new dqpj("conversations._id", 1, Long.valueOf(barn.a(conversationIdTypeB))));
                                                return bgvkVar2;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        });
                                        bgvbVar = (bgvb) bgvgVarA2.b().p();
                                        try {
                                            if (bgvbVar.moveToFirst()) {
                                                sb4.append(context4.getString(R.string.rcs_group_id));
                                                sb4.append(bgvbVar.p());
                                                sb4.append('\n');
                                                sb4.append(context4.getString(R.string.sms_message_uri));
                                                sb4.append(bgvbVar.h());
                                                sb4.append('\n');
                                            }
                                            fczl.a(bgvbVar, null);
                                            ConversationIdType conversationIdTypeB2 = barn.b(((alwv) ajltVar).b.b());
                                            botb botbVarE = botm.e();
                                            botbVarE.f(new Function() { // from class: amft
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj5) {
                                                    bopp boppVar = (bopp) obj5;
                                                    return new bopq[]{boppVar.a, boppVar.b};
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            });
                                            botbVarE.A("MessageQueryHelper.getExtraConversationData");
                                            botl botlVar = new botl();
                                            botlVar.r(conversationIdTypeB2);
                                            botbVarE.h(botlVar);
                                            boprVar = (bopr) botbVarE.b().p();
                                            try {
                                                if (boprVar.moveToFirst()) {
                                                    sb4.append(((alxr) obj2).a.getString(R.string.telephony_thread_id));
                                                    cnqj cnqjVarK = boprVar.k();
                                                    if (true != cnqjVarK.c()) {
                                                        cnqjVarK = null;
                                                    }
                                                    if (cnqjVarK == null) {
                                                        sb4.append(((alxr) obj2).m);
                                                    } else {
                                                        sb4.append(cnqjVarK.a());
                                                        cmqj cmqjVar = ((alxr) obj2).d;
                                                        Optional optionalAj = cmqjVar.aj(cnqjVarK);
                                                        final alxr alxrVar4 = (alxr) obj2;
                                                        final fdap fdapVar2 = new fdap() { // from class: alxl
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.fdap
                                                            public final Object invoke(Object obj5) {
                                                                ekgb ekgbVar5 = (ekgb) obj5;
                                                                ekgbVar5.getClass();
                                                                StringBuilder sb6 = sb4;
                                                                sb6.append('\n');
                                                                sb6.append(alxrVar4.a.getString(R.string.group_canonical_address));
                                                                StringBuilder sb7 = new StringBuilder("[");
                                                                ekqh it4 = ekgbVar5.iterator();
                                                                it4.getClass();
                                                                while (it4.hasNext()) {
                                                                    alqm alqmVar = (alqm) it4.next();
                                                                    sb7.append(" ");
                                                                    sb7.append(alqmVar.n());
                                                                }
                                                                sb7.append(" ]");
                                                                sb6.append(sb7.toString());
                                                                return fctx.a;
                                                            }
                                                        };
                                                        optionalAj.ifPresent(new Consumer() { // from class: alxm
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // java.util.function.Consumer
                                                            /* renamed from: accept */
                                                            public final void z(Object obj5) {
                                                                fdapVar2.invoke(obj5);
                                                            }

                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                                return Consumer$CC.$default$andThen(this, consumer);
                                                            }
                                                        });
                                                    }
                                                }
                                                fczl.a(boprVar, null);
                                                MessageIdType messageIdTypeD2 = alxr.d(((alwv) ajltVar).a);
                                                bsje bsjeVarC = PartsTable.c();
                                                bsjeVarC.e(new Function() { // from class: amga
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    /* renamed from: andThen */
                                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                                        return Function$CC.$default$andThen(this, function);
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // java.util.function.Function
                                                    public final Object apply(Object obj5) {
                                                        bsgr bsgrVar = (bsgr) obj5;
                                                        bsgrVar.getClass();
                                                        return new bsgs[]{bsgrVar.a, bsgrVar.e, bsgrVar.C, bsgrVar.L, bsgrVar.A, bsgrVar.K, bsgrVar.X};
                                                    }

                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    public final /* synthetic */ Function compose(Function function) {
                                                        return Function$CC.$default$compose(this, function);
                                                    }
                                                });
                                                bsjeVarC.A("MessageQueryHelper.getPartsDataForMessageDetails");
                                                bsjl bsjlVar = new bsjl();
                                                bsjlVar.n(messageIdTypeD2);
                                                bsjeVarC.g(bsjlVar);
                                                bsgtVar = (bsgt) bsjeVarC.b().p();
                                                try {
                                                    if (bsgtVar.moveToFirst()) {
                                                        sb4.append('\n');
                                                        Context context5 = ((alxr) obj2).a;
                                                        sb4.append(context5.getString(R.string.content_uri));
                                                        sb4.append(bsgtVar.i());
                                                        sb4.append('\n');
                                                        sb4.append(context5.getString(R.string.cms_full_size_blob_id));
                                                        sb4.append(bsgtVar.n());
                                                        sb4.append('\n');
                                                        sb4.append(context5.getString(R.string.cms_compressed_blob_id));
                                                        sb4.append(bsgtVar.m());
                                                        sb4.append('\n');
                                                        sb4.append(context5.getString(R.string.ditto_full_size_blob_id));
                                                        sb4.append(bsgtVar.l());
                                                        sb4.append('\n');
                                                        sb4.append(context5.getString(R.string.ditto_compressed_blob_id));
                                                        sb4.append(bsgtVar.o());
                                                        sb4.append('\n');
                                                        if (((alxr) obj2).j.a()) {
                                                            sb4.append(context5.getString(R.string.outgoing_file_processing_id));
                                                            String strB = athg.b(bsgtVar.j());
                                                            if (strB == null) {
                                                                strB = ((alxr) obj2).m;
                                                            }
                                                            sb4.append(strB);
                                                        }
                                                    }
                                                    fczl.a(bsgtVar, null);
                                                    ajmcVar = ((alwv) ajltVar).c;
                                                    if (ajmcVar instanceof ajlr) {
                                                        obj3 = obj2;
                                                    } else {
                                                        int iB = ((ajlr) ajmcVar).b().b();
                                                        MessageIdType messageIdTypeD3 = alxr.d(((alwv) ajltVar).a);
                                                        StringBuilder sb6 = new StringBuilder();
                                                        baxl baxlVar = ((alxr) obj2).f;
                                                        Map mapB = baxlVar.b(messageIdTypeD3);
                                                        if (!mapB.isEmpty()) {
                                                            sb6.append("\n\n--Received Message Info--\n");
                                                        }
                                                        bvds[] bvdsVarArrValues = bvds.values();
                                                        int length = bvdsVarArrValues.length;
                                                        obj3 = obj2;
                                                        int i4 = 0;
                                                        while (i4 < length) {
                                                            int i5 = i4;
                                                            bvds bvdsVar = bvdsVarArrValues[i5];
                                                            if (!mapB.containsKey(bvdsVar) || (list = (List) mapB.get(bvdsVar)) == null || list.isEmpty()) {
                                                                bvdsVarArr = bvdsVarArrValues;
                                                            } else {
                                                                bvdsVarArr = bvdsVarArrValues;
                                                                if (((CharSequence) list.get(0)).length() > 0) {
                                                                    sb6.append(bvdsVar.name());
                                                                    sb6.append(": ");
                                                                    sb6.append(fcva.aF(list, null, null, null, null, 63));
                                                                    sb6.append('\n');
                                                                }
                                                            }
                                                            i4 = i5 + 1;
                                                            bvdsVarArrValues = bvdsVarArr;
                                                        }
                                                        sb4.append(sb6.toString());
                                                        StringBuilder sb7 = new StringBuilder();
                                                        ekgb ekgbVarA2 = baxlVar.a(messageIdTypeD3);
                                                        ekgbVarA2.getClass();
                                                        if (!ekgbVarA2.isEmpty()) {
                                                            baxj baxjVar = (baxj) ekgbVarA2.get(0);
                                                            sb7.append("TRANSPORT_PROTOCOL: ");
                                                            sb7.append(baxjVar.a().name());
                                                            sb7.append('\n');
                                                            String strS2 = ((alxr) obj3).g.h(iB).s();
                                                            strS2.getClass();
                                                            ekqg ekqgVarListIterator = baxjVar.b().keySet().listIterator();
                                                            ekqgVarListIterator.getClass();
                                                            while (ekqgVarListIterator.hasNext()) {
                                                                String str4 = (String) ekqgVarListIterator.next();
                                                                String str5 = (String) baxjVar.b().get(str4);
                                                                if (str5 != null && str5.length() != 0 && !ejuf.e(strS2, str5) && !ejuf.e("auto", str5)) {
                                                                    sb7.append(str4);
                                                                    sb7.append(": ");
                                                                    sb7.append((String) baxjVar.b().get(str4));
                                                                    sb7.append('\n');
                                                                }
                                                            }
                                                            string3 = sb7.toString();
                                                        }
                                                        sb4.append(string3);
                                                    }
                                                    sb2 = new StringBuilder();
                                                    cseb csebVar = ((alxr) obj3).i;
                                                    MessageIdType messageIdTypeD4 = alxr.d(((alwv) ajltVar).a);
                                                    final cspi cspiVar = new cspi(messageIdTypeD4);
                                                    eieu eieuVarH = eiiy.h("SpamDatabaseOperations#getSpamDetailsForMessage");
                                                    try {
                                                        ecem.b();
                                                        bqqz bqqzVarA = bqrg.a();
                                                        bqqzVarA.A("SpamDatabaseOperations#getSpamDetailsForMessage");
                                                        bqqzVarA.c(new Function() { // from class: csqc
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // java.util.function.Function
                                                            /* renamed from: andThen */
                                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                                return Function$CC.$default$andThen(this, function);
                                                            }

                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // java.util.function.Function
                                                            public final Object apply(Object obj5) {
                                                                bqrf bqrfVar = (bqrf) obj5;
                                                                bqrfVar.c(((cspi) cspiVar).a);
                                                                return bqrfVar;
                                                            }

                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            public final /* synthetic */ Function compose(Function function) {
                                                                return Function$CC.$default$compose(this, function);
                                                            }
                                                        });
                                                        ekgb<bqou> ekgbVarZ = bqqzVarA.b().z();
                                                        ekgbVarZ.getClass();
                                                        fczl.a(eieuVarH, null);
                                                        ArrayList arrayList6 = new ArrayList(fcva.p(ekgbVarZ, 10));
                                                        for (bqou bqouVar : ekgbVarZ) {
                                                            bqouVar.getClass();
                                                            ekfw ekfwVar = new ekfw();
                                                            bqqa bqqaVar = bqrg.b;
                                                            String strD = bqqaVar.d.d();
                                                            String str6 = csebVar.b;
                                                            csdl csdlVar = csdl.a;
                                                            cseb csebVar2 = csebVar;
                                                            ekfwVar.h(strD + str6 + csdk.a(bqouVar.o()).name());
                                                            ekfwVar.h(bqqaVar.e.d() + str6 + bqouVar.k());
                                                            ekfwVar.h(bqqaVar.f.d() + str6 + bqouVar.s().name());
                                                            ekgb ekgbVarG = ekfwVar.g();
                                                            ekgbVarG.getClass();
                                                            arrayList6.add(ekgbVarG);
                                                            csebVar = csebVar2;
                                                        }
                                                        ekgbVarA = ekfv.a(arrayList6);
                                                        sb2.append("\n\n--Begin Spam Verdict Info--\n");
                                                        it = ekgbVarA.iterator();
                                                        it.getClass();
                                                        while (it.hasNext()) {
                                                            ekqh it4 = ((ekgb) it.next()).iterator();
                                                            it4.getClass();
                                                            while (it4.hasNext()) {
                                                                sb2.append((String) it4.next());
                                                                sb2.append('\n');
                                                            }
                                                            sb2.append('\n');
                                                        }
                                                        if (ekgbVarA.isEmpty()) {
                                                            sb2.append("No Info Found\n");
                                                        }
                                                        sb2.append("--End Spam Verdict Info--\n");
                                                        sb4.append(sb2.toString());
                                                    } finally {
                                                    }
                                                } finally {
                                                }
                                            } finally {
                                            }
                                        } finally {
                                        }
                                    } else {
                                        if (ajmcVar3 instanceof ajlr) {
                                            strP = ((ajlr) ajmcVar3).b().p();
                                            if (strP == null) {
                                                strP = "";
                                            }
                                        } else {
                                            strP = ((alxr) obj2).m;
                                        }
                                        sb4.append(strP);
                                        sb4.append('\n');
                                        sb4.append(context4.getString(R.string.content_location_uri));
                                        if (brapVar4.getCount() <= 0) {
                                        }
                                        if (brapVar3 != null) {
                                            String strF2 = ((alxr) obj2).m;
                                            sb4.append(strF2);
                                            sb4.append('\n');
                                            sb4.append(context4.getString(R.string.logging_id));
                                            objQ = ajltVar.q();
                                            if (objQ == null) {
                                            }
                                            sb4.append(objQ);
                                            sb4.append('\n');
                                            sb4.append(context4.getString(R.string.participants_recipient_ids));
                                            if (z) {
                                            }
                                            bael baelVar2 = ((alxr) obj2).c;
                                            final ConversationIdType conversationIdTypeB3 = barn.b(conversationId.b());
                                            bgvg bgvgVarA22 = baelVar2.a.a();
                                            bgvgVarA22.A("+getExtraConversationData");
                                            bgvgVarA22.d(new Function() { // from class: baef
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj5) {
                                                    bguz bguzVar = (bguz) obj5;
                                                    return new bgva[]{bguzVar.n, bguzVar.m, bguzVar.g, bguzVar.k, bguzVar.j};
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            });
                                            bgvgVarA22.f(new Function() { // from class: baeg
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj5) {
                                                    bgvk bgvkVar2 = (bgvk) obj5;
                                                    bgvkVar2.ap(new dqpj("conversations._id", 1, Long.valueOf(barn.a(conversationIdTypeB3))));
                                                    return bgvkVar2;
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            });
                                            bgvbVar = (bgvb) bgvgVarA22.b().p();
                                            if (bgvbVar.moveToFirst()) {
                                            }
                                            fczl.a(bgvbVar, null);
                                            ConversationIdType conversationIdTypeB22 = barn.b(((alwv) ajltVar).b.b());
                                            botb botbVarE2 = botm.e();
                                            botbVarE2.f(new Function() { // from class: amft
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj5) {
                                                    bopp boppVar = (bopp) obj5;
                                                    return new bopq[]{boppVar.a, boppVar.b};
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            });
                                            botbVarE2.A("MessageQueryHelper.getExtraConversationData");
                                            botl botlVar2 = new botl();
                                            botlVar2.r(conversationIdTypeB22);
                                            botbVarE2.h(botlVar2);
                                            boprVar = (bopr) botbVarE2.b().p();
                                            if (boprVar.moveToFirst()) {
                                            }
                                            fczl.a(boprVar, null);
                                            MessageIdType messageIdTypeD22 = alxr.d(((alwv) ajltVar).a);
                                            bsje bsjeVarC2 = PartsTable.c();
                                            bsjeVarC2.e(new Function() { // from class: amga
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj5) {
                                                    bsgr bsgrVar = (bsgr) obj5;
                                                    bsgrVar.getClass();
                                                    return new bsgs[]{bsgrVar.a, bsgrVar.e, bsgrVar.C, bsgrVar.L, bsgrVar.A, bsgrVar.K, bsgrVar.X};
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            });
                                            bsjeVarC2.A("MessageQueryHelper.getPartsDataForMessageDetails");
                                            bsjl bsjlVar2 = new bsjl();
                                            bsjlVar2.n(messageIdTypeD22);
                                            bsjeVarC2.g(bsjlVar2);
                                            bsgtVar = (bsgt) bsjeVarC2.b().p();
                                            if (bsgtVar.moveToFirst()) {
                                            }
                                            fczl.a(bsgtVar, null);
                                            ajmcVar = ((alwv) ajltVar).c;
                                            if (ajmcVar instanceof ajlr) {
                                            }
                                            sb2 = new StringBuilder();
                                            cseb csebVar3 = ((alxr) obj3).i;
                                            MessageIdType messageIdTypeD42 = alxr.d(((alwv) ajltVar).a);
                                            final csnz cspiVar2 = new cspi(messageIdTypeD42);
                                            eieu eieuVarH2 = eiiy.h("SpamDatabaseOperations#getSpamDetailsForMessage");
                                            ecem.b();
                                            bqqz bqqzVarA2 = bqrg.a();
                                            bqqzVarA2.A("SpamDatabaseOperations#getSpamDetailsForMessage");
                                            bqqzVarA2.c(new Function() { // from class: csqc
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj5) {
                                                    bqrf bqrfVar = (bqrf) obj5;
                                                    bqrfVar.c(((cspi) cspiVar2).a);
                                                    return bqrfVar;
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            });
                                            ekgb<bqou> ekgbVarZ2 = bqqzVarA2.b().z();
                                            ekgbVarZ2.getClass();
                                            fczl.a(eieuVarH2, null);
                                            ArrayList arrayList62 = new ArrayList(fcva.p(ekgbVarZ2, 10));
                                            while (r0.hasNext()) {
                                            }
                                            ekgbVarA = ekfv.a(arrayList62);
                                            sb2.append("\n\n--Begin Spam Verdict Info--\n");
                                            it = ekgbVarA.iterator();
                                            it.getClass();
                                            while (it.hasNext()) {
                                            }
                                            if (ekgbVarA.isEmpty()) {
                                            }
                                            sb2.append("--End Spam Verdict Info--\n");
                                            sb4.append(sb2.toString());
                                        }
                                    }
                                }
                                fczl.a(brapVar4, null);
                                ((StringBuilder) sb).append(sb4.toString());
                            } finally {
                            }
                        }
                    }
                    r9 = brapVarA;
                    String string4 = ((StringBuilder) sb).toString();
                    string4.getClass();
                    fczl.a(r9, null);
                    return string4;
                } catch (Throwable th2) {
                    th = th2;
                    brapVar2 = brapVarA;
                    throw th;
                }
            }
            Object obj5 = this.d;
            Object obj6 = this.c;
            r9 = this.b;
            sb = this.a;
            try {
                fctl.b(obj);
                objC = obj;
                ajltVar2 = obj5;
                obj4 = obj6;
                brapVar = r9;
            } catch (Throwable th3) {
                th = th3;
                brapVar2 = r9;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(brapVar2, th);
                    throw th4;
                }
            }
            if (brapVarA2.moveToFirst()) {
            }
            fczl.a(brapVarA2, null);
            ((StringBuilder) sb).append(sb3.toString());
            if (((alxr) obj2).b.q()) {
            }
            r9 = brapVarA;
            String string42 = ((StringBuilder) sb).toString();
            string42.getClass();
            fczl.a(r9, null);
            return string42;
        } finally {
        }
        ekgb ekgbVar5 = (ekgb) objC;
        ekgbVar5.getClass();
        if (!ekgbVar5.isEmpty()) {
            StringBuilder sb8 = new StringBuilder();
            int size = ekgbVar5.size();
            int i6 = 0;
            while (i6 < size) {
                amvr amvrVarG = ((ajlt) ekgbVar5.get(i6)).g();
                if (amvrVarG instanceof amwf) {
                    if (i6 == 0) {
                        sb8.append(((alxr) obj4).a.getString(R.string.original_message_title));
                    } else {
                        sb8.append(((alxr) obj4).a.getString(R.string.edited_message_title));
                    }
                    sb8.append("\"" + ((amwf) amvrVarG).c() + "\"");
                    sb8.append('\n');
                } else if (i6 == 1) {
                    sb8.append(((alxr) obj4).a.getString(R.string.attachment_changed_message_title));
                    sb8.append('\n');
                    i6 = 1;
                }
                i6++;
            }
            sb8.append('\n');
            ((StringBuilder) sb).append(sb8.toString());
        }
        brapVarA = brapVar;
        ajltVar = ajltVar2;
        obj2 = obj4;
        final StringBuilder sb32 = new StringBuilder();
        brapVarA2 = amgb.a(alxr.d(((alwv) ajltVar).a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new alxp(this.f, this.g, fcxyVar);
    }
}
