package com.google.android.libraries.hats20;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.apps.messaging.R;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import defpackage.a;
import defpackage.cg;
import defpackage.drgw;
import defpackage.drgx;
import defpackage.drgy;
import defpackage.drhh;
import defpackage.drhq;
import defpackage.drhw;
import defpackage.drhx;
import defpackage.dric;
import defpackage.drih;
import defpackage.eg;
import defpackage.ekgb;
import defpackage.ekoe;
import defpackage.erwq;
import defpackage.erwr;
import defpackage.erwt;
import defpackage.erwu;
import defpackage.erwx;
import defpackage.erwy;
import defpackage.erxc;
import defpackage.erxd;
import defpackage.erxe;
import defpackage.etdg;
import defpackage.etdh;
import defpackage.evpz;
import defpackage.evsn;
import defpackage.evsx;
import defpackage.evtg;
import defpackage.fr;
import defpackage.iy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class ShowSurveyActivity extends iy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eg, defpackage.abi, android.app.Activity
    protected final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        drhw.c().a().a();
        finish();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v17, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r2v22, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r3v26, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r3v34, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r4v38, resolved type: E */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0409 A[Catch: drhx -> 0x0819, drhx | JSONException -> 0x081b, all -> 0x087c, TryCatch #5 {, blocks: (B:16:0x0071, B:18:0x0077, B:19:0x007e, B:21:0x0081, B:25:0x008f, B:27:0x00a5, B:29:0x00ac, B:33:0x00d8, B:35:0x00e7, B:316:0x0869, B:36:0x00f8, B:38:0x0114, B:40:0x0121, B:43:0x0129, B:44:0x0147, B:46:0x0153, B:48:0x0163, B:88:0x026b, B:49:0x017e, B:87:0x025b, B:82:0x01fb, B:83:0x020e, B:84:0x0221, B:85:0x0234, B:86:0x0247, B:89:0x0277, B:91:0x0283, B:93:0x028b, B:94:0x02a1, B:96:0x02a9, B:98:0x02b1, B:99:0x02ca, B:101:0x02d6, B:102:0x02ef, B:104:0x0347, B:106:0x034f, B:107:0x0374, B:109:0x037a, B:138:0x03f4, B:140:0x0409, B:146:0x042c, B:148:0x0434, B:161:0x04a0, B:163:0x04af, B:164:0x04b5, B:166:0x04c2, B:172:0x04e3, B:174:0x04f2, B:175:0x04f8, B:193:0x05a7, B:195:0x05b5, B:209:0x05e7, B:197:0x05c1, B:201:0x05d0, B:203:0x05d4, B:204:0x05d6, B:208:0x05de, B:180:0x050e, B:182:0x054e, B:185:0x0555, B:186:0x055d, B:188:0x0563, B:189:0x0573, B:191:0x0582, B:192:0x0588, B:167:0x04c5, B:168:0x04cb, B:170:0x04d1, B:171:0x04df, B:149:0x043b, B:150:0x0443, B:153:0x044b, B:155:0x0451, B:159:0x045f, B:160:0x049a, B:141:0x0410, B:142:0x0418, B:144:0x041e, B:145:0x0428, B:133:0x03dd, B:134:0x03ed, B:210:0x0627, B:212:0x0638, B:213:0x063e, B:215:0x064c, B:218:0x0655, B:220:0x065d, B:222:0x066d, B:227:0x067c, B:238:0x0699, B:256:0x06d7, B:243:0x06a5, B:245:0x06a9, B:246:0x06ab, B:248:0x06b9, B:250:0x06bd, B:251:0x06bf, B:254:0x06cf, B:255:0x06d6, B:234:0x0689, B:236:0x0691, B:257:0x06dd, B:258:0x06fc, B:259:0x06fd, B:260:0x071c, B:261:0x071d, B:262:0x073c, B:263:0x073d, B:272:0x0777, B:277:0x0780, B:290:0x0804, B:291:0x080f, B:280:0x0797, B:282:0x07a5, B:284:0x07cd, B:285:0x07d6, B:287:0x0800, B:286:0x07f9, B:268:0x0768, B:293:0x0811, B:294:0x0818, B:301:0x082b, B:302:0x0832, B:298:0x081c, B:299:0x0829, B:303:0x0833, B:304:0x083a, B:306:0x083c, B:307:0x0849, B:310:0x084c, B:311:0x0855, B:313:0x0857, B:314:0x0867, B:30:0x00ca, B:32:0x00d5, B:319:0x086c, B:320:0x086f, B:321:0x0870, B:322:0x0877, B:26:0x0097), top: B:335:0x0071, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0410 A[Catch: drhx -> 0x0819, drhx | JSONException -> 0x081b, all -> 0x087c, TryCatch #5 {, blocks: (B:16:0x0071, B:18:0x0077, B:19:0x007e, B:21:0x0081, B:25:0x008f, B:27:0x00a5, B:29:0x00ac, B:33:0x00d8, B:35:0x00e7, B:316:0x0869, B:36:0x00f8, B:38:0x0114, B:40:0x0121, B:43:0x0129, B:44:0x0147, B:46:0x0153, B:48:0x0163, B:88:0x026b, B:49:0x017e, B:87:0x025b, B:82:0x01fb, B:83:0x020e, B:84:0x0221, B:85:0x0234, B:86:0x0247, B:89:0x0277, B:91:0x0283, B:93:0x028b, B:94:0x02a1, B:96:0x02a9, B:98:0x02b1, B:99:0x02ca, B:101:0x02d6, B:102:0x02ef, B:104:0x0347, B:106:0x034f, B:107:0x0374, B:109:0x037a, B:138:0x03f4, B:140:0x0409, B:146:0x042c, B:148:0x0434, B:161:0x04a0, B:163:0x04af, B:164:0x04b5, B:166:0x04c2, B:172:0x04e3, B:174:0x04f2, B:175:0x04f8, B:193:0x05a7, B:195:0x05b5, B:209:0x05e7, B:197:0x05c1, B:201:0x05d0, B:203:0x05d4, B:204:0x05d6, B:208:0x05de, B:180:0x050e, B:182:0x054e, B:185:0x0555, B:186:0x055d, B:188:0x0563, B:189:0x0573, B:191:0x0582, B:192:0x0588, B:167:0x04c5, B:168:0x04cb, B:170:0x04d1, B:171:0x04df, B:149:0x043b, B:150:0x0443, B:153:0x044b, B:155:0x0451, B:159:0x045f, B:160:0x049a, B:141:0x0410, B:142:0x0418, B:144:0x041e, B:145:0x0428, B:133:0x03dd, B:134:0x03ed, B:210:0x0627, B:212:0x0638, B:213:0x063e, B:215:0x064c, B:218:0x0655, B:220:0x065d, B:222:0x066d, B:227:0x067c, B:238:0x0699, B:256:0x06d7, B:243:0x06a5, B:245:0x06a9, B:246:0x06ab, B:248:0x06b9, B:250:0x06bd, B:251:0x06bf, B:254:0x06cf, B:255:0x06d6, B:234:0x0689, B:236:0x0691, B:257:0x06dd, B:258:0x06fc, B:259:0x06fd, B:260:0x071c, B:261:0x071d, B:262:0x073c, B:263:0x073d, B:272:0x0777, B:277:0x0780, B:290:0x0804, B:291:0x080f, B:280:0x0797, B:282:0x07a5, B:284:0x07cd, B:285:0x07d6, B:287:0x0800, B:286:0x07f9, B:268:0x0768, B:293:0x0811, B:294:0x0818, B:301:0x082b, B:302:0x0832, B:298:0x081c, B:299:0x0829, B:303:0x0833, B:304:0x083a, B:306:0x083c, B:307:0x0849, B:310:0x084c, B:311:0x0855, B:313:0x0857, B:314:0x0867, B:30:0x00ca, B:32:0x00d5, B:319:0x086c, B:320:0x086f, B:321:0x0870, B:322:0x0877, B:26:0x0097), top: B:335:0x0071, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0434 A[Catch: drhx -> 0x0819, drhx | JSONException -> 0x081b, all -> 0x087c, TryCatch #5 {, blocks: (B:16:0x0071, B:18:0x0077, B:19:0x007e, B:21:0x0081, B:25:0x008f, B:27:0x00a5, B:29:0x00ac, B:33:0x00d8, B:35:0x00e7, B:316:0x0869, B:36:0x00f8, B:38:0x0114, B:40:0x0121, B:43:0x0129, B:44:0x0147, B:46:0x0153, B:48:0x0163, B:88:0x026b, B:49:0x017e, B:87:0x025b, B:82:0x01fb, B:83:0x020e, B:84:0x0221, B:85:0x0234, B:86:0x0247, B:89:0x0277, B:91:0x0283, B:93:0x028b, B:94:0x02a1, B:96:0x02a9, B:98:0x02b1, B:99:0x02ca, B:101:0x02d6, B:102:0x02ef, B:104:0x0347, B:106:0x034f, B:107:0x0374, B:109:0x037a, B:138:0x03f4, B:140:0x0409, B:146:0x042c, B:148:0x0434, B:161:0x04a0, B:163:0x04af, B:164:0x04b5, B:166:0x04c2, B:172:0x04e3, B:174:0x04f2, B:175:0x04f8, B:193:0x05a7, B:195:0x05b5, B:209:0x05e7, B:197:0x05c1, B:201:0x05d0, B:203:0x05d4, B:204:0x05d6, B:208:0x05de, B:180:0x050e, B:182:0x054e, B:185:0x0555, B:186:0x055d, B:188:0x0563, B:189:0x0573, B:191:0x0582, B:192:0x0588, B:167:0x04c5, B:168:0x04cb, B:170:0x04d1, B:171:0x04df, B:149:0x043b, B:150:0x0443, B:153:0x044b, B:155:0x0451, B:159:0x045f, B:160:0x049a, B:141:0x0410, B:142:0x0418, B:144:0x041e, B:145:0x0428, B:133:0x03dd, B:134:0x03ed, B:210:0x0627, B:212:0x0638, B:213:0x063e, B:215:0x064c, B:218:0x0655, B:220:0x065d, B:222:0x066d, B:227:0x067c, B:238:0x0699, B:256:0x06d7, B:243:0x06a5, B:245:0x06a9, B:246:0x06ab, B:248:0x06b9, B:250:0x06bd, B:251:0x06bf, B:254:0x06cf, B:255:0x06d6, B:234:0x0689, B:236:0x0691, B:257:0x06dd, B:258:0x06fc, B:259:0x06fd, B:260:0x071c, B:261:0x071d, B:262:0x073c, B:263:0x073d, B:272:0x0777, B:277:0x0780, B:290:0x0804, B:291:0x080f, B:280:0x0797, B:282:0x07a5, B:284:0x07cd, B:285:0x07d6, B:287:0x0800, B:286:0x07f9, B:268:0x0768, B:293:0x0811, B:294:0x0818, B:301:0x082b, B:302:0x0832, B:298:0x081c, B:299:0x0829, B:303:0x0833, B:304:0x083a, B:306:0x083c, B:307:0x0849, B:310:0x084c, B:311:0x0855, B:313:0x0857, B:314:0x0867, B:30:0x00ca, B:32:0x00d5, B:319:0x086c, B:320:0x086f, B:321:0x0870, B:322:0x0877, B:26:0x0097), top: B:335:0x0071, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x043b A[Catch: drhx -> 0x0819, drhx | JSONException -> 0x081b, all -> 0x087c, TryCatch #5 {, blocks: (B:16:0x0071, B:18:0x0077, B:19:0x007e, B:21:0x0081, B:25:0x008f, B:27:0x00a5, B:29:0x00ac, B:33:0x00d8, B:35:0x00e7, B:316:0x0869, B:36:0x00f8, B:38:0x0114, B:40:0x0121, B:43:0x0129, B:44:0x0147, B:46:0x0153, B:48:0x0163, B:88:0x026b, B:49:0x017e, B:87:0x025b, B:82:0x01fb, B:83:0x020e, B:84:0x0221, B:85:0x0234, B:86:0x0247, B:89:0x0277, B:91:0x0283, B:93:0x028b, B:94:0x02a1, B:96:0x02a9, B:98:0x02b1, B:99:0x02ca, B:101:0x02d6, B:102:0x02ef, B:104:0x0347, B:106:0x034f, B:107:0x0374, B:109:0x037a, B:138:0x03f4, B:140:0x0409, B:146:0x042c, B:148:0x0434, B:161:0x04a0, B:163:0x04af, B:164:0x04b5, B:166:0x04c2, B:172:0x04e3, B:174:0x04f2, B:175:0x04f8, B:193:0x05a7, B:195:0x05b5, B:209:0x05e7, B:197:0x05c1, B:201:0x05d0, B:203:0x05d4, B:204:0x05d6, B:208:0x05de, B:180:0x050e, B:182:0x054e, B:185:0x0555, B:186:0x055d, B:188:0x0563, B:189:0x0573, B:191:0x0582, B:192:0x0588, B:167:0x04c5, B:168:0x04cb, B:170:0x04d1, B:171:0x04df, B:149:0x043b, B:150:0x0443, B:153:0x044b, B:155:0x0451, B:159:0x045f, B:160:0x049a, B:141:0x0410, B:142:0x0418, B:144:0x041e, B:145:0x0428, B:133:0x03dd, B:134:0x03ed, B:210:0x0627, B:212:0x0638, B:213:0x063e, B:215:0x064c, B:218:0x0655, B:220:0x065d, B:222:0x066d, B:227:0x067c, B:238:0x0699, B:256:0x06d7, B:243:0x06a5, B:245:0x06a9, B:246:0x06ab, B:248:0x06b9, B:250:0x06bd, B:251:0x06bf, B:254:0x06cf, B:255:0x06d6, B:234:0x0689, B:236:0x0691, B:257:0x06dd, B:258:0x06fc, B:259:0x06fd, B:260:0x071c, B:261:0x071d, B:262:0x073c, B:263:0x073d, B:272:0x0777, B:277:0x0780, B:290:0x0804, B:291:0x080f, B:280:0x0797, B:282:0x07a5, B:284:0x07cd, B:285:0x07d6, B:287:0x0800, B:286:0x07f9, B:268:0x0768, B:293:0x0811, B:294:0x0818, B:301:0x082b, B:302:0x0832, B:298:0x081c, B:299:0x0829, B:303:0x0833, B:304:0x083a, B:306:0x083c, B:307:0x0849, B:310:0x084c, B:311:0x0855, B:313:0x0857, B:314:0x0867, B:30:0x00ca, B:32:0x00d5, B:319:0x086c, B:320:0x086f, B:321:0x0870, B:322:0x0877, B:26:0x0097), top: B:335:0x0071, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x04af A[Catch: drhx -> 0x0819, drhx | JSONException -> 0x081b, all -> 0x087c, TryCatch #5 {, blocks: (B:16:0x0071, B:18:0x0077, B:19:0x007e, B:21:0x0081, B:25:0x008f, B:27:0x00a5, B:29:0x00ac, B:33:0x00d8, B:35:0x00e7, B:316:0x0869, B:36:0x00f8, B:38:0x0114, B:40:0x0121, B:43:0x0129, B:44:0x0147, B:46:0x0153, B:48:0x0163, B:88:0x026b, B:49:0x017e, B:87:0x025b, B:82:0x01fb, B:83:0x020e, B:84:0x0221, B:85:0x0234, B:86:0x0247, B:89:0x0277, B:91:0x0283, B:93:0x028b, B:94:0x02a1, B:96:0x02a9, B:98:0x02b1, B:99:0x02ca, B:101:0x02d6, B:102:0x02ef, B:104:0x0347, B:106:0x034f, B:107:0x0374, B:109:0x037a, B:138:0x03f4, B:140:0x0409, B:146:0x042c, B:148:0x0434, B:161:0x04a0, B:163:0x04af, B:164:0x04b5, B:166:0x04c2, B:172:0x04e3, B:174:0x04f2, B:175:0x04f8, B:193:0x05a7, B:195:0x05b5, B:209:0x05e7, B:197:0x05c1, B:201:0x05d0, B:203:0x05d4, B:204:0x05d6, B:208:0x05de, B:180:0x050e, B:182:0x054e, B:185:0x0555, B:186:0x055d, B:188:0x0563, B:189:0x0573, B:191:0x0582, B:192:0x0588, B:167:0x04c5, B:168:0x04cb, B:170:0x04d1, B:171:0x04df, B:149:0x043b, B:150:0x0443, B:153:0x044b, B:155:0x0451, B:159:0x045f, B:160:0x049a, B:141:0x0410, B:142:0x0418, B:144:0x041e, B:145:0x0428, B:133:0x03dd, B:134:0x03ed, B:210:0x0627, B:212:0x0638, B:213:0x063e, B:215:0x064c, B:218:0x0655, B:220:0x065d, B:222:0x066d, B:227:0x067c, B:238:0x0699, B:256:0x06d7, B:243:0x06a5, B:245:0x06a9, B:246:0x06ab, B:248:0x06b9, B:250:0x06bd, B:251:0x06bf, B:254:0x06cf, B:255:0x06d6, B:234:0x0689, B:236:0x0691, B:257:0x06dd, B:258:0x06fc, B:259:0x06fd, B:260:0x071c, B:261:0x071d, B:262:0x073c, B:263:0x073d, B:272:0x0777, B:277:0x0780, B:290:0x0804, B:291:0x080f, B:280:0x0797, B:282:0x07a5, B:284:0x07cd, B:285:0x07d6, B:287:0x0800, B:286:0x07f9, B:268:0x0768, B:293:0x0811, B:294:0x0818, B:301:0x082b, B:302:0x0832, B:298:0x081c, B:299:0x0829, B:303:0x0833, B:304:0x083a, B:306:0x083c, B:307:0x0849, B:310:0x084c, B:311:0x0855, B:313:0x0857, B:314:0x0867, B:30:0x00ca, B:32:0x00d5, B:319:0x086c, B:320:0x086f, B:321:0x0870, B:322:0x0877, B:26:0x0097), top: B:335:0x0071, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x04c2 A[Catch: drhx -> 0x0819, drhx | JSONException -> 0x081b, all -> 0x087c, TryCatch #5 {, blocks: (B:16:0x0071, B:18:0x0077, B:19:0x007e, B:21:0x0081, B:25:0x008f, B:27:0x00a5, B:29:0x00ac, B:33:0x00d8, B:35:0x00e7, B:316:0x0869, B:36:0x00f8, B:38:0x0114, B:40:0x0121, B:43:0x0129, B:44:0x0147, B:46:0x0153, B:48:0x0163, B:88:0x026b, B:49:0x017e, B:87:0x025b, B:82:0x01fb, B:83:0x020e, B:84:0x0221, B:85:0x0234, B:86:0x0247, B:89:0x0277, B:91:0x0283, B:93:0x028b, B:94:0x02a1, B:96:0x02a9, B:98:0x02b1, B:99:0x02ca, B:101:0x02d6, B:102:0x02ef, B:104:0x0347, B:106:0x034f, B:107:0x0374, B:109:0x037a, B:138:0x03f4, B:140:0x0409, B:146:0x042c, B:148:0x0434, B:161:0x04a0, B:163:0x04af, B:164:0x04b5, B:166:0x04c2, B:172:0x04e3, B:174:0x04f2, B:175:0x04f8, B:193:0x05a7, B:195:0x05b5, B:209:0x05e7, B:197:0x05c1, B:201:0x05d0, B:203:0x05d4, B:204:0x05d6, B:208:0x05de, B:180:0x050e, B:182:0x054e, B:185:0x0555, B:186:0x055d, B:188:0x0563, B:189:0x0573, B:191:0x0582, B:192:0x0588, B:167:0x04c5, B:168:0x04cb, B:170:0x04d1, B:171:0x04df, B:149:0x043b, B:150:0x0443, B:153:0x044b, B:155:0x0451, B:159:0x045f, B:160:0x049a, B:141:0x0410, B:142:0x0418, B:144:0x041e, B:145:0x0428, B:133:0x03dd, B:134:0x03ed, B:210:0x0627, B:212:0x0638, B:213:0x063e, B:215:0x064c, B:218:0x0655, B:220:0x065d, B:222:0x066d, B:227:0x067c, B:238:0x0699, B:256:0x06d7, B:243:0x06a5, B:245:0x06a9, B:246:0x06ab, B:248:0x06b9, B:250:0x06bd, B:251:0x06bf, B:254:0x06cf, B:255:0x06d6, B:234:0x0689, B:236:0x0691, B:257:0x06dd, B:258:0x06fc, B:259:0x06fd, B:260:0x071c, B:261:0x071d, B:262:0x073c, B:263:0x073d, B:272:0x0777, B:277:0x0780, B:290:0x0804, B:291:0x080f, B:280:0x0797, B:282:0x07a5, B:284:0x07cd, B:285:0x07d6, B:287:0x0800, B:286:0x07f9, B:268:0x0768, B:293:0x0811, B:294:0x0818, B:301:0x082b, B:302:0x0832, B:298:0x081c, B:299:0x0829, B:303:0x0833, B:304:0x083a, B:306:0x083c, B:307:0x0849, B:310:0x084c, B:311:0x0855, B:313:0x0857, B:314:0x0867, B:30:0x00ca, B:32:0x00d5, B:319:0x086c, B:320:0x086f, B:321:0x0870, B:322:0x0877, B:26:0x0097), top: B:335:0x0071, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04c5 A[Catch: drhx -> 0x0819, drhx | JSONException -> 0x081b, all -> 0x087c, TryCatch #5 {, blocks: (B:16:0x0071, B:18:0x0077, B:19:0x007e, B:21:0x0081, B:25:0x008f, B:27:0x00a5, B:29:0x00ac, B:33:0x00d8, B:35:0x00e7, B:316:0x0869, B:36:0x00f8, B:38:0x0114, B:40:0x0121, B:43:0x0129, B:44:0x0147, B:46:0x0153, B:48:0x0163, B:88:0x026b, B:49:0x017e, B:87:0x025b, B:82:0x01fb, B:83:0x020e, B:84:0x0221, B:85:0x0234, B:86:0x0247, B:89:0x0277, B:91:0x0283, B:93:0x028b, B:94:0x02a1, B:96:0x02a9, B:98:0x02b1, B:99:0x02ca, B:101:0x02d6, B:102:0x02ef, B:104:0x0347, B:106:0x034f, B:107:0x0374, B:109:0x037a, B:138:0x03f4, B:140:0x0409, B:146:0x042c, B:148:0x0434, B:161:0x04a0, B:163:0x04af, B:164:0x04b5, B:166:0x04c2, B:172:0x04e3, B:174:0x04f2, B:175:0x04f8, B:193:0x05a7, B:195:0x05b5, B:209:0x05e7, B:197:0x05c1, B:201:0x05d0, B:203:0x05d4, B:204:0x05d6, B:208:0x05de, B:180:0x050e, B:182:0x054e, B:185:0x0555, B:186:0x055d, B:188:0x0563, B:189:0x0573, B:191:0x0582, B:192:0x0588, B:167:0x04c5, B:168:0x04cb, B:170:0x04d1, B:171:0x04df, B:149:0x043b, B:150:0x0443, B:153:0x044b, B:155:0x0451, B:159:0x045f, B:160:0x049a, B:141:0x0410, B:142:0x0418, B:144:0x041e, B:145:0x0428, B:133:0x03dd, B:134:0x03ed, B:210:0x0627, B:212:0x0638, B:213:0x063e, B:215:0x064c, B:218:0x0655, B:220:0x065d, B:222:0x066d, B:227:0x067c, B:238:0x0699, B:256:0x06d7, B:243:0x06a5, B:245:0x06a9, B:246:0x06ab, B:248:0x06b9, B:250:0x06bd, B:251:0x06bf, B:254:0x06cf, B:255:0x06d6, B:234:0x0689, B:236:0x0691, B:257:0x06dd, B:258:0x06fc, B:259:0x06fd, B:260:0x071c, B:261:0x071d, B:262:0x073c, B:263:0x073d, B:272:0x0777, B:277:0x0780, B:290:0x0804, B:291:0x080f, B:280:0x0797, B:282:0x07a5, B:284:0x07cd, B:285:0x07d6, B:287:0x0800, B:286:0x07f9, B:268:0x0768, B:293:0x0811, B:294:0x0818, B:301:0x082b, B:302:0x0832, B:298:0x081c, B:299:0x0829, B:303:0x0833, B:304:0x083a, B:306:0x083c, B:307:0x0849, B:310:0x084c, B:311:0x0855, B:313:0x0857, B:314:0x0867, B:30:0x00ca, B:32:0x00d5, B:319:0x086c, B:320:0x086f, B:321:0x0870, B:322:0x0877, B:26:0x0097), top: B:335:0x0071, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04f2 A[Catch: drhx -> 0x0819, drhx | JSONException -> 0x081b, all -> 0x087c, TryCatch #5 {, blocks: (B:16:0x0071, B:18:0x0077, B:19:0x007e, B:21:0x0081, B:25:0x008f, B:27:0x00a5, B:29:0x00ac, B:33:0x00d8, B:35:0x00e7, B:316:0x0869, B:36:0x00f8, B:38:0x0114, B:40:0x0121, B:43:0x0129, B:44:0x0147, B:46:0x0153, B:48:0x0163, B:88:0x026b, B:49:0x017e, B:87:0x025b, B:82:0x01fb, B:83:0x020e, B:84:0x0221, B:85:0x0234, B:86:0x0247, B:89:0x0277, B:91:0x0283, B:93:0x028b, B:94:0x02a1, B:96:0x02a9, B:98:0x02b1, B:99:0x02ca, B:101:0x02d6, B:102:0x02ef, B:104:0x0347, B:106:0x034f, B:107:0x0374, B:109:0x037a, B:138:0x03f4, B:140:0x0409, B:146:0x042c, B:148:0x0434, B:161:0x04a0, B:163:0x04af, B:164:0x04b5, B:166:0x04c2, B:172:0x04e3, B:174:0x04f2, B:175:0x04f8, B:193:0x05a7, B:195:0x05b5, B:209:0x05e7, B:197:0x05c1, B:201:0x05d0, B:203:0x05d4, B:204:0x05d6, B:208:0x05de, B:180:0x050e, B:182:0x054e, B:185:0x0555, B:186:0x055d, B:188:0x0563, B:189:0x0573, B:191:0x0582, B:192:0x0588, B:167:0x04c5, B:168:0x04cb, B:170:0x04d1, B:171:0x04df, B:149:0x043b, B:150:0x0443, B:153:0x044b, B:155:0x0451, B:159:0x045f, B:160:0x049a, B:141:0x0410, B:142:0x0418, B:144:0x041e, B:145:0x0428, B:133:0x03dd, B:134:0x03ed, B:210:0x0627, B:212:0x0638, B:213:0x063e, B:215:0x064c, B:218:0x0655, B:220:0x065d, B:222:0x066d, B:227:0x067c, B:238:0x0699, B:256:0x06d7, B:243:0x06a5, B:245:0x06a9, B:246:0x06ab, B:248:0x06b9, B:250:0x06bd, B:251:0x06bf, B:254:0x06cf, B:255:0x06d6, B:234:0x0689, B:236:0x0691, B:257:0x06dd, B:258:0x06fc, B:259:0x06fd, B:260:0x071c, B:261:0x071d, B:262:0x073c, B:263:0x073d, B:272:0x0777, B:277:0x0780, B:290:0x0804, B:291:0x080f, B:280:0x0797, B:282:0x07a5, B:284:0x07cd, B:285:0x07d6, B:287:0x0800, B:286:0x07f9, B:268:0x0768, B:293:0x0811, B:294:0x0818, B:301:0x082b, B:302:0x0832, B:298:0x081c, B:299:0x0829, B:303:0x0833, B:304:0x083a, B:306:0x083c, B:307:0x0849, B:310:0x084c, B:311:0x0855, B:313:0x0857, B:314:0x0867, B:30:0x00ca, B:32:0x00d5, B:319:0x086c, B:320:0x086f, B:321:0x0870, B:322:0x0877, B:26:0x0097), top: B:335:0x0071, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0509 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0563 A[Catch: drhx -> 0x0819, drhx | JSONException -> 0x081b, all -> 0x087c, LOOP:2: B:186:0x055d->B:188:0x0563, LOOP_END, TryCatch #5 {, blocks: (B:16:0x0071, B:18:0x0077, B:19:0x007e, B:21:0x0081, B:25:0x008f, B:27:0x00a5, B:29:0x00ac, B:33:0x00d8, B:35:0x00e7, B:316:0x0869, B:36:0x00f8, B:38:0x0114, B:40:0x0121, B:43:0x0129, B:44:0x0147, B:46:0x0153, B:48:0x0163, B:88:0x026b, B:49:0x017e, B:87:0x025b, B:82:0x01fb, B:83:0x020e, B:84:0x0221, B:85:0x0234, B:86:0x0247, B:89:0x0277, B:91:0x0283, B:93:0x028b, B:94:0x02a1, B:96:0x02a9, B:98:0x02b1, B:99:0x02ca, B:101:0x02d6, B:102:0x02ef, B:104:0x0347, B:106:0x034f, B:107:0x0374, B:109:0x037a, B:138:0x03f4, B:140:0x0409, B:146:0x042c, B:148:0x0434, B:161:0x04a0, B:163:0x04af, B:164:0x04b5, B:166:0x04c2, B:172:0x04e3, B:174:0x04f2, B:175:0x04f8, B:193:0x05a7, B:195:0x05b5, B:209:0x05e7, B:197:0x05c1, B:201:0x05d0, B:203:0x05d4, B:204:0x05d6, B:208:0x05de, B:180:0x050e, B:182:0x054e, B:185:0x0555, B:186:0x055d, B:188:0x0563, B:189:0x0573, B:191:0x0582, B:192:0x0588, B:167:0x04c5, B:168:0x04cb, B:170:0x04d1, B:171:0x04df, B:149:0x043b, B:150:0x0443, B:153:0x044b, B:155:0x0451, B:159:0x045f, B:160:0x049a, B:141:0x0410, B:142:0x0418, B:144:0x041e, B:145:0x0428, B:133:0x03dd, B:134:0x03ed, B:210:0x0627, B:212:0x0638, B:213:0x063e, B:215:0x064c, B:218:0x0655, B:220:0x065d, B:222:0x066d, B:227:0x067c, B:238:0x0699, B:256:0x06d7, B:243:0x06a5, B:245:0x06a9, B:246:0x06ab, B:248:0x06b9, B:250:0x06bd, B:251:0x06bf, B:254:0x06cf, B:255:0x06d6, B:234:0x0689, B:236:0x0691, B:257:0x06dd, B:258:0x06fc, B:259:0x06fd, B:260:0x071c, B:261:0x071d, B:262:0x073c, B:263:0x073d, B:272:0x0777, B:277:0x0780, B:290:0x0804, B:291:0x080f, B:280:0x0797, B:282:0x07a5, B:284:0x07cd, B:285:0x07d6, B:287:0x0800, B:286:0x07f9, B:268:0x0768, B:293:0x0811, B:294:0x0818, B:301:0x082b, B:302:0x0832, B:298:0x081c, B:299:0x0829, B:303:0x0833, B:304:0x083a, B:306:0x083c, B:307:0x0849, B:310:0x084c, B:311:0x0855, B:313:0x0857, B:314:0x0867, B:30:0x00ca, B:32:0x00d5, B:319:0x086c, B:320:0x086f, B:321:0x0870, B:322:0x0877, B:26:0x0097), top: B:335:0x0071, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0582 A[Catch: drhx -> 0x0819, drhx | JSONException -> 0x081b, all -> 0x087c, TryCatch #5 {, blocks: (B:16:0x0071, B:18:0x0077, B:19:0x007e, B:21:0x0081, B:25:0x008f, B:27:0x00a5, B:29:0x00ac, B:33:0x00d8, B:35:0x00e7, B:316:0x0869, B:36:0x00f8, B:38:0x0114, B:40:0x0121, B:43:0x0129, B:44:0x0147, B:46:0x0153, B:48:0x0163, B:88:0x026b, B:49:0x017e, B:87:0x025b, B:82:0x01fb, B:83:0x020e, B:84:0x0221, B:85:0x0234, B:86:0x0247, B:89:0x0277, B:91:0x0283, B:93:0x028b, B:94:0x02a1, B:96:0x02a9, B:98:0x02b1, B:99:0x02ca, B:101:0x02d6, B:102:0x02ef, B:104:0x0347, B:106:0x034f, B:107:0x0374, B:109:0x037a, B:138:0x03f4, B:140:0x0409, B:146:0x042c, B:148:0x0434, B:161:0x04a0, B:163:0x04af, B:164:0x04b5, B:166:0x04c2, B:172:0x04e3, B:174:0x04f2, B:175:0x04f8, B:193:0x05a7, B:195:0x05b5, B:209:0x05e7, B:197:0x05c1, B:201:0x05d0, B:203:0x05d4, B:204:0x05d6, B:208:0x05de, B:180:0x050e, B:182:0x054e, B:185:0x0555, B:186:0x055d, B:188:0x0563, B:189:0x0573, B:191:0x0582, B:192:0x0588, B:167:0x04c5, B:168:0x04cb, B:170:0x04d1, B:171:0x04df, B:149:0x043b, B:150:0x0443, B:153:0x044b, B:155:0x0451, B:159:0x045f, B:160:0x049a, B:141:0x0410, B:142:0x0418, B:144:0x041e, B:145:0x0428, B:133:0x03dd, B:134:0x03ed, B:210:0x0627, B:212:0x0638, B:213:0x063e, B:215:0x064c, B:218:0x0655, B:220:0x065d, B:222:0x066d, B:227:0x067c, B:238:0x0699, B:256:0x06d7, B:243:0x06a5, B:245:0x06a9, B:246:0x06ab, B:248:0x06b9, B:250:0x06bd, B:251:0x06bf, B:254:0x06cf, B:255:0x06d6, B:234:0x0689, B:236:0x0691, B:257:0x06dd, B:258:0x06fc, B:259:0x06fd, B:260:0x071c, B:261:0x071d, B:262:0x073c, B:263:0x073d, B:272:0x0777, B:277:0x0780, B:290:0x0804, B:291:0x080f, B:280:0x0797, B:282:0x07a5, B:284:0x07cd, B:285:0x07d6, B:287:0x0800, B:286:0x07f9, B:268:0x0768, B:293:0x0811, B:294:0x0818, B:301:0x082b, B:302:0x0832, B:298:0x081c, B:299:0x0829, B:303:0x0833, B:304:0x083a, B:306:0x083c, B:307:0x0849, B:310:0x084c, B:311:0x0855, B:313:0x0857, B:314:0x0867, B:30:0x00ca, B:32:0x00d5, B:319:0x086c, B:320:0x086f, B:321:0x0870, B:322:0x0877, B:26:0x0097), top: B:335:0x0071, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x05b5 A[Catch: drhx -> 0x0819, drhx | JSONException -> 0x081b, all -> 0x087c, TryCatch #5 {, blocks: (B:16:0x0071, B:18:0x0077, B:19:0x007e, B:21:0x0081, B:25:0x008f, B:27:0x00a5, B:29:0x00ac, B:33:0x00d8, B:35:0x00e7, B:316:0x0869, B:36:0x00f8, B:38:0x0114, B:40:0x0121, B:43:0x0129, B:44:0x0147, B:46:0x0153, B:48:0x0163, B:88:0x026b, B:49:0x017e, B:87:0x025b, B:82:0x01fb, B:83:0x020e, B:84:0x0221, B:85:0x0234, B:86:0x0247, B:89:0x0277, B:91:0x0283, B:93:0x028b, B:94:0x02a1, B:96:0x02a9, B:98:0x02b1, B:99:0x02ca, B:101:0x02d6, B:102:0x02ef, B:104:0x0347, B:106:0x034f, B:107:0x0374, B:109:0x037a, B:138:0x03f4, B:140:0x0409, B:146:0x042c, B:148:0x0434, B:161:0x04a0, B:163:0x04af, B:164:0x04b5, B:166:0x04c2, B:172:0x04e3, B:174:0x04f2, B:175:0x04f8, B:193:0x05a7, B:195:0x05b5, B:209:0x05e7, B:197:0x05c1, B:201:0x05d0, B:203:0x05d4, B:204:0x05d6, B:208:0x05de, B:180:0x050e, B:182:0x054e, B:185:0x0555, B:186:0x055d, B:188:0x0563, B:189:0x0573, B:191:0x0582, B:192:0x0588, B:167:0x04c5, B:168:0x04cb, B:170:0x04d1, B:171:0x04df, B:149:0x043b, B:150:0x0443, B:153:0x044b, B:155:0x0451, B:159:0x045f, B:160:0x049a, B:141:0x0410, B:142:0x0418, B:144:0x041e, B:145:0x0428, B:133:0x03dd, B:134:0x03ed, B:210:0x0627, B:212:0x0638, B:213:0x063e, B:215:0x064c, B:218:0x0655, B:220:0x065d, B:222:0x066d, B:227:0x067c, B:238:0x0699, B:256:0x06d7, B:243:0x06a5, B:245:0x06a9, B:246:0x06ab, B:248:0x06b9, B:250:0x06bd, B:251:0x06bf, B:254:0x06cf, B:255:0x06d6, B:234:0x0689, B:236:0x0691, B:257:0x06dd, B:258:0x06fc, B:259:0x06fd, B:260:0x071c, B:261:0x071d, B:262:0x073c, B:263:0x073d, B:272:0x0777, B:277:0x0780, B:290:0x0804, B:291:0x080f, B:280:0x0797, B:282:0x07a5, B:284:0x07cd, B:285:0x07d6, B:287:0x0800, B:286:0x07f9, B:268:0x0768, B:293:0x0811, B:294:0x0818, B:301:0x082b, B:302:0x0832, B:298:0x081c, B:299:0x0829, B:303:0x0833, B:304:0x083a, B:306:0x083c, B:307:0x0849, B:310:0x084c, B:311:0x0855, B:313:0x0857, B:314:0x0867, B:30:0x00ca, B:32:0x00d5, B:319:0x086c, B:320:0x086f, B:321:0x0870, B:322:0x0877, B:26:0x0097), top: B:335:0x0071, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x05c1 A[Catch: drhx -> 0x0819, drhx | JSONException -> 0x081b, all -> 0x087c, TryCatch #5 {, blocks: (B:16:0x0071, B:18:0x0077, B:19:0x007e, B:21:0x0081, B:25:0x008f, B:27:0x00a5, B:29:0x00ac, B:33:0x00d8, B:35:0x00e7, B:316:0x0869, B:36:0x00f8, B:38:0x0114, B:40:0x0121, B:43:0x0129, B:44:0x0147, B:46:0x0153, B:48:0x0163, B:88:0x026b, B:49:0x017e, B:87:0x025b, B:82:0x01fb, B:83:0x020e, B:84:0x0221, B:85:0x0234, B:86:0x0247, B:89:0x0277, B:91:0x0283, B:93:0x028b, B:94:0x02a1, B:96:0x02a9, B:98:0x02b1, B:99:0x02ca, B:101:0x02d6, B:102:0x02ef, B:104:0x0347, B:106:0x034f, B:107:0x0374, B:109:0x037a, B:138:0x03f4, B:140:0x0409, B:146:0x042c, B:148:0x0434, B:161:0x04a0, B:163:0x04af, B:164:0x04b5, B:166:0x04c2, B:172:0x04e3, B:174:0x04f2, B:175:0x04f8, B:193:0x05a7, B:195:0x05b5, B:209:0x05e7, B:197:0x05c1, B:201:0x05d0, B:203:0x05d4, B:204:0x05d6, B:208:0x05de, B:180:0x050e, B:182:0x054e, B:185:0x0555, B:186:0x055d, B:188:0x0563, B:189:0x0573, B:191:0x0582, B:192:0x0588, B:167:0x04c5, B:168:0x04cb, B:170:0x04d1, B:171:0x04df, B:149:0x043b, B:150:0x0443, B:153:0x044b, B:155:0x0451, B:159:0x045f, B:160:0x049a, B:141:0x0410, B:142:0x0418, B:144:0x041e, B:145:0x0428, B:133:0x03dd, B:134:0x03ed, B:210:0x0627, B:212:0x0638, B:213:0x063e, B:215:0x064c, B:218:0x0655, B:220:0x065d, B:222:0x066d, B:227:0x067c, B:238:0x0699, B:256:0x06d7, B:243:0x06a5, B:245:0x06a9, B:246:0x06ab, B:248:0x06b9, B:250:0x06bd, B:251:0x06bf, B:254:0x06cf, B:255:0x06d6, B:234:0x0689, B:236:0x0691, B:257:0x06dd, B:258:0x06fc, B:259:0x06fd, B:260:0x071c, B:261:0x071d, B:262:0x073c, B:263:0x073d, B:272:0x0777, B:277:0x0780, B:290:0x0804, B:291:0x080f, B:280:0x0797, B:282:0x07a5, B:284:0x07cd, B:285:0x07d6, B:287:0x0800, B:286:0x07f9, B:268:0x0768, B:293:0x0811, B:294:0x0818, B:301:0x082b, B:302:0x0832, B:298:0x081c, B:299:0x0829, B:303:0x0833, B:304:0x083a, B:306:0x083c, B:307:0x0849, B:310:0x084c, B:311:0x0855, B:313:0x0857, B:314:0x0867, B:30:0x00ca, B:32:0x00d5, B:319:0x086c, B:320:0x086f, B:321:0x0870, B:322:0x0877, B:26:0x0097), top: B:335:0x0071, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0691 A[Catch: drhx -> 0x0819, drhx | JSONException -> 0x081b, all -> 0x087c, TryCatch #5 {, blocks: (B:16:0x0071, B:18:0x0077, B:19:0x007e, B:21:0x0081, B:25:0x008f, B:27:0x00a5, B:29:0x00ac, B:33:0x00d8, B:35:0x00e7, B:316:0x0869, B:36:0x00f8, B:38:0x0114, B:40:0x0121, B:43:0x0129, B:44:0x0147, B:46:0x0153, B:48:0x0163, B:88:0x026b, B:49:0x017e, B:87:0x025b, B:82:0x01fb, B:83:0x020e, B:84:0x0221, B:85:0x0234, B:86:0x0247, B:89:0x0277, B:91:0x0283, B:93:0x028b, B:94:0x02a1, B:96:0x02a9, B:98:0x02b1, B:99:0x02ca, B:101:0x02d6, B:102:0x02ef, B:104:0x0347, B:106:0x034f, B:107:0x0374, B:109:0x037a, B:138:0x03f4, B:140:0x0409, B:146:0x042c, B:148:0x0434, B:161:0x04a0, B:163:0x04af, B:164:0x04b5, B:166:0x04c2, B:172:0x04e3, B:174:0x04f2, B:175:0x04f8, B:193:0x05a7, B:195:0x05b5, B:209:0x05e7, B:197:0x05c1, B:201:0x05d0, B:203:0x05d4, B:204:0x05d6, B:208:0x05de, B:180:0x050e, B:182:0x054e, B:185:0x0555, B:186:0x055d, B:188:0x0563, B:189:0x0573, B:191:0x0582, B:192:0x0588, B:167:0x04c5, B:168:0x04cb, B:170:0x04d1, B:171:0x04df, B:149:0x043b, B:150:0x0443, B:153:0x044b, B:155:0x0451, B:159:0x045f, B:160:0x049a, B:141:0x0410, B:142:0x0418, B:144:0x041e, B:145:0x0428, B:133:0x03dd, B:134:0x03ed, B:210:0x0627, B:212:0x0638, B:213:0x063e, B:215:0x064c, B:218:0x0655, B:220:0x065d, B:222:0x066d, B:227:0x067c, B:238:0x0699, B:256:0x06d7, B:243:0x06a5, B:245:0x06a9, B:246:0x06ab, B:248:0x06b9, B:250:0x06bd, B:251:0x06bf, B:254:0x06cf, B:255:0x06d6, B:234:0x0689, B:236:0x0691, B:257:0x06dd, B:258:0x06fc, B:259:0x06fd, B:260:0x071c, B:261:0x071d, B:262:0x073c, B:263:0x073d, B:272:0x0777, B:277:0x0780, B:290:0x0804, B:291:0x080f, B:280:0x0797, B:282:0x07a5, B:284:0x07cd, B:285:0x07d6, B:287:0x0800, B:286:0x07f9, B:268:0x0768, B:293:0x0811, B:294:0x0818, B:301:0x082b, B:302:0x0832, B:298:0x081c, B:299:0x0829, B:303:0x0833, B:304:0x083a, B:306:0x083c, B:307:0x0849, B:310:0x084c, B:311:0x0855, B:313:0x0857, B:314:0x0867, B:30:0x00ca, B:32:0x00d5, B:319:0x086c, B:320:0x086f, B:321:0x0870, B:322:0x0877, B:26:0x0097), top: B:335:0x0071, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x06a9 A[Catch: drhx -> 0x0819, drhx | JSONException -> 0x081b, all -> 0x087c, TryCatch #5 {, blocks: (B:16:0x0071, B:18:0x0077, B:19:0x007e, B:21:0x0081, B:25:0x008f, B:27:0x00a5, B:29:0x00ac, B:33:0x00d8, B:35:0x00e7, B:316:0x0869, B:36:0x00f8, B:38:0x0114, B:40:0x0121, B:43:0x0129, B:44:0x0147, B:46:0x0153, B:48:0x0163, B:88:0x026b, B:49:0x017e, B:87:0x025b, B:82:0x01fb, B:83:0x020e, B:84:0x0221, B:85:0x0234, B:86:0x0247, B:89:0x0277, B:91:0x0283, B:93:0x028b, B:94:0x02a1, B:96:0x02a9, B:98:0x02b1, B:99:0x02ca, B:101:0x02d6, B:102:0x02ef, B:104:0x0347, B:106:0x034f, B:107:0x0374, B:109:0x037a, B:138:0x03f4, B:140:0x0409, B:146:0x042c, B:148:0x0434, B:161:0x04a0, B:163:0x04af, B:164:0x04b5, B:166:0x04c2, B:172:0x04e3, B:174:0x04f2, B:175:0x04f8, B:193:0x05a7, B:195:0x05b5, B:209:0x05e7, B:197:0x05c1, B:201:0x05d0, B:203:0x05d4, B:204:0x05d6, B:208:0x05de, B:180:0x050e, B:182:0x054e, B:185:0x0555, B:186:0x055d, B:188:0x0563, B:189:0x0573, B:191:0x0582, B:192:0x0588, B:167:0x04c5, B:168:0x04cb, B:170:0x04d1, B:171:0x04df, B:149:0x043b, B:150:0x0443, B:153:0x044b, B:155:0x0451, B:159:0x045f, B:160:0x049a, B:141:0x0410, B:142:0x0418, B:144:0x041e, B:145:0x0428, B:133:0x03dd, B:134:0x03ed, B:210:0x0627, B:212:0x0638, B:213:0x063e, B:215:0x064c, B:218:0x0655, B:220:0x065d, B:222:0x066d, B:227:0x067c, B:238:0x0699, B:256:0x06d7, B:243:0x06a5, B:245:0x06a9, B:246:0x06ab, B:248:0x06b9, B:250:0x06bd, B:251:0x06bf, B:254:0x06cf, B:255:0x06d6, B:234:0x0689, B:236:0x0691, B:257:0x06dd, B:258:0x06fc, B:259:0x06fd, B:260:0x071c, B:261:0x071d, B:262:0x073c, B:263:0x073d, B:272:0x0777, B:277:0x0780, B:290:0x0804, B:291:0x080f, B:280:0x0797, B:282:0x07a5, B:284:0x07cd, B:285:0x07d6, B:287:0x0800, B:286:0x07f9, B:268:0x0768, B:293:0x0811, B:294:0x0818, B:301:0x082b, B:302:0x0832, B:298:0x081c, B:299:0x0829, B:303:0x0833, B:304:0x083a, B:306:0x083c, B:307:0x0849, B:310:0x084c, B:311:0x0855, B:313:0x0857, B:314:0x0867, B:30:0x00ca, B:32:0x00d5, B:319:0x086c, B:320:0x086f, B:321:0x0870, B:322:0x0877, B:26:0x0097), top: B:335:0x0071, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x06b9 A[Catch: drhx -> 0x0819, drhx | JSONException -> 0x081b, all -> 0x087c, TryCatch #5 {, blocks: (B:16:0x0071, B:18:0x0077, B:19:0x007e, B:21:0x0081, B:25:0x008f, B:27:0x00a5, B:29:0x00ac, B:33:0x00d8, B:35:0x00e7, B:316:0x0869, B:36:0x00f8, B:38:0x0114, B:40:0x0121, B:43:0x0129, B:44:0x0147, B:46:0x0153, B:48:0x0163, B:88:0x026b, B:49:0x017e, B:87:0x025b, B:82:0x01fb, B:83:0x020e, B:84:0x0221, B:85:0x0234, B:86:0x0247, B:89:0x0277, B:91:0x0283, B:93:0x028b, B:94:0x02a1, B:96:0x02a9, B:98:0x02b1, B:99:0x02ca, B:101:0x02d6, B:102:0x02ef, B:104:0x0347, B:106:0x034f, B:107:0x0374, B:109:0x037a, B:138:0x03f4, B:140:0x0409, B:146:0x042c, B:148:0x0434, B:161:0x04a0, B:163:0x04af, B:164:0x04b5, B:166:0x04c2, B:172:0x04e3, B:174:0x04f2, B:175:0x04f8, B:193:0x05a7, B:195:0x05b5, B:209:0x05e7, B:197:0x05c1, B:201:0x05d0, B:203:0x05d4, B:204:0x05d6, B:208:0x05de, B:180:0x050e, B:182:0x054e, B:185:0x0555, B:186:0x055d, B:188:0x0563, B:189:0x0573, B:191:0x0582, B:192:0x0588, B:167:0x04c5, B:168:0x04cb, B:170:0x04d1, B:171:0x04df, B:149:0x043b, B:150:0x0443, B:153:0x044b, B:155:0x0451, B:159:0x045f, B:160:0x049a, B:141:0x0410, B:142:0x0418, B:144:0x041e, B:145:0x0428, B:133:0x03dd, B:134:0x03ed, B:210:0x0627, B:212:0x0638, B:213:0x063e, B:215:0x064c, B:218:0x0655, B:220:0x065d, B:222:0x066d, B:227:0x067c, B:238:0x0699, B:256:0x06d7, B:243:0x06a5, B:245:0x06a9, B:246:0x06ab, B:248:0x06b9, B:250:0x06bd, B:251:0x06bf, B:254:0x06cf, B:255:0x06d6, B:234:0x0689, B:236:0x0691, B:257:0x06dd, B:258:0x06fc, B:259:0x06fd, B:260:0x071c, B:261:0x071d, B:262:0x073c, B:263:0x073d, B:272:0x0777, B:277:0x0780, B:290:0x0804, B:291:0x080f, B:280:0x0797, B:282:0x07a5, B:284:0x07cd, B:285:0x07d6, B:287:0x0800, B:286:0x07f9, B:268:0x0768, B:293:0x0811, B:294:0x0818, B:301:0x082b, B:302:0x0832, B:298:0x081c, B:299:0x0829, B:303:0x0833, B:304:0x083a, B:306:0x083c, B:307:0x0849, B:310:0x084c, B:311:0x0855, B:313:0x0857, B:314:0x0867, B:30:0x00ca, B:32:0x00d5, B:319:0x086c, B:320:0x086f, B:321:0x0870, B:322:0x0877, B:26:0x0097), top: B:335:0x0071, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:359:0x06fd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:361:0x06cf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01f3  */
    @Override // defpackage.eg, defpackage.abi, defpackage.hl, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        Activity activity;
        boolean z;
        int i;
        int iB;
        erwy erwyVar;
        char c;
        int i2;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArray;
        ekgb ekgbVarN;
        JSONArray jSONArrayOptJSONArray2;
        int i3;
        Activity activity2;
        ekgb ekgbVarN2;
        evtg evtgVar;
        JSONArray jSONArrayOptJSONArray3;
        ekgb ekgbVarN3;
        evsx evsxVar;
        int iB2;
        JSONArray jSONArrayOptJSONArray4;
        List listAsList;
        evsx evsxVar2;
        int i4;
        Integer num;
        String str;
        String str2;
        super.onCreate(bundle);
        Integer num2 = 0;
        setFinishOnTouchOutside(false);
        Intent intent = getIntent();
        if (intent != null) {
            Log.d("ShowSurveyActivity", "Starting hats show survey activity");
            String stringExtra = intent.getStringExtra("SiteId");
            int intExtra = intent.getIntExtra("ResponseCode", 1380);
            drgy drgyVar = new drgy(this);
            if (stringExtra == null) {
                throw new NullPointerException("Site ID cannot be set to null.");
            }
            if (drgyVar.b != null) {
                throw new UnsupportedOperationException("Currently don't support multiple site IDs.");
            }
            drgyVar.b = stringExtra;
            drgyVar.c = Integer.valueOf(intExtra);
            drgyVar.d = true;
            if (drgyVar.b == null) {
                Log.d("HatsLibShowRequest", "Site ID was not set, no survey will be shown.");
                drgyVar.b = "-1";
            }
            Activity activity3 = drgyVar.a;
            String str3 = drgyVar.b;
            Integer num3 = drgyVar.c;
            boolean z2 = drgyVar.d;
            drgw drgwVarA = drhw.c().a();
            if ("-1".equals(str3)) {
                Log.d("HatsLibClient", "No Site ID set, ignoring show request.");
            } else {
                AtomicBoolean atomicBoolean = drgx.a;
                synchronized (atomicBoolean) {
                    if (atomicBoolean.get()) {
                        Log.d("HatsLibClient", "Attempted to show a survey while another one was already running, bailing out.");
                    } else {
                        boolean zIsDestroyed = activity3.isDestroyed();
                        if (activity3.isFinishing() || zIsDestroyed) {
                            Log.w("HatsLibClient", "Cancelling show request, activity was null, destroyed or finishing.");
                        } else {
                            dric dricVarA = dric.a(activity3);
                            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                            try {
                                long j = dricVarA.a.getLong(dric.b(str3, "EXPIRATION_DATE"), -1L);
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                if (j == -1) {
                                    dricVarA.a.edit().remove(dric.b(str3, "RESPONSE_CODE")).remove(dric.b(str3, "CONTENT")).apply();
                                } else if (j < System.currentTimeMillis() / 1000) {
                                    dricVarA.c(str3);
                                }
                                SharedPreferences sharedPreferences = dricVarA.a;
                                int i5 = sharedPreferences.getInt(dric.b(str3, "RESPONSE_CODE"), -1);
                                if (i5 == -1) {
                                    Log.d("HatsLibDataStore", String.format("Checking for survey to show, Site ID %s was not in shared preferences.", str3));
                                } else {
                                    int i6 = 1;
                                    Log.d("HatsLibDataStore", String.format("Checking for survey to show, Site ID %s has response code %d in shared preferences.", str3, Integer.valueOf(i5)));
                                    if (i5 == 0) {
                                        String string = sharedPreferences.getString(dric.b(str3, "CONTENT"), null);
                                        if (string == null || string.isEmpty()) {
                                            Log.e("HatsLibClient", String.format("Attempted to start survey with site ID %s, but the json in the shared preferences was not found or was empty.", str3));
                                        } else {
                                            try {
                                                Resources resources = activity3.getResources();
                                                JSONObject jSONObject = new JSONObject(string).getJSONObject("params");
                                                etdg etdgVar = (etdg) etdh.a.createBuilder();
                                                JSONArray jSONArray2 = jSONObject.getJSONArray("tags");
                                                int i7 = 0;
                                                while (true) {
                                                    boolean z3 = z2;
                                                    int i8 = 4;
                                                    if (i7 < jSONArray2.length()) {
                                                        drgw drgwVar = drgwVarA;
                                                        String[] strArrSplit = jSONArray2.getString(i7).split("=", 2);
                                                        if (strArrSplit.length == 2) {
                                                            num = num3;
                                                            str = strArrSplit[0];
                                                            str2 = strArrSplit[1];
                                                            switch (str) {
                                                                case "showInvitation":
                                                                    boolean z4 = Boolean.parseBoolean(str2);
                                                                    etdgVar.copyOnWrite();
                                                                    etdh etdhVar = (etdh) etdgVar.instance;
                                                                    etdhVar.b |= 4;
                                                                    etdhVar.d = z4;
                                                                    break;
                                                                case "promptMessage":
                                                                    etdgVar.copyOnWrite();
                                                                    etdh etdhVar2 = (etdh) etdgVar.instance;
                                                                    str2.getClass();
                                                                    etdhVar2.b |= 8;
                                                                    etdhVar2.e = str2;
                                                                    break;
                                                                case "thankYouMessage":
                                                                    etdgVar.copyOnWrite();
                                                                    etdh etdhVar3 = (etdh) etdgVar.instance;
                                                                    str2.getClass();
                                                                    etdhVar3.b |= 16;
                                                                    etdhVar3.f = str2;
                                                                    break;
                                                                case "followupMessage":
                                                                    etdgVar.copyOnWrite();
                                                                    etdh etdhVar4 = (etdh) etdgVar.instance;
                                                                    str2.getClass();
                                                                    etdhVar4.b |= 128;
                                                                    etdhVar4.i = str2;
                                                                    break;
                                                                case "followupUrl":
                                                                    etdgVar.copyOnWrite();
                                                                    etdh etdhVar5 = (etdh) etdgVar.instance;
                                                                    str2.getClass();
                                                                    etdhVar5.b |= 256;
                                                                    etdhVar5.j = str2;
                                                                    break;
                                                                case "format":
                                                                case "hatsClient":
                                                                case "hats20":
                                                                case "hatsNoRateLimiting":
                                                                    break;
                                                                default:
                                                                    Log.w("Surveys", String.format("Skipping unknown tag '%s'", str));
                                                                    break;
                                                            }
                                                        } else {
                                                            num = num3;
                                                            Object[] objArr = new Object[i6];
                                                            objArr[0] = jSONArray2.getString(i7);
                                                            Log.e("Surveys", String.format("Tag couldn't be split: %s", objArr));
                                                        }
                                                        i7++;
                                                        z2 = z3;
                                                        drgwVarA = drgwVar;
                                                        num3 = num;
                                                        i6 = 1;
                                                    } else {
                                                        drgw drgwVar2 = drgwVarA;
                                                        Integer num4 = num3;
                                                        etdh etdhVar6 = (etdh) etdgVar.instance;
                                                        if (!etdhVar6.d && !etdhVar6.e.isEmpty()) {
                                                            Log.w("Surveys", String.format("Survey is promptless but a prompt message was parsed: %s", ((etdh) etdgVar.instance).e));
                                                        }
                                                        etdh etdhVar7 = (etdh) etdgVar.instance;
                                                        if (etdhVar7.d && etdhVar7.e.isEmpty()) {
                                                            String string2 = resources.getString(R.string.hats_lib_default_prompt_title);
                                                            etdgVar.copyOnWrite();
                                                            etdh etdhVar8 = (etdh) etdgVar.instance;
                                                            string2.getClass();
                                                            etdhVar8.b |= 8;
                                                            etdhVar8.e = string2;
                                                        }
                                                        if (((etdh) etdgVar.instance).f.isEmpty()) {
                                                            String string3 = resources.getString(R.string.hats_lib_default_thank_you);
                                                            etdgVar.copyOnWrite();
                                                            etdh etdhVar9 = (etdh) etdgVar.instance;
                                                            string3.getClass();
                                                            etdhVar9.b |= 16;
                                                            etdhVar9.f = string3;
                                                        }
                                                        String strOptString = jSONObject.optString("svyid");
                                                        etdgVar.copyOnWrite();
                                                        etdh etdhVar10 = (etdh) etdgVar.instance;
                                                        strOptString.getClass();
                                                        etdhVar10.b |= 2;
                                                        etdhVar10.c = strOptString;
                                                        String strOptString2 = jSONObject.optString("promptParams");
                                                        etdgVar.copyOnWrite();
                                                        etdh etdhVar11 = (etdh) etdgVar.instance;
                                                        strOptString2.getClass();
                                                        etdhVar11.b |= 32;
                                                        etdhVar11.g = strOptString2;
                                                        String strOptString3 = jSONObject.optString("answerUrl");
                                                        etdgVar.copyOnWrite();
                                                        etdh etdhVar12 = (etdh) etdgVar.instance;
                                                        strOptString3.getClass();
                                                        etdhVar12.b |= 64;
                                                        etdhVar12.h = strOptString3;
                                                        etdh etdhVar13 = (etdh) etdgVar.build();
                                                        if (etdhVar13.h.isEmpty()) {
                                                            throw new drhx("Survey did not have an AnswerUrl, this is a GCS issue.");
                                                        }
                                                        if (etdhVar13.g.isEmpty()) {
                                                            throw new drhx("Survey did not have prompt params, this is a GCS issue.");
                                                        }
                                                        try {
                                                            JSONObject jSONObject2 = new JSONObject(string).getJSONObject("params");
                                                            erxd erxdVar = (erxd) erxe.a.createBuilder();
                                                            JSONArray jSONArray3 = jSONObject2.getJSONObject("payload").getJSONArray("longform_questions");
                                                            ArrayList arrayList = new ArrayList();
                                                            int i9 = 0;
                                                            while (i9 < jSONArray3.length()) {
                                                                JSONObject jSONObject3 = jSONArray3.getJSONObject(i9);
                                                                erwt erwtVar = (erwt) erwu.a.createBuilder();
                                                                String strOptString4 = jSONObject3.optString("question");
                                                                erwtVar.copyOnWrite();
                                                                erwu erwuVar = (erwu) erwtVar.instance;
                                                                strOptString4.getClass();
                                                                erwuVar.c = strOptString4;
                                                                String string4 = jSONObject3.getString(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE);
                                                                switch (string4.hashCode()) {
                                                                    case -938102371:
                                                                        c = string4.equals("rating") ? (char) 3 : (char) 65535;
                                                                        if (c != 0) {
                                                                            i2 = 3;
                                                                        } else if (c == 1) {
                                                                            i2 = 4;
                                                                        } else if (c == 2) {
                                                                            i2 = 5;
                                                                        } else {
                                                                            if (c != 3) {
                                                                                throw new drhx(String.format("Question string %s was not found in the json to QuestionType map", string4));
                                                                            }
                                                                            i2 = 6;
                                                                        }
                                                                        erwtVar.copyOnWrite();
                                                                        ((erwu) erwtVar.instance).d = erxc.a(i2);
                                                                        jSONArrayOptJSONArray = jSONObject3.optJSONArray("threshold_answers");
                                                                        if (jSONArrayOptJSONArray != null) {
                                                                            int i10 = ekgb.d;
                                                                            ekgbVarN = ekoe.a;
                                                                            jSONArray = jSONArray3;
                                                                        } else {
                                                                            ArrayList arrayList2 = new ArrayList();
                                                                            jSONArray = jSONArray3;
                                                                            for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                                                                                arrayList2.add(jSONArrayOptJSONArray.getString(i11));
                                                                            }
                                                                            ekgbVarN = ekgb.n(arrayList2);
                                                                        }
                                                                        jSONArrayOptJSONArray2 = jSONObject3.optJSONArray("answers");
                                                                        if (jSONArrayOptJSONArray2 != null) {
                                                                            ekgbVarN2 = ekoe.a;
                                                                            activity2 = activity3;
                                                                            i3 = i9;
                                                                        } else {
                                                                            ArrayList arrayList3 = new ArrayList();
                                                                            int i12 = 0;
                                                                            i3 = i9;
                                                                            while (i12 < jSONArrayOptJSONArray2.length()) {
                                                                                int i13 = (ekgbVarN == null || ekgbVarN.isEmpty() || ekgbVarN.contains(jSONArrayOptJSONArray2.getString(i12))) ? 0 : -1;
                                                                                ekgb ekgbVar = ekgbVarN;
                                                                                erwq erwqVar = (erwq) erwr.a.createBuilder();
                                                                                Activity activity4 = activity3;
                                                                                String string5 = jSONArrayOptJSONArray2.getString(i12);
                                                                                erwqVar.copyOnWrite();
                                                                                JSONArray jSONArray4 = jSONArrayOptJSONArray2;
                                                                                erwr erwrVar = (erwr) erwqVar.instance;
                                                                                string5.getClass();
                                                                                erwrVar.b = string5;
                                                                                erwqVar.copyOnWrite();
                                                                                ((erwr) erwqVar.instance).c = i13;
                                                                                arrayList3.add((erwr) erwqVar.build());
                                                                                i12++;
                                                                                activity3 = activity4;
                                                                                ekgbVarN = ekgbVar;
                                                                                jSONArrayOptJSONArray2 = jSONArray4;
                                                                            }
                                                                            activity2 = activity3;
                                                                            ekgbVarN2 = ekgb.n(arrayList3);
                                                                        }
                                                                        erwtVar.copyOnWrite();
                                                                        erwu erwuVar2 = (erwu) erwtVar.instance;
                                                                        evtgVar = erwuVar2.e;
                                                                        if (!evtgVar.c()) {
                                                                            erwuVar2.e = evsn.mutableCopy(evtgVar);
                                                                        }
                                                                        evpz.addAll(ekgbVarN2, erwuVar2.e);
                                                                        jSONArrayOptJSONArray3 = jSONObject3.optJSONArray("ordering");
                                                                        if (jSONArrayOptJSONArray3 != null) {
                                                                            ekgbVarN3 = ekoe.a;
                                                                        } else {
                                                                            ArrayList arrayList4 = new ArrayList();
                                                                            for (int i14 = 0; i14 < jSONArrayOptJSONArray3.length(); i14++) {
                                                                                arrayList4.add(Integer.valueOf(jSONArrayOptJSONArray3.getInt(i14)));
                                                                            }
                                                                            ekgbVarN3 = ekgb.n(arrayList4);
                                                                        }
                                                                        erwtVar.copyOnWrite();
                                                                        erwu erwuVar3 = (erwu) erwtVar.instance;
                                                                        evsxVar = erwuVar3.h;
                                                                        if (!evsxVar.c()) {
                                                                            erwuVar3.h = evsn.mutableCopy(evsxVar);
                                                                        }
                                                                        evpz.addAll(ekgbVarN3, erwuVar3.h);
                                                                        iB2 = erxc.b(((erwu) erwtVar.instance).d);
                                                                        if (iB2 != 0 && iB2 == 6) {
                                                                            erwx erwxVar = (erwx) erwy.a.createBuilder();
                                                                            erwxVar.a(jSONObject3.optString("low_value"));
                                                                            erwxVar.a(jSONObject3.optString("high_value"));
                                                                            int iOptInt = jSONObject3.optInt("num_stars");
                                                                            erwxVar.copyOnWrite();
                                                                            ((erwy) erwxVar.instance).b = iOptInt;
                                                                            jSONArrayOptJSONArray4 = jSONObject3.optJSONArray("threshold_answers");
                                                                            listAsList = Arrays.asList(new Integer[jSONObject3.optInt("num_stars")]);
                                                                            Collections.fill(listAsList, num2);
                                                                            if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() != 0) {
                                                                                Collections.fill(listAsList, -1);
                                                                                for (i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                                                                                    listAsList.set(Integer.parseInt(jSONArrayOptJSONArray4.getString(i4)) - 1, num2);
                                                                                }
                                                                            }
                                                                            erwxVar.copyOnWrite();
                                                                            erwy erwyVar2 = (erwy) erwxVar.instance;
                                                                            evsxVar2 = erwyVar2.d;
                                                                            if (!evsxVar2.c()) {
                                                                                erwyVar2.d = evsn.mutableCopy(evsxVar2);
                                                                            }
                                                                            evpz.addAll(listAsList, erwyVar2.d);
                                                                            erwy erwyVar3 = (erwy) erwxVar.build();
                                                                            erwtVar.copyOnWrite();
                                                                            erwu erwuVar4 = (erwu) erwtVar.instance;
                                                                            erwyVar3.getClass();
                                                                            erwuVar4.f = erwyVar3;
                                                                            erwuVar4.b |= 1;
                                                                        }
                                                                        if ("smileys".equals(jSONObject3.optString("sprite_name"))) {
                                                                            erwu erwuVar5 = (erwu) erwtVar.instance;
                                                                            int iB3 = erxc.b(erwuVar5.d);
                                                                            if (iB3 != 0 && iB3 == 6) {
                                                                                erwy erwyVar4 = erwuVar5.f;
                                                                                if (erwyVar4 == null) {
                                                                                    erwyVar4 = erwy.a;
                                                                                }
                                                                                boolean z5 = erwyVar4.b == 5;
                                                                                erwtVar.copyOnWrite();
                                                                                ((erwu) erwtVar.instance).g = z5;
                                                                            }
                                                                            arrayList.add((erwu) erwtVar.build());
                                                                            int i15 = i3 + 1;
                                                                            Log.d("Questions", String.format(Locale.US, "Parsed question %d of %d with content %s", Integer.valueOf(i15), Integer.valueOf(jSONArray.length()), erwtVar.toString()));
                                                                            i9 = i15;
                                                                            jSONArray3 = jSONArray;
                                                                            num2 = num2;
                                                                            activity3 = activity2;
                                                                        } else {
                                                                            erwtVar.copyOnWrite();
                                                                            ((erwu) erwtVar.instance).g = true;
                                                                        }
                                                                        arrayList.add((erwu) erwtVar.build());
                                                                        int i152 = i3 + 1;
                                                                        Log.d("Questions", String.format(Locale.US, "Parsed question %d of %d with content %s", Integer.valueOf(i152), Integer.valueOf(jSONArray.length()), erwtVar.toString()));
                                                                        i9 = i152;
                                                                        jSONArray3 = jSONArray;
                                                                        num2 = num2;
                                                                        activity3 = activity2;
                                                                        break;
                                                                    case 104256825:
                                                                        if (string4.equals("multi")) {
                                                                            c = 0;
                                                                        }
                                                                        if (c != 0) {
                                                                        }
                                                                        erwtVar.copyOnWrite();
                                                                        ((erwu) erwtVar.instance).d = erxc.a(i2);
                                                                        jSONArrayOptJSONArray = jSONObject3.optJSONArray("threshold_answers");
                                                                        if (jSONArrayOptJSONArray != null) {
                                                                        }
                                                                        jSONArrayOptJSONArray2 = jSONObject3.optJSONArray("answers");
                                                                        if (jSONArrayOptJSONArray2 != null) {
                                                                        }
                                                                        erwtVar.copyOnWrite();
                                                                        erwu erwuVar22 = (erwu) erwtVar.instance;
                                                                        evtgVar = erwuVar22.e;
                                                                        if (!evtgVar.c()) {
                                                                        }
                                                                        evpz.addAll(ekgbVarN2, erwuVar22.e);
                                                                        jSONArrayOptJSONArray3 = jSONObject3.optJSONArray("ordering");
                                                                        if (jSONArrayOptJSONArray3 != null) {
                                                                        }
                                                                        erwtVar.copyOnWrite();
                                                                        erwu erwuVar32 = (erwu) erwtVar.instance;
                                                                        evsxVar = erwuVar32.h;
                                                                        if (!evsxVar.c()) {
                                                                        }
                                                                        evpz.addAll(ekgbVarN3, erwuVar32.h);
                                                                        iB2 = erxc.b(((erwu) erwtVar.instance).d);
                                                                        if (iB2 != 0) {
                                                                            erwx erwxVar2 = (erwx) erwy.a.createBuilder();
                                                                            erwxVar2.a(jSONObject3.optString("low_value"));
                                                                            erwxVar2.a(jSONObject3.optString("high_value"));
                                                                            int iOptInt2 = jSONObject3.optInt("num_stars");
                                                                            erwxVar2.copyOnWrite();
                                                                            ((erwy) erwxVar2.instance).b = iOptInt2;
                                                                            jSONArrayOptJSONArray4 = jSONObject3.optJSONArray("threshold_answers");
                                                                            listAsList = Arrays.asList(new Integer[jSONObject3.optInt("num_stars")]);
                                                                            Collections.fill(listAsList, num2);
                                                                            if (jSONArrayOptJSONArray4 != null) {
                                                                                Collections.fill(listAsList, -1);
                                                                                while (i4 < jSONArrayOptJSONArray4.length()) {
                                                                                }
                                                                                break;
                                                                            }
                                                                            erwxVar2.copyOnWrite();
                                                                            erwy erwyVar22 = (erwy) erwxVar2.instance;
                                                                            evsxVar2 = erwyVar22.d;
                                                                            if (!evsxVar2.c()) {
                                                                            }
                                                                            evpz.addAll(listAsList, erwyVar22.d);
                                                                            erwy erwyVar32 = (erwy) erwxVar2.build();
                                                                            erwtVar.copyOnWrite();
                                                                            erwu erwuVar42 = (erwu) erwtVar.instance;
                                                                            erwyVar32.getClass();
                                                                            erwuVar42.f = erwyVar32;
                                                                            erwuVar42.b |= 1;
                                                                            break;
                                                                        }
                                                                        if ("smileys".equals(jSONObject3.optString("sprite_name"))) {
                                                                        }
                                                                        arrayList.add((erwu) erwtVar.build());
                                                                        int i1522 = i3 + 1;
                                                                        Log.d("Questions", String.format(Locale.US, "Parsed question %d of %d with content %s", Integer.valueOf(i1522), Integer.valueOf(jSONArray.length()), erwtVar.toString()));
                                                                        i9 = i1522;
                                                                        jSONArray3 = jSONArray;
                                                                        num2 = num2;
                                                                        activity3 = activity2;
                                                                        break;
                                                                    case 1123690512:
                                                                        if (string4.equals("multi-select")) {
                                                                            c = 1;
                                                                        }
                                                                        if (c != 0) {
                                                                        }
                                                                        erwtVar.copyOnWrite();
                                                                        ((erwu) erwtVar.instance).d = erxc.a(i2);
                                                                        jSONArrayOptJSONArray = jSONObject3.optJSONArray("threshold_answers");
                                                                        if (jSONArrayOptJSONArray != null) {
                                                                        }
                                                                        jSONArrayOptJSONArray2 = jSONObject3.optJSONArray("answers");
                                                                        if (jSONArrayOptJSONArray2 != null) {
                                                                        }
                                                                        erwtVar.copyOnWrite();
                                                                        erwu erwuVar222 = (erwu) erwtVar.instance;
                                                                        evtgVar = erwuVar222.e;
                                                                        if (!evtgVar.c()) {
                                                                        }
                                                                        evpz.addAll(ekgbVarN2, erwuVar222.e);
                                                                        jSONArrayOptJSONArray3 = jSONObject3.optJSONArray("ordering");
                                                                        if (jSONArrayOptJSONArray3 != null) {
                                                                        }
                                                                        erwtVar.copyOnWrite();
                                                                        erwu erwuVar322 = (erwu) erwtVar.instance;
                                                                        evsxVar = erwuVar322.h;
                                                                        if (!evsxVar.c()) {
                                                                        }
                                                                        evpz.addAll(ekgbVarN3, erwuVar322.h);
                                                                        iB2 = erxc.b(((erwu) erwtVar.instance).d);
                                                                        if (iB2 != 0) {
                                                                        }
                                                                        if ("smileys".equals(jSONObject3.optString("sprite_name"))) {
                                                                        }
                                                                        arrayList.add((erwu) erwtVar.build());
                                                                        int i15222 = i3 + 1;
                                                                        Log.d("Questions", String.format(Locale.US, "Parsed question %d of %d with content %s", Integer.valueOf(i15222), Integer.valueOf(jSONArray.length()), erwtVar.toString()));
                                                                        i9 = i15222;
                                                                        jSONArray3 = jSONArray;
                                                                        num2 = num2;
                                                                        activity3 = activity2;
                                                                        break;
                                                                    case 1500159696:
                                                                        if (string4.equals("open-text")) {
                                                                            c = 2;
                                                                        }
                                                                        if (c != 0) {
                                                                        }
                                                                        erwtVar.copyOnWrite();
                                                                        ((erwu) erwtVar.instance).d = erxc.a(i2);
                                                                        jSONArrayOptJSONArray = jSONObject3.optJSONArray("threshold_answers");
                                                                        if (jSONArrayOptJSONArray != null) {
                                                                        }
                                                                        jSONArrayOptJSONArray2 = jSONObject3.optJSONArray("answers");
                                                                        if (jSONArrayOptJSONArray2 != null) {
                                                                        }
                                                                        erwtVar.copyOnWrite();
                                                                        erwu erwuVar2222 = (erwu) erwtVar.instance;
                                                                        evtgVar = erwuVar2222.e;
                                                                        if (!evtgVar.c()) {
                                                                        }
                                                                        evpz.addAll(ekgbVarN2, erwuVar2222.e);
                                                                        jSONArrayOptJSONArray3 = jSONObject3.optJSONArray("ordering");
                                                                        if (jSONArrayOptJSONArray3 != null) {
                                                                        }
                                                                        erwtVar.copyOnWrite();
                                                                        erwu erwuVar3222 = (erwu) erwtVar.instance;
                                                                        evsxVar = erwuVar3222.h;
                                                                        if (!evsxVar.c()) {
                                                                        }
                                                                        evpz.addAll(ekgbVarN3, erwuVar3222.h);
                                                                        iB2 = erxc.b(((erwu) erwtVar.instance).d);
                                                                        if (iB2 != 0) {
                                                                        }
                                                                        if ("smileys".equals(jSONObject3.optString("sprite_name"))) {
                                                                        }
                                                                        arrayList.add((erwu) erwtVar.build());
                                                                        int i152222 = i3 + 1;
                                                                        Log.d("Questions", String.format(Locale.US, "Parsed question %d of %d with content %s", Integer.valueOf(i152222), Integer.valueOf(jSONArray.length()), erwtVar.toString()));
                                                                        i9 = i152222;
                                                                        jSONArray3 = jSONArray;
                                                                        num2 = num2;
                                                                        activity3 = activity2;
                                                                        break;
                                                                }
                                                            }
                                                            Activity activity5 = activity3;
                                                            erxdVar.copyOnWrite();
                                                            erxe erxeVar = (erxe) erxdVar.instance;
                                                            evtg evtgVar2 = erxeVar.b;
                                                            if (!evtgVar2.c()) {
                                                                erxeVar.b = evsn.mutableCopy(evtgVar2);
                                                            }
                                                            evpz.addAll(arrayList, erxeVar.b);
                                                            erxe erxeVar2 = (erxe) erxdVar.build();
                                                            if (erxeVar2 == null || erxeVar2.b.size() == 0) {
                                                                throw new drhx("Survey has no questions.");
                                                            }
                                                            int i16 = 0;
                                                            while (i16 < erxeVar2.b.size()) {
                                                                erwu erwuVar6 = (erwu) erxeVar2.b.get(i16);
                                                                if (erwuVar6.c.isEmpty()) {
                                                                    throw new drhx("Question #" + (i16 + 1) + " had no question text.");
                                                                }
                                                                int i17 = erwuVar6.d;
                                                                int iB4 = erxc.b(i17);
                                                                if (iB4 == 0) {
                                                                    i = i8;
                                                                } else {
                                                                    i = i8;
                                                                    if (iB4 != i) {
                                                                    }
                                                                    if (erwuVar6.e.size() != 0) {
                                                                        throw new drhx("Question #" + (i16 + 1) + " was missing answers.");
                                                                    }
                                                                    if (erwuVar6.h.size() == 0) {
                                                                        throw new drhx("Question #" + (i16 + 1) + " was missing an ordering, this likely is a GCS issue.");
                                                                    }
                                                                    iB = erxc.b(erwuVar6.d);
                                                                    if (iB != 0 && iB == 6) {
                                                                        erwyVar = erwuVar6.f;
                                                                        if (erwyVar == null) {
                                                                            erwyVar = erwy.a;
                                                                        }
                                                                        if (!TextUtils.isEmpty((String) erwyVar.c.get(0))) {
                                                                            erwy erwyVar5 = erwuVar6.f;
                                                                            if (erwyVar5 == null) {
                                                                                erwyVar5 = erwy.a;
                                                                            }
                                                                            if (!TextUtils.isEmpty((String) erwyVar5.c.get(1))) {
                                                                            }
                                                                        }
                                                                        throw new drhx("A rating question was missing its high/low text.");
                                                                    }
                                                                    i16++;
                                                                    i8 = i;
                                                                }
                                                                int iB5 = erxc.b(i17);
                                                                if (iB5 != 0 && iB5 == 3) {
                                                                    if (erwuVar6.e.size() != 0) {
                                                                    }
                                                                }
                                                                iB = erxc.b(erwuVar6.d);
                                                                if (iB != 0) {
                                                                    erwyVar = erwuVar6.f;
                                                                    if (erwyVar == null) {
                                                                    }
                                                                    if (!TextUtils.isEmpty((String) erwyVar.c.get(0))) {
                                                                    }
                                                                    throw new drhx("A rating question was missing its high/low text.");
                                                                }
                                                                i16++;
                                                                i8 = i;
                                                            }
                                                            ((drgx) drgwVar2).b();
                                                            dricVarA.c(str3);
                                                            drhq drhqVar = new drhq();
                                                            drhqVar.f("p", etdhVar13.g);
                                                            int iB6 = erxc.b(((erwu) erxeVar2.b.get(0)).d);
                                                            boolean z6 = iB6 != 0 && iB6 == 6 && ((erwu) erxeVar2.b.get(0)).g;
                                                            if (z3) {
                                                                activity = activity5;
                                                            } else {
                                                                if (etdhVar13.d) {
                                                                    z = z6;
                                                                } else {
                                                                    if (z6) {
                                                                        z = true;
                                                                    }
                                                                    activity = activity5;
                                                                }
                                                                activity = activity5;
                                                                if (new drih(activity).a.getResources().getBoolean(R.bool.hats_lib_prompt_should_display)) {
                                                                    fr frVarA = ((eg) activity).a();
                                                                    if (frVarA.h("com.google.android.libraries.hats20.PromptDialogFragment") == null) {
                                                                        drhh drhhVar = new drhh();
                                                                        Bundle bundle2 = new Bundle();
                                                                        bundle2.putString("SiteId", str3);
                                                                        bundle2.putByteArray("Survey", etdhVar13.toByteArray());
                                                                        bundle2.putByteArray("SurveyPayload", erxeVar2.toByteArray());
                                                                        bundle2.putParcelable("AnswerBeacon", drhqVar);
                                                                        if (num4 != null) {
                                                                            bundle2.putInt("RequestCode", num4.intValue());
                                                                        }
                                                                        bundle2.putBoolean("IsRatingBanner", z);
                                                                        bundle2.putBoolean("BottomSheet", false);
                                                                        bundle2.putInt("hatsDisplayLogo", R.drawable.product_logo_googleg_color_24);
                                                                        drhhVar.at(bundle2);
                                                                        cg cgVar = new cg(frVarA);
                                                                        cgVar.t(0, drhhVar, "com.google.android.libraries.hats20.PromptDialogFragment");
                                                                        cgVar.k();
                                                                    } else {
                                                                        Log.w("HatsLibClient", "PromptDialog was already open, bailing out.");
                                                                    }
                                                                    return;
                                                                }
                                                            }
                                                            SurveyPromptActivity.H(activity, str3, etdhVar13, erxeVar2, drhqVar, num4, false, false, R.drawable.product_logo_googleg_color_24);
                                                            return;
                                                        } catch (drhx | JSONException e) {
                                                            Log.e("HatsLibClient", a.a(str3, "Failed to parse JSON for survey payload with site ID ", "."), e);
                                                        }
                                                    }
                                                }
                                            } catch (drhx e2) {
                                                Log.e("HatsLibClient", e2.getMessage());
                                            } catch (JSONException e3) {
                                                Log.e("HatsLibClient", a.a(str3, "Failed to parse JSON for survey with site ID ", "."), e3);
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                throw th;
                            }
                        }
                    }
                }
            }
            finish();
        }
    }
}
