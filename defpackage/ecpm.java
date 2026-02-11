package defpackage;

import android.accounts.Account;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import j$.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class ecpm {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r20v0, resolved type: E */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0209, code lost:
    
        if (r0 != false) goto L94;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0430 A[Catch: all -> 0x05b6, TryCatch #1 {, blocks: (B:4:0x000c, B:6:0x001a, B:7:0x002c, B:9:0x003d, B:11:0x0041, B:20:0x0056, B:16:0x004d, B:17:0x0052, B:21:0x0066, B:23:0x006a, B:30:0x007b, B:27:0x0074, B:28:0x0079, B:31:0x008b, B:33:0x0091, B:34:0x00a8, B:36:0x00aa, B:38:0x00b8, B:40:0x00cd, B:42:0x00f4, B:43:0x010a, B:45:0x010c, B:47:0x0115, B:49:0x011b, B:50:0x0133, B:52:0x0135, B:54:0x013b, B:55:0x0155, B:57:0x0157, B:59:0x015c, B:70:0x01ad, B:71:0x01be, B:60:0x0164, B:62:0x016c, B:64:0x0185, B:65:0x0194, B:67:0x0198, B:69:0x019e, B:73:0x01c0, B:75:0x01cf, B:77:0x01d5, B:79:0x01db, B:80:0x01dd, B:113:0x0252, B:114:0x0263, B:83:0x01e9, B:94:0x020b, B:96:0x0211, B:97:0x0213, B:110:0x023f, B:111:0x0250, B:100:0x021f, B:104:0x0228, B:105:0x022f, B:106:0x0235, B:107:0x0236, B:89:0x01f5, B:90:0x01fb, B:91:0x01fc, B:92:0x0203, B:116:0x0265, B:120:0x026e, B:122:0x0274, B:124:0x027d, B:126:0x029f, B:129:0x02aa, B:131:0x02b0, B:133:0x02bf, B:135:0x030d, B:136:0x0313, B:137:0x0320, B:139:0x0328, B:141:0x0333, B:143:0x033b, B:144:0x033e, B:148:0x034d, B:147:0x0346, B:149:0x0383, B:151:0x0389, B:156:0x039f, B:158:0x03ab, B:160:0x03af, B:161:0x03b1, B:163:0x03b5, B:235:0x048a, B:236:0x0498, B:165:0x03bf, B:166:0x03c5, B:168:0x03cb, B:173:0x03de, B:179:0x03e9, B:198:0x0415, B:199:0x0423, B:203:0x042c, B:205:0x0430, B:207:0x0437, B:211:0x0442, B:213:0x044a, B:215:0x0451, B:234:0x047b, B:214:0x044f, B:206:0x0435, B:239:0x049e, B:241:0x04cf, B:243:0x04da, B:244:0x04e5, B:242:0x04d3, B:246:0x04e8, B:248:0x04fc, B:250:0x0535, B:251:0x053e, B:253:0x0580, B:254:0x058b, B:252:0x0579, B:154:0x0398, B:155:0x039d, B:127:0x02a6, B:123:0x0279, B:119:0x026c, B:256:0x058d, B:257:0x05b4, B:39:0x00bb), top: B:265:0x000c, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0435 A[Catch: all -> 0x05b6, TryCatch #1 {, blocks: (B:4:0x000c, B:6:0x001a, B:7:0x002c, B:9:0x003d, B:11:0x0041, B:20:0x0056, B:16:0x004d, B:17:0x0052, B:21:0x0066, B:23:0x006a, B:30:0x007b, B:27:0x0074, B:28:0x0079, B:31:0x008b, B:33:0x0091, B:34:0x00a8, B:36:0x00aa, B:38:0x00b8, B:40:0x00cd, B:42:0x00f4, B:43:0x010a, B:45:0x010c, B:47:0x0115, B:49:0x011b, B:50:0x0133, B:52:0x0135, B:54:0x013b, B:55:0x0155, B:57:0x0157, B:59:0x015c, B:70:0x01ad, B:71:0x01be, B:60:0x0164, B:62:0x016c, B:64:0x0185, B:65:0x0194, B:67:0x0198, B:69:0x019e, B:73:0x01c0, B:75:0x01cf, B:77:0x01d5, B:79:0x01db, B:80:0x01dd, B:113:0x0252, B:114:0x0263, B:83:0x01e9, B:94:0x020b, B:96:0x0211, B:97:0x0213, B:110:0x023f, B:111:0x0250, B:100:0x021f, B:104:0x0228, B:105:0x022f, B:106:0x0235, B:107:0x0236, B:89:0x01f5, B:90:0x01fb, B:91:0x01fc, B:92:0x0203, B:116:0x0265, B:120:0x026e, B:122:0x0274, B:124:0x027d, B:126:0x029f, B:129:0x02aa, B:131:0x02b0, B:133:0x02bf, B:135:0x030d, B:136:0x0313, B:137:0x0320, B:139:0x0328, B:141:0x0333, B:143:0x033b, B:144:0x033e, B:148:0x034d, B:147:0x0346, B:149:0x0383, B:151:0x0389, B:156:0x039f, B:158:0x03ab, B:160:0x03af, B:161:0x03b1, B:163:0x03b5, B:235:0x048a, B:236:0x0498, B:165:0x03bf, B:166:0x03c5, B:168:0x03cb, B:173:0x03de, B:179:0x03e9, B:198:0x0415, B:199:0x0423, B:203:0x042c, B:205:0x0430, B:207:0x0437, B:211:0x0442, B:213:0x044a, B:215:0x0451, B:234:0x047b, B:214:0x044f, B:206:0x0435, B:239:0x049e, B:241:0x04cf, B:243:0x04da, B:244:0x04e5, B:242:0x04d3, B:246:0x04e8, B:248:0x04fc, B:250:0x0535, B:251:0x053e, B:253:0x0580, B:254:0x058b, B:252:0x0579, B:154:0x0398, B:155:0x039d, B:127:0x02a6, B:123:0x0279, B:119:0x026c, B:256:0x058d, B:257:0x05b4, B:39:0x00bb), top: B:265:0x000c, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x044a A[Catch: all -> 0x05b6, TryCatch #1 {, blocks: (B:4:0x000c, B:6:0x001a, B:7:0x002c, B:9:0x003d, B:11:0x0041, B:20:0x0056, B:16:0x004d, B:17:0x0052, B:21:0x0066, B:23:0x006a, B:30:0x007b, B:27:0x0074, B:28:0x0079, B:31:0x008b, B:33:0x0091, B:34:0x00a8, B:36:0x00aa, B:38:0x00b8, B:40:0x00cd, B:42:0x00f4, B:43:0x010a, B:45:0x010c, B:47:0x0115, B:49:0x011b, B:50:0x0133, B:52:0x0135, B:54:0x013b, B:55:0x0155, B:57:0x0157, B:59:0x015c, B:70:0x01ad, B:71:0x01be, B:60:0x0164, B:62:0x016c, B:64:0x0185, B:65:0x0194, B:67:0x0198, B:69:0x019e, B:73:0x01c0, B:75:0x01cf, B:77:0x01d5, B:79:0x01db, B:80:0x01dd, B:113:0x0252, B:114:0x0263, B:83:0x01e9, B:94:0x020b, B:96:0x0211, B:97:0x0213, B:110:0x023f, B:111:0x0250, B:100:0x021f, B:104:0x0228, B:105:0x022f, B:106:0x0235, B:107:0x0236, B:89:0x01f5, B:90:0x01fb, B:91:0x01fc, B:92:0x0203, B:116:0x0265, B:120:0x026e, B:122:0x0274, B:124:0x027d, B:126:0x029f, B:129:0x02aa, B:131:0x02b0, B:133:0x02bf, B:135:0x030d, B:136:0x0313, B:137:0x0320, B:139:0x0328, B:141:0x0333, B:143:0x033b, B:144:0x033e, B:148:0x034d, B:147:0x0346, B:149:0x0383, B:151:0x0389, B:156:0x039f, B:158:0x03ab, B:160:0x03af, B:161:0x03b1, B:163:0x03b5, B:235:0x048a, B:236:0x0498, B:165:0x03bf, B:166:0x03c5, B:168:0x03cb, B:173:0x03de, B:179:0x03e9, B:198:0x0415, B:199:0x0423, B:203:0x042c, B:205:0x0430, B:207:0x0437, B:211:0x0442, B:213:0x044a, B:215:0x0451, B:234:0x047b, B:214:0x044f, B:206:0x0435, B:239:0x049e, B:241:0x04cf, B:243:0x04da, B:244:0x04e5, B:242:0x04d3, B:246:0x04e8, B:248:0x04fc, B:250:0x0535, B:251:0x053e, B:253:0x0580, B:254:0x058b, B:252:0x0579, B:154:0x0398, B:155:0x039d, B:127:0x02a6, B:123:0x0279, B:119:0x026c, B:256:0x058d, B:257:0x05b4, B:39:0x00bb), top: B:265:0x000c, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x044f A[Catch: all -> 0x05b6, TryCatch #1 {, blocks: (B:4:0x000c, B:6:0x001a, B:7:0x002c, B:9:0x003d, B:11:0x0041, B:20:0x0056, B:16:0x004d, B:17:0x0052, B:21:0x0066, B:23:0x006a, B:30:0x007b, B:27:0x0074, B:28:0x0079, B:31:0x008b, B:33:0x0091, B:34:0x00a8, B:36:0x00aa, B:38:0x00b8, B:40:0x00cd, B:42:0x00f4, B:43:0x010a, B:45:0x010c, B:47:0x0115, B:49:0x011b, B:50:0x0133, B:52:0x0135, B:54:0x013b, B:55:0x0155, B:57:0x0157, B:59:0x015c, B:70:0x01ad, B:71:0x01be, B:60:0x0164, B:62:0x016c, B:64:0x0185, B:65:0x0194, B:67:0x0198, B:69:0x019e, B:73:0x01c0, B:75:0x01cf, B:77:0x01d5, B:79:0x01db, B:80:0x01dd, B:113:0x0252, B:114:0x0263, B:83:0x01e9, B:94:0x020b, B:96:0x0211, B:97:0x0213, B:110:0x023f, B:111:0x0250, B:100:0x021f, B:104:0x0228, B:105:0x022f, B:106:0x0235, B:107:0x0236, B:89:0x01f5, B:90:0x01fb, B:91:0x01fc, B:92:0x0203, B:116:0x0265, B:120:0x026e, B:122:0x0274, B:124:0x027d, B:126:0x029f, B:129:0x02aa, B:131:0x02b0, B:133:0x02bf, B:135:0x030d, B:136:0x0313, B:137:0x0320, B:139:0x0328, B:141:0x0333, B:143:0x033b, B:144:0x033e, B:148:0x034d, B:147:0x0346, B:149:0x0383, B:151:0x0389, B:156:0x039f, B:158:0x03ab, B:160:0x03af, B:161:0x03b1, B:163:0x03b5, B:235:0x048a, B:236:0x0498, B:165:0x03bf, B:166:0x03c5, B:168:0x03cb, B:173:0x03de, B:179:0x03e9, B:198:0x0415, B:199:0x0423, B:203:0x042c, B:205:0x0430, B:207:0x0437, B:211:0x0442, B:213:0x044a, B:215:0x0451, B:234:0x047b, B:214:0x044f, B:206:0x0435, B:239:0x049e, B:241:0x04cf, B:243:0x04da, B:244:0x04e5, B:242:0x04d3, B:246:0x04e8, B:248:0x04fc, B:250:0x0535, B:251:0x053e, B:253:0x0580, B:254:0x058b, B:252:0x0579, B:154:0x0398, B:155:0x039d, B:127:0x02a6, B:123:0x0279, B:119:0x026c, B:256:0x058d, B:257:0x05b4, B:39:0x00bb), top: B:265:0x000c, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x045a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(ecpr ecprVar) {
        ekgb ekgbVarN;
        long jLongValue;
        int iA;
        int iA2;
        int iA3;
        String str;
        String str2;
        String string;
        boolean zContains;
        boolean zContains2;
        int i;
        int i2;
        ecqf ecqfVar = ecqf.a;
        ecsc ecscVar = new ecsc();
        AtomicBoolean atomicBoolean = ecqf.b;
        synchronized (atomicBoolean) {
            exfs exfsVar = (exfs) exft.a.createBuilder();
            Integer num = ecprVar.c;
            if (num != null) {
                int iIntValue = num.intValue();
                exfsVar.copyOnWrite();
                exft exftVar = (exft) exfsVar.instance;
                exftVar.b |= 1;
                exftVar.c = iIntValue;
            }
            ecsj ecsjVar = ecrz.c;
            if (ecrz.c(fblk.b(ecrz.b))) {
                ecpo ecpoVar = ecprVar.i;
                if (ecpoVar != null) {
                    int iOrdinal = ecpoVar.ordinal();
                    if (iOrdinal == 0) {
                        i2 = 3;
                    } else if (iOrdinal == 1) {
                        i2 = 4;
                    } else {
                        if (iOrdinal != 2) {
                            throw new RuntimeException(null, null);
                        }
                        i2 = 2;
                    }
                    exfsVar.copyOnWrite();
                    exft exftVar2 = (exft) exfsVar.instance;
                    exftVar2.e = i2 - 2;
                    exftVar2.b |= 2;
                }
                ecpq ecpqVar = ecprVar.h;
                if (ecpqVar != null) {
                    int iOrdinal2 = ecpqVar.ordinal();
                    if (iOrdinal2 == 0) {
                        i = 4;
                    } else {
                        if (iOrdinal2 != 1) {
                            throw new RuntimeException(null, null);
                        }
                        i = 3;
                    }
                    exfsVar.copyOnWrite();
                    exft exftVar3 = (exft) exfsVar.instance;
                    exftVar3.f = i - 2;
                    exftVar3.b |= 4;
                }
            }
            if (atomicBoolean.get()) {
                long j = ecse.a;
                ecqfVar.e(8, ecprVar.l);
                exfsVar.a(8);
                ecqfVar.d((exft) exfsVar.build(), ecscVar, ecprVar.a);
                return;
            }
            ecqt ecqtVar = ecprVar.l;
            ecqfVar.e = ecqtVar;
            ecqu ecquVar = ecqu.POPUP;
            ecqg ecqgVar = ecqfVar.c;
            if (ecqtVar.b() == null) {
                long j2 = ecse.a;
            } else {
                ecqgVar.d.put(ecqtVar.b(), ecqtVar);
                ecqgVar.e.put(ecqtVar.b(), ecquVar);
            }
            String strB = ecqtVar.b();
            ecpp ecppVar = ecprVar.d;
            ecqgVar.f.put(strB, ecppVar);
            ecqfVar.d = ecppVar;
            Activity activity = ecprVar.a;
            diep diepVar = ecqfVar.i;
            long j3 = ecqtVar.e;
            long j4 = ecse.a;
            if (Instant.now().toEpochMilli() - j3 > ecse.a) {
                Log.w("SurveyController", "Cancelling show request since SurveyData was expired.");
                ecqfVar.e(9, ecqtVar);
                exfsVar.a(9);
                ecqfVar.d((exft) exfsVar.build(), ecscVar, activity);
                return;
            }
            activity.getPackageName();
            if (ecqfVar.k > j3) {
                ecsj ecsjVar2 = ecrz.c;
                ecrz.c(fbln.a.get().a(ecrz.b));
                Log.w("SurveyController", "Cancelling show request since SurveyData was older than oldest valid trigger request.");
                ecqfVar.e(9, ecqtVar);
                exfsVar.a(9);
                ecqfVar.d((exft) exfsVar.build(), ecscVar, activity);
                return;
            }
            if (activity.isFinishing()) {
                Log.w("SurveyController", "Cancelling show request since activity was finishing.");
                ecqfVar.e(2, ecqtVar);
                exfsVar.a(4);
                ecqfVar.d((exft) exfsVar.build(), ecscVar, ecprVar.a);
                return;
            }
            if (activity.isDestroyed()) {
                Log.w("SurveyController", "Cancelling show request since activity was destroyed.");
                ecqfVar.e(1, ecqtVar);
                exfsVar.a(3);
                ecqfVar.d((exft) exfsVar.build(), ecscVar, ecprVar.a);
                return;
            }
            expq expqVar = ecqtVar.b;
            if (expqVar == null) {
                Log.w("SurveyController", "Survey payload was null.");
            } else {
                if (expqVar.g.size() != 0) {
                    ecsj ecsjVar3 = ecrz.c;
                    if (ecrz.c(fblk.b(ecrz.b)) && !ecse.l(activity)) {
                        ecpo ecpoVar2 = ecprVar.i;
                        exoc exocVar = expqVar.d;
                        if (exocVar == null) {
                            exocVar = exoc.b;
                        }
                        evsz evszVar = new evsz(exocVar.f, exoc.a);
                        if (ecpoVar2 != null) {
                            int iOrdinal3 = ecpoVar2.ordinal();
                            if (iOrdinal3 == 0) {
                                zContains = evszVar.contains(exob.COMPLETION_STYLE_CARD);
                            } else {
                                if (iOrdinal3 != 1) {
                                    if (iOrdinal3 != 2) {
                                        throw new RuntimeException(null, null);
                                    }
                                    ecpq ecpqVar2 = ecprVar.h;
                                    exoi exoiVar = expqVar.e;
                                    if (exoiVar == null) {
                                        exoiVar = exoi.b;
                                    }
                                    evsz evszVar2 = new evsz(exoiVar.f, exoi.a);
                                    if (ecpqVar2 != null) {
                                        int iOrdinal4 = ecpqVar2.ordinal();
                                        if (iOrdinal4 == 0) {
                                            zContains2 = evszVar2.contains(exoh.PROMPT_STYLE_FIRST_CARD_MODAL);
                                        } else {
                                            if (iOrdinal4 != 1) {
                                                throw new RuntimeException(null, null);
                                            }
                                            zContains2 = evszVar2.contains(exoh.PROMPT_STYLE_FIRST_CARD_NON_MODAL);
                                        }
                                        if (zContains2) {
                                        }
                                    }
                                    ecqfVar.e(5, ecqtVar);
                                    exfsVar.a(11);
                                    ecqfVar.d((exft) exfsVar.build(), ecscVar, activity);
                                    return;
                                }
                                zContains = evszVar.contains(exob.COMPLETION_STYLE_TOAST);
                            }
                        }
                        ecqfVar.e(4, ecqtVar);
                        exfsVar.a(10);
                        ecqfVar.d((exft) exfsVar.build(), ecscVar, activity);
                        return;
                    }
                    Account account = ecprVar.f;
                    ecqfVar.f = account == null ? "" : account.name;
                    List list = ecprVar.g;
                    if (list == null) {
                        int i3 = ekgb.d;
                        ekgbVarN = ekoe.a;
                    } else {
                        ekgbVarN = ekgb.n(list);
                    }
                    ecqfVar.g = ekgbVarN;
                    String strB2 = ecqtVar.b();
                    ekgb ekgbVar = ecqfVar.g;
                    Map map = ecqgVar.b;
                    map.put(strB2, ekgbVar);
                    String str3 = ecqtVar.a;
                    String strB3 = ecqtVar.b();
                    ecqp ecqpVar = new ecqp();
                    ecqpVar.b = ecqfVar.f;
                    ekgb ekgbVar2 = ecrz.d() ? (ekgb) map.get(strB3) : ecqfVar.g;
                    if (ekgbVar2 != null && !ekgbVar2.isEmpty()) {
                        expu expuVar = (expu) expx.a.createBuilder();
                        int size = ekgbVar2.size();
                        int i4 = 0;
                        while (i4 < size) {
                            lcb lcbVar = (lcb) ekgbVar2.get(i4);
                            expv expvVar = (expv) expw.a.createBuilder();
                            ekgb ekgbVar3 = ekgbVar2;
                            String str4 = (String) lcbVar.a;
                            expvVar.copyOnWrite();
                            int i5 = size;
                            expw expwVar = (expw) expvVar.instance;
                            str4.getClass();
                            expwVar.b = str4;
                            String str5 = (String) lcbVar.b;
                            expvVar.copyOnWrite();
                            expw expwVar2 = (expw) expvVar.instance;
                            str5.getClass();
                            expwVar2.c = str5;
                            expw expwVar3 = (expw) expvVar.build();
                            expuVar.copyOnWrite();
                            expx expxVar = (expx) expuVar.instance;
                            expwVar3.getClass();
                            evtg evtgVar = expxVar.b;
                            if (!evtgVar.c()) {
                                expxVar.b = evsn.mutableCopy(evtgVar);
                            }
                            expxVar.b.add(expwVar3);
                            i4++;
                            ekgbVar2 = ekgbVar3;
                            size = i5;
                        }
                        PackageManager packageManager = activity.getPackageManager();
                        string = "Unknown";
                        if (packageManager != null) {
                            try {
                                PackageInfo packageInfo = packageManager.getPackageInfo(activity.getPackageName(), 0);
                                string = packageInfo != null ? !TextUtils.isEmpty(packageInfo.versionName) ? packageInfo.versionName : Integer.toString(packageInfo.versionCode) : "Unknown";
                            } catch (PackageManager.NameNotFoundException e) {
                                Log.e("SurveyUtils", "Exception while retrieving application information.", e);
                            }
                        }
                        expt exptVar = (expt) expy.a.createBuilder();
                        expx expxVar2 = (expx) expuVar.build();
                        exptVar.copyOnWrite();
                        expy expyVar = (expy) exptVar.instance;
                        expxVar2.getClass();
                        expyVar.c = expxVar2;
                        expyVar.b |= 1;
                        exptVar.copyOnWrite();
                        expy expyVar2 = (expy) exptVar.instance;
                        string.getClass();
                        expyVar2.d = string;
                        ecqpVar.c = (expy) exptVar.build();
                    }
                    if (ecrz.d()) {
                        Long l = (Long) ecqfVar.c.c.get(str3);
                        jLongValue = l == null ? 0L : l.longValue();
                    } else {
                        jLongValue = ecqfVar.h;
                    }
                    ecqpVar.d = jLongValue;
                    ecqpVar.f = ecqfVar.j;
                    if (!ecse.l(activity)) {
                        ecqf.c();
                        String str6 = ecqfVar.l;
                        fr frVarA = ((eg) activity).a();
                        if (frVarA.h("com.google.android.libraries.surveys.internal.PromptDialogFragment") == null) {
                            String str7 = ecqtVar.a;
                            exqw exqwVar = ecqtVar.c;
                            Integer num2 = ecprVar.e;
                            ecpo ecpoVar3 = ecprVar.i;
                            ecpq ecpqVar3 = ecprVar.h;
                            boolean z = ecprVar.j;
                            boolean z2 = ecprVar.k;
                            Bundle bundle = new Bundle();
                            bundle.putString("TriggerId", str7);
                            bundle.putByteArray("SurveyPayload", expqVar.toByteArray());
                            bundle.putByteArray("SurveySession", exqwVar.toByteArray());
                            bundle.putParcelable("Answer", ecqpVar);
                            if (num2 != null) {
                                num2.intValue();
                                bundle.putInt("RequestCode", 1);
                            }
                            bundle.putInt("LogoResId", 0);
                            bundle.putSerializable("SurveyCompletionCode", ecpoVar3);
                            bundle.putSerializable("SurveyPromptCode", ecpqVar3);
                            bundle.putString("SurveyActivityClassName", "com.google.android.libraries.surveys.internal.view.SurveyActivity");
                            bundle.putBoolean("keepNextButtonForLastQuestion", false);
                            bundle.putBoolean("isCarDisplayFullyReachable", z);
                            bundle.putBoolean("isCarDisplayRightOfUser", z2);
                            ea eaVarFf = ea.ff(activity, "com.google.android.libraries.surveys.internal.view.PromptDialogFragment", bundle);
                            cg cgVar = new cg(frVarA);
                            cgVar.x(ecprVar.b, eaVarFf, "com.google.android.libraries.surveys.internal.PromptDialogFragment");
                            cgVar.k();
                        } else {
                            Log.w("SurveyNavigator", "PromptDialog was already open, bailing out.");
                        }
                        ecqfVar.d((exft) exfsVar.build(), ecscVar, ecprVar.a);
                        return;
                    }
                    expi expiVar = expqVar.c;
                    if (expiVar == null) {
                        expiVar = expi.a;
                    }
                    if (!expiVar.b) {
                        for (exqd exqdVar : expqVar.g) {
                            int i6 = exqdVar.i;
                            int iA4 = exqc.a(i6);
                            if (iA4 != 0 && iA4 == 3) {
                                iA = exqc.a(i6);
                                if (iA != 0 && iA == 5) {
                                    iA2 = exqh.a((exqdVar.c != 6 ? (exqi) exqdVar.d : exqi.a).b);
                                    if (iA2 == 0 && iA2 == 6) {
                                    }
                                    iA3 = exqh.a((exqdVar.c != 6 ? (exqi) exqdVar.d : exqi.a).b);
                                    if (iA3 != 0) {
                                        if (iA3 == 2) {
                                            str = "RATING_TYPE_UNKNOWN";
                                        } else if (iA3 == 3) {
                                            str = "RATING_TYPE_SMILEYS";
                                        } else if (iA3 == 4) {
                                            str = "RATING_TYPE_STARS";
                                        } else if (iA3 == 5) {
                                            str = "RATING_TYPE_NUMBERS";
                                        } else if (iA3 == 6) {
                                            str = "RATING_TYPE_THUMBS_UP_THUMBS_DOWN";
                                        }
                                        Log.e("WearPayloadValidator", String.format("Rating type %s is not supported for wear surveys.", str));
                                    }
                                    str = "UNRECOGNIZED";
                                    Log.e("WearPayloadValidator", String.format("Rating type %s is not supported for wear surveys.", str));
                                }
                            } else {
                                int iA5 = exqc.a(i6);
                                if (iA5 != 0 && iA5 == 5) {
                                    iA = exqc.a(i6);
                                    if (iA != 0) {
                                        iA2 = exqh.a((exqdVar.c != 6 ? (exqi) exqdVar.d : exqi.a).b);
                                        if (iA2 == 0) {
                                        }
                                        iA3 = exqh.a((exqdVar.c != 6 ? (exqi) exqdVar.d : exqi.a).b);
                                        if (iA3 != 0) {
                                        }
                                        str = "UNRECOGNIZED";
                                        Log.e("WearPayloadValidator", String.format("Rating type %s is not supported for wear surveys.", str));
                                    }
                                }
                                int iA6 = exqc.a(i6);
                                if (iA6 != 0) {
                                    if (iA6 == 2) {
                                        str2 = "QUESTION_TYPE_UNKNOWN";
                                    } else if (iA6 == 3) {
                                        str2 = "QUESTION_TYPE_SINGLE_SELECT";
                                    } else if (iA6 == 4) {
                                        str2 = "QUESTION_TYPE_MULTI_SELECT";
                                    } else if (iA6 == 5) {
                                        str2 = "QUESTION_TYPE_RATING";
                                    } else if (iA6 == 6) {
                                        str2 = "QUESTION_TYPE_OPEN_TEXT";
                                    }
                                    Log.e("WearPayloadValidator", String.format("Question type %s is not supported for wear surveys.", str2));
                                }
                                str2 = "UNRECOGNIZED";
                                Log.e("WearPayloadValidator", String.format("Question type %s is not supported for wear surveys.", str2));
                            }
                        }
                        ecqf.c();
                        String str8 = ecqtVar.a;
                        exqw exqwVar2 = ecqtVar.c;
                        Integer num3 = ecprVar.e;
                        Intent intent = new Intent();
                        intent.setClassName(activity, "com.google.android.libraries.surveys.internal.wear.view.SurveyWearActivity");
                        intent.putExtra("TriggerId", str8);
                        intent.putExtra("SurveyPayload", expqVar.toByteArray());
                        intent.putExtra("SurveySession", exqwVar2.toByteArray());
                        intent.putExtra("Answer", ecqpVar);
                        if (num3 == null) {
                            activity.startActivity(intent);
                        } else {
                            num3.intValue();
                            activity.startActivityForResult(intent, 1);
                        }
                        ecqfVar.d((exft) exfsVar.build(), ecscVar, ecprVar.a);
                        return;
                    }
                    Log.e("WearPayloadValidator", "Invitation card is not supported for wear surveys.");
                    exfsVar.a(7);
                    ecqfVar.d((exft) exfsVar.build(), ecscVar, ecprVar.a);
                    return;
                }
                Log.w("SurveyController", "Survey contains no questions. Survey trigger id: ".concat(String.valueOf(ecqtVar.a)));
                String str9 = ecqtVar.d;
                if (!TextUtils.isEmpty(str9)) {
                    Log.w("SurveyController", "No survey available reason: ".concat(String.valueOf(str9)));
                }
                ekgb ekgbVar4 = ecqtVar.f;
                if (ekgbVar4 != null && !ekgbVar4.isEmpty()) {
                    Log.w("SurveyController", "Backend errors are: ".concat(ekgbVar4.toString()));
                }
            }
            ecqfVar.e(7, ecqtVar);
            exfsVar.a(7);
            ecqfVar.d((exft) exfsVar.build(), ecscVar, ecprVar.a);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(ecpx ecpxVar) {
        ecpxVar.getClass();
        String str = ecpxVar.d;
        ecqf ecqfVar = ecqf.a;
        ecqfVar.j = ejwk.b(str);
        if (TextUtils.isEmpty(ecqfVar.j)) {
            Log.d("SurveyController", "API key was not set or set empty by the client. API key is needed if survey is targeted for signed out users as well. For surveys targeted for only signin users, api key is not needed.");
        }
        ecro ecroVarA = ecqfVar.a(ecpxVar, ecqfVar.j);
        faeh faehVar = (faeh) faei.a.createBuilder();
        String str2 = ecqfVar.j;
        faehVar.copyOnWrite();
        faei faeiVar = (faei) faehVar.instance;
        str2.getClass();
        faeiVar.b = str2;
        faehVar.copyOnWrite();
        ((faei) faehVar.instance).c = 2;
        final faei faeiVar2 = (faei) faehVar.build();
        ecro ecroVarA2 = ecqfVar.a(ecpxVar, "AIzaSyBmGDOmYcGmylWMKTdQxmf5vXWAuybv7qA");
        final ecqe ecqeVar = new ecqe(ecqfVar, ecpxVar, ecroVarA);
        if (faeiVar2 == null) {
            Log.e("NetworkCallerGrpc", "Survey startup config request was null");
            return;
        }
        long j = ecse.a;
        final ecrh ecrhVar = (ecrh) ecroVarA2;
        ecqx.a().execute(new Runnable() { // from class: ecra
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                ecrhVar.g(faeiVar2, ecqeVar);
            }
        });
    }
}
