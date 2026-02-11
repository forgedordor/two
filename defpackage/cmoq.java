package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.apps.messaging.R;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmoq {
    private static final ekrg d = ekrg.c("com/google/android/apps/messaging/shared/sms/MmsDebugUtils");
    public final Context a;
    public final cogw b;
    public final cqjy c;
    private final crqv e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmoq(Context context, cogw cogwVar, crqv crqvVar, cqjy cqjyVar) {
        this.a = context;
        this.b = cogwVar;
        this.e = crqvVar;
        this.c = cqjyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static lx a(byte[] bArr) throws cmor {
        lh lhVarA = null;
        if (bArr != null) {
            try {
                lhVarA = new ls(bArr, true).a();
            } catch (RuntimeException e) {
                ekrw ekrwVarE = d.e();
                ekrwVarE.X(eksq.a, "Bugle");
                ((ekrd) ((ekrd) ((ekrd) ekrwVarE).g(e)).h("com/google/android/apps/messaging/shared/sms/MmsDebugUtils", "parsePduForAnyCarrier", 'g', "MmsDebugUtils.java")).q("parsePduForAnyCarrier: Failed to parse PDU with content disposition");
            }
            if (lhVarA == null) {
                try {
                    lhVarA = new ls(bArr, false).a();
                } catch (RuntimeException e2) {
                    ekrw ekrwVarE2 = d.e();
                    ekrwVarE2.X(eksq.a, "Bugle");
                    ((ekrd) ((ekrd) ((ekrd) ekrwVarE2).g(e2)).h("com/google/android/apps/messaging/shared/sms/MmsDebugUtils", "parsePduForAnyCarrier", 'n', "MmsDebugUtils.java")).q("parsePduForAnyCarrier: Failed to parse PDU without content disposition");
                }
            }
        }
        if (lhVarA instanceof lx) {
            return (lx) lhVarA;
        }
        ekrw ekrwVarI = d.i();
        ekrwVarI.X(eksq.a, "Bugle");
        ((ekrd) ((ekrd) ekrwVarI).h("com/google/android/apps/messaging/shared/sms/MmsDebugUtils", "receiveFromDumpFile", 121, "MmsDebugUtils.java")).q("receiveFromDumpFile: Parsing retrieved PDU failure");
        throw new cmor(2, "Failed reading dump file");
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v2, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public final File b(String str, ekgb ekgbVar) throws IOException {
        File fileA = this.c.a(str, true, this.a);
        ekrw ekrwVarH = d.h();
        ekrwVarH.X(eksq.a, "Bugle");
        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/sms/MmsDebugUtils", "writeDumpFile", 212, "MmsDebugUtils.java")).t("dump mms filename: %s", fileA.getAbsolutePath());
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileA);
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                try {
                    ekqh it = ekgbVar.iterator();
                    while (it.hasNext()) {
                        bufferedOutputStream.write((byte[]) it.next());
                    }
                    bufferedOutputStream.close();
                    cqjo.a(fileA);
                    fileOutputStream.close();
                    return fileA;
                } finally {
                }
            } finally {
            }
        } catch (IOException e) {
            ekrw ekrwVarI = d.i();
            ekrwVarI.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ((ekrd) ekrwVarI).g(e)).h("com/google/android/apps/messaging/shared/sms/MmsDebugUtils", "writeDumpFile", 221, "MmsDebugUtils.java")).t("dumpPdu: %s", e);
            return fileA;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String c(lh lhVar) {
        String str = null;
        if (lhVar instanceof lx) {
            lx lxVar = (lx) lhVar;
            if (lxVar.k() != null) {
                str = new String(lxVar.k());
            } else if (lxVar.l() != null) {
                str = new String(lxVar.l());
            }
        }
        return (TextUtils.isEmpty(str) ? "" : String.valueOf(str).concat("_")).concat(String.valueOf(this.b.g().toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(byte[] bArr, lh lhVar) throws IOException {
        String strB;
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        String str = (lhVar == null || lhVar.a() != 130) ? "" : "_wappush_";
        String str2 = "mmsdump-" + str + c(lhVar) + "_email";
        b(str2, ekgb.r(bArr));
        if (lhVar != null) {
            String strConcat = str2.concat("_email");
            StringBuilder sb = new StringBuilder();
            for (int i = 129; i <= 191; i++) {
                lq lqVar = lhVar.a;
                int i2 = 0;
                switch (i) {
                    case 129:
                    case 130:
                    case 151:
                        lg[] lgVarArrL = lqVar.l(i);
                        if (lgVarArrL == null) {
                            strB = "PDU header value not present";
                            break;
                        } else {
                            ArrayList arrayList = new ArrayList();
                            while (i2 < lgVarArrL.length) {
                                lg lgVar = lgVarArrL[i2];
                                if (lgVar != null) {
                                    arrayList.add(lgVar.b());
                                }
                                i2++;
                            }
                            strB = new ejwc(", ").b(arrayList);
                            break;
                        }
                    case 131:
                    case 132:
                    case 138:
                    case 139:
                    case 152:
                    case 158:
                    case 183:
                    case 184:
                    case 185:
                    case 189:
                    case 190:
                        byte[] bArrK = lqVar.k(i);
                        if (bArrK != null) {
                            strB = new String(bArrK);
                            break;
                        }
                        break;
                    case 133:
                        strB = new Date(lqVar.b(133)).toString();
                        break;
                    case 134:
                    case 144:
                    case 145:
                    case 162:
                    case 167:
                    case 169:
                    case 171:
                    case 177:
                    case 187:
                    case 188:
                        strB = lqVar.d(i, lq.c);
                        break;
                    case 135:
                    case 136:
                    case 157:
                        ekgb ekgbVar = lq.d;
                        long jB = lqVar.b(i);
                        if (jB != -1) {
                            int i3 = ((ekoe) ekgbVar).c;
                            while (true) {
                                if (i2 >= i3) {
                                    strB = lq.e(i, Long.valueOf(jB));
                                    break;
                                } else {
                                    lp lpVar = (lp) ekgbVar.get(i2);
                                    i2++;
                                    if (jB == lpVar.a()) {
                                        strB = lpVar.b();
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 137:
                    case 147:
                    case 150:
                    case 154:
                    case 160:
                    case 164:
                    case 166:
                    case 181:
                    case 182:
                        lg lgVarC = lqVar.c(i);
                        if (lgVarC != null) {
                            strB = lgVarC.b();
                            break;
                        }
                        break;
                    case 140:
                        strB = lqVar.d(140, lq.b);
                        break;
                    case 141:
                        strB = lqVar.d(141, lq.e);
                        break;
                    case 142:
                    case 159:
                    case 161:
                    case 173:
                    case 175:
                    case 179:
                        long jB2 = lqVar.b(i);
                        if (jB2 != -1) {
                            strB = String.valueOf(jB2);
                            break;
                        }
                        break;
                    case 143:
                        strB = lqVar.d(143, lq.g);
                        break;
                    case 146:
                        strB = lqVar.d(146, lq.h);
                        break;
                    case 148:
                        strB = lqVar.d(148, lq.j);
                        break;
                    case 149:
                        strB = lqVar.d(149, lq.f);
                        break;
                    case 153:
                        strB = lqVar.d(153, lq.i);
                        break;
                    case 155:
                        strB = lqVar.d(155, lq.k);
                        break;
                    case 156:
                        strB = lqVar.d(156, lq.m);
                        break;
                    case 163:
                        strB = lqVar.d(163, lq.n);
                        break;
                    case 165:
                        strB = lqVar.d(165, lq.p);
                        break;
                    case 168:
                    case 170:
                    case 172:
                    case 174:
                    case 176:
                    case 178:
                    case 180:
                    default:
                        ekrw ekrwVarI = lq.a.i();
                        ekrwVarI.X(eksq.a, "PduParser");
                        ((ekrd) ((ekrd) ekrwVarI).h("android/support/v7/mms/pdu/PduHeaders", "getFieldDisplayValue", 1160, "PduHeaders.java")).u("PduHeaders: Unknown field: %d (%02x)", i, i);
                        strB = "PDU header value not present";
                        break;
                    case 186:
                        strB = lqVar.d(186, lq.o);
                        break;
                    case 191:
                        strB = lqVar.d(191, lq.l);
                        break;
                }
                if (!strB.equals("PDU header value not present")) {
                    sb.append(lq.q[i - 129]);
                    sb.append(": ");
                    sb.append(strB);
                    sb.append("\n");
                }
            }
            b(strConcat, ekgb.s(a.a(sb.toString(), "Pdu Headers: \n", "\nRaw pdu bytes:\n").getBytes(), bArr));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e(int i, int i2) throws Resources.NotFoundException {
        Resources resources = this.a.getResources();
        return this.e.q(resources.getString(i), resources.getBoolean(i2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean f() {
        if (this.c.q()) {
            return e(R.string.dump_mms_pref_key, R.bool.dump_mms_pref_default);
        }
        return false;
    }
}
