package defpackage;

import android.text.TextUtils;
import com.android.vcard.VCardConstants;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nxs implements nvn {
    private final mfr a = new mfr();
    private final nxj b = new nxj();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nvn
    public final /* synthetic */ nva a(byte[] bArr, int i, int i2) {
        return nvj.a(this, bArr, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:237:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:247:0x003b */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:252:0x003b */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x037e, code lost:
    
        r0.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        if (android.text.TextUtils.isEmpty(r3.u()) == false) goto L274;
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ad  */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v40 */
    @Override // defpackage.nvn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(byte[] bArr, int i, int i2, nvm nvmVar, meo meoVar) throws mby {
        nxl nxlVarB;
        String strTrim;
        String string;
        char c;
        int i3;
        nxs nxsVar = this;
        mfr mfrVar = nxsVar.a;
        mfrVar.I(bArr, i + i2);
        mfrVar.K(i);
        ArrayList arrayList = new ArrayList();
        try {
            int i4 = nxt.a;
            int i5 = mfrVar.b;
            String strU = mfrVar.u();
            int i6 = 1;
            if (strU == null || !strU.startsWith("WEBVTT")) {
                mfrVar.K(i5);
                throw new mby("Expected WEBVTT. Got ".concat(String.valueOf(mfrVar.u())), null, true, 1);
            }
            while (!TextUtils.isEmpty(mfrVar.u())) {
                nxsVar = this;
            }
            ArrayList arrayList2 = new ArrayList();
            int i7 = -1;
            int i8 = 0;
            while (true) {
                int i9 = i7;
                int i10 = i8;
                while (true) {
                    if (i9 == i7) {
                        i10 = mfrVar.b;
                        String strU2 = mfrVar.u();
                        i9 = strU2 == null ? i8 : "STYLE".equals(strU2) ? 2 : strU2.startsWith(VCardConstants.PROPERTY_NOTE) ? i6 == true ? 1 : 0 : 3;
                    } else {
                        mfrVar.K(i10);
                        if (i9 == 0) {
                            nux.a(new nxv(arrayList2), nvmVar, meoVar);
                            return;
                        }
                        if (i9 == i6) {
                            break;
                        }
                        if (i9 != 2) {
                            Pattern pattern = nxr.a;
                            String strU3 = mfrVar.u();
                            if (strU3 == null) {
                                nxlVarB = null;
                                if (nxlVarB != null) {
                                    arrayList2.add(nxlVarB);
                                }
                            } else {
                                Pattern pattern2 = nxr.a;
                                Matcher matcher = pattern2.matcher(strU3);
                                if (matcher.matches()) {
                                    nxlVarB = nxr.b(null, matcher, mfrVar, arrayList);
                                } else {
                                    String strU4 = mfrVar.u();
                                    if (strU4 != null) {
                                        Matcher matcher2 = pattern2.matcher(strU4);
                                        if (matcher2.matches()) {
                                            nxlVarB = nxr.b(strU3.trim(), matcher2, mfrVar, arrayList);
                                        }
                                    }
                                }
                                if (nxlVarB != null) {
                                }
                            }
                        } else {
                            if (!arrayList2.isEmpty()) {
                                throw new IllegalArgumentException("A style block was found after the first cue.");
                            }
                            mfrVar.u();
                            nxj nxjVar = nxsVar.b;
                            StringBuilder sb = nxjVar.d;
                            sb.setLength(i8);
                            int i11 = mfrVar.b;
                            while (!TextUtils.isEmpty(mfrVar.u())) {
                                i8 = 0;
                            }
                            mfr mfrVar2 = nxjVar.c;
                            mfrVar2.I(mfrVar.a, mfrVar.b);
                            mfrVar2.K(i11);
                            ArrayList arrayList3 = new ArrayList();
                            ?? r6 = i6;
                            while (true) {
                                nxj.c(mfrVar2);
                                if (mfrVar2.a() >= 5 && "::cue".equals(mfrVar2.y(5))) {
                                    int i12 = mfrVar2.b;
                                    String strB = nxj.b(mfrVar2, sb);
                                    if (strB != null) {
                                        if ("{".equals(strB)) {
                                            mfrVar2.K(i12);
                                            strTrim = "";
                                        } else {
                                            if ("(".equals(strB)) {
                                                int i13 = mfrVar2.b;
                                                int i14 = mfrVar2.c;
                                                int i15 = i8;
                                                while (i13 < i14 && i15 == 0) {
                                                    int i16 = i13 + 1;
                                                    int i17 = ((char) mfrVar2.a[i13]) == ')' ? r6 == true ? 1 : 0 : i8;
                                                    i13 = i16;
                                                    i15 = i17;
                                                }
                                                strTrim = mfrVar2.y((i13 - 1) - mfrVar2.b).trim();
                                            } else {
                                                strTrim = null;
                                            }
                                            if (!")".equals(nxj.b(mfrVar2, sb))) {
                                                strTrim = null;
                                            }
                                        }
                                        if (strTrim == null || !"{".equals(nxj.b(mfrVar2, sb))) {
                                            break;
                                        }
                                        nxk nxkVar = new nxk();
                                        if (!"".equals(strTrim)) {
                                            int iIndexOf = strTrim.indexOf(91);
                                            if (iIndexOf != i7) {
                                                Matcher matcher3 = nxj.a.matcher(strTrim.substring(iIndexOf));
                                                if (matcher3.matches()) {
                                                    String strGroup = matcher3.group(r6 == true ? 1 : 0);
                                                    mee.f(strGroup);
                                                    nxkVar.d = strGroup;
                                                }
                                                strTrim = strTrim.substring(i8, iIndexOf);
                                            }
                                            String[] strArrAh = mgb.ah(strTrim, "\\.");
                                            String str = strArrAh[i8];
                                            int iIndexOf2 = str.indexOf(35);
                                            if (iIndexOf2 != i7) {
                                                nxkVar.b = str.substring(i8, iIndexOf2);
                                                nxkVar.a = str.substring(iIndexOf2 + 1);
                                            } else {
                                                nxkVar.b = str;
                                            }
                                            int length = strArrAh.length;
                                            if (length > r6) {
                                                mee.a(r6);
                                                mee.a(r6);
                                                nxkVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(strArrAh, r6 == true ? 1 : 0, length)));
                                            }
                                        }
                                        int i18 = i8;
                                        String str2 = null;
                                        int i19 = r6;
                                        while (i18 == 0) {
                                            int i20 = mfrVar2.b;
                                            String strB2 = nxj.b(mfrVar2, sb);
                                            int i21 = (strB2 == null || "}".equals(strB2)) ? i19 : i8;
                                            if (i21 == 0) {
                                                mfrVar2.K(i20);
                                                nxj.c(mfrVar2);
                                                String strA = nxj.a(mfrVar2, sb);
                                                if (!"".equals(strA) && ":".equals(nxj.b(mfrVar2, sb))) {
                                                    nxj.c(mfrVar2);
                                                    StringBuilder sb2 = new StringBuilder();
                                                    boolean z = false;
                                                    while (true) {
                                                        if (z) {
                                                            string = sb2.toString();
                                                            break;
                                                        }
                                                        int i22 = mfrVar2.b;
                                                        boolean z2 = z;
                                                        String strB3 = nxj.b(mfrVar2, sb);
                                                        if (strB3 == null) {
                                                            string = null;
                                                            break;
                                                        } else if ("}".equals(strB3) || ";".equals(strB3)) {
                                                            mfrVar2.K(i22);
                                                            z = true;
                                                        } else {
                                                            sb2.append(strB3);
                                                            z = z2;
                                                        }
                                                    }
                                                    if (string != null && !"".equals(string)) {
                                                        int i23 = mfrVar2.b;
                                                        String strB4 = nxj.b(mfrVar2, sb);
                                                        if (";".equals(strB4)) {
                                                            if (!BusinessInfoDatabaseConstants.BusinessInfoTableConstants.Columns.COLOR.equals(strA)) {
                                                            }
                                                        } else if ("}".equals(strB4)) {
                                                            mfrVar2.K(i23);
                                                            if (!BusinessInfoDatabaseConstants.BusinessInfoTableConstants.Columns.COLOR.equals(strA)) {
                                                                nxkVar.f = mel.a(string);
                                                                nxkVar.g = true;
                                                            } else if ("background-color".equals(strA)) {
                                                                nxkVar.h = mel.a(string);
                                                                nxkVar.i = true;
                                                            } else if ("ruby-position".equals(strA)) {
                                                                if ("over".equals(string)) {
                                                                    nxkVar.o = 1;
                                                                } else if ("under".equals(string)) {
                                                                    nxkVar.o = 2;
                                                                }
                                                            } else if ("text-combine-upright".equals(strA)) {
                                                                nxkVar.p = "all".equals(string) || string.startsWith("digits");
                                                            } else if ("text-decoration".equals(strA)) {
                                                                if ("underline".equals(string)) {
                                                                    nxkVar.j = 1;
                                                                }
                                                            } else if ("font-family".equals(strA)) {
                                                                nxkVar.e = ejuf.c(string);
                                                            } else if ("font-weight".equals(strA)) {
                                                                if ("bold".equals(string)) {
                                                                    nxkVar.k = 1;
                                                                }
                                                            } else if ("font-style".equals(strA)) {
                                                                if ("italic".equals(string)) {
                                                                    nxkVar.l = 1;
                                                                }
                                                            } else if ("font-size".equals(strA)) {
                                                                Matcher matcher4 = nxj.b.matcher(ejuf.c(string));
                                                                if (matcher4.matches()) {
                                                                    String strGroup2 = matcher4.group(2);
                                                                    mee.f(strGroup2);
                                                                    int iHashCode = strGroup2.hashCode();
                                                                    if (iHashCode == 37) {
                                                                        if (strGroup2.equals("%")) {
                                                                            c = 2;
                                                                        }
                                                                        if (c != 0) {
                                                                        }
                                                                        String strGroup3 = matcher4.group(i3);
                                                                        mee.f(strGroup3);
                                                                        nxkVar.n = Float.parseFloat(strGroup3);
                                                                    } else if (iHashCode != 3240) {
                                                                        c = (iHashCode == 3592 && strGroup2.equals("px")) ? (char) 0 : (char) 65535;
                                                                        if (c != 0) {
                                                                            i3 = 1;
                                                                            if (c == 1) {
                                                                                nxkVar.m = 2;
                                                                            } else {
                                                                                if (c != 2) {
                                                                                    throw new IllegalStateException();
                                                                                }
                                                                                nxkVar.m = 3;
                                                                            }
                                                                        } else {
                                                                            i3 = 1;
                                                                            nxkVar.m = 1;
                                                                        }
                                                                        String strGroup32 = matcher4.group(i3);
                                                                        mee.f(strGroup32);
                                                                        nxkVar.n = Float.parseFloat(strGroup32);
                                                                    } else {
                                                                        if (strGroup2.equals("em")) {
                                                                            c = 1;
                                                                        }
                                                                        if (c != 0) {
                                                                        }
                                                                        String strGroup322 = matcher4.group(i3);
                                                                        mee.f(strGroup322);
                                                                        nxkVar.n = Float.parseFloat(strGroup322);
                                                                    }
                                                                } else {
                                                                    mff.f("WebvttCssParser", a.a(string, "Invalid font-size: '", "'."));
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            str2 = strB2;
                                            i18 = i21;
                                            i19 = 1;
                                            i8 = 0;
                                        }
                                        if ("}".equals(str2)) {
                                            arrayList3.add(nxkVar);
                                        }
                                        i7 = -1;
                                        r6 = 1;
                                        i8 = 0;
                                    }
                                }
                            }
                        }
                        nxsVar = this;
                        i7 = -1;
                        i6 = 1;
                        i8 = 0;
                        i9 = -1;
                        i10 = 0;
                    }
                }
            }
        } catch (mby e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // defpackage.nvn
    public final /* synthetic */ void c() {
    }
}
