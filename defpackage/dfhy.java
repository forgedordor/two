package defpackage;

import j$.util.Objects;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfhy implements dfia {
    private final dhik a = new dhik();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:79:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(dgyx dgyxVar, long j, String str) throws NumberFormatException, IOException {
        int i;
        int i2;
        int i3;
        List list;
        String str2;
        ArrayList arrayList;
        byte[] bArr;
        ejwi ejwiVarJ;
        int i4;
        int i5 = 0;
        if (dgyxVar == null) {
            dhja.q("Ignoring notify filters call with null message.", new Object[0]);
            return;
        }
        int i6 = 1;
        ArrayList arrayList2 = new ArrayList(1);
        if (dgzq.b(dgyxVar)) {
            byte[] bArr2 = dgyxVar.f;
            String str3 = "Message-ID";
            if (bArr2 == null) {
                arrayList = new ArrayList();
            } else {
                ebcp ebcpVarB = ebcp.b(bArr2);
                if (ebcpVarB.r()) {
                    boolean z = dgyxVar.q;
                    String strH = ebcpVarB.h();
                    if (strH == null) {
                        arrayList = new ArrayList();
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        dgzp dgzpVar = new dgzp(arrayList3);
                        try {
                            try {
                                bArr = ebcpVarB.c;
                                try {
                                } catch (dfpz e) {
                                    e = e;
                                } catch (IOException e2) {
                                    e = e2;
                                }
                            } catch (IOException e3) {
                                e = e3;
                            }
                        } catch (dfpz e4) {
                            e = e4;
                        }
                        if (bArr != null) {
                            try {
                            } catch (dfpz e5) {
                                e = e5;
                                i = i6;
                                str2 = str3;
                                dhja.i(e, "MimeParser is unable to parse multipart CPIM messages, returning empty result.", new Object[i5]);
                                arrayList = new ArrayList();
                                if (dhic.a(arrayList)) {
                                }
                                if (dhic.a(arrayList2)) {
                                }
                            }
                            if (bArr.length == 0) {
                                i = 1;
                                str2 = "Message-ID";
                                arrayList = new ArrayList();
                                if (dhic.a(arrayList)) {
                                    arrayList2.addAll(arrayList);
                                } else {
                                    ebcp ebcpVarB2 = ebcp.b(dgyxVar.f);
                                    dgyxVar.d(ebcpVarB2.e(), ebcpVarB2.c);
                                    String strG = ebcpVarB2.g("urn:ietf:params:imdn", str2);
                                    if (strG != null) {
                                        dgyxVar.k = strG;
                                    }
                                    arrayList2.add(dgyxVar);
                                }
                            } else {
                                dfpy.b(new ByteArrayInputStream(bArr), strH, dgzpVar);
                                String strG2 = ebcpVarB.g("urn:ietf:params:imdn", "Message-ID");
                                int size = arrayList3.size();
                                char c = 2;
                                try {
                                    dhja.c("Extracted total of %d message(s) from multipart CPIM container message '%s'.", Integer.valueOf(size), strG2);
                                    if (ebcpVarB.t() == null) {
                                        try {
                                            ejwiVarJ = ejud.a;
                                        } catch (IOException e6) {
                                            e = e6;
                                            i = i6;
                                            str2 = str3;
                                            dhja.i(e, "MimeParser encountered an IO exception, returning empty result.", new Object[i5]);
                                            arrayList = new ArrayList();
                                            if (dhic.a(arrayList)) {
                                            }
                                            if (dhic.a(arrayList2)) {
                                            }
                                        }
                                    } else {
                                        ejwiVarJ = ejwi.j(Long.valueOf(ebcpVarB.a()));
                                    }
                                    int i7 = 0;
                                    while (i7 < size) {
                                        dgyx dgyxVar2 = (dgyx) arrayList3.get(i7);
                                        if (i7 == 0) {
                                            dgyxVar2.k = strG2;
                                        } else {
                                            dgyxVar2.k = ebmh.b();
                                        }
                                        dgyxVar2.m = strG2;
                                        dgyxVar2.b = ebcpVarB.i();
                                        dgyxVar2.c = ebcpVarB.f();
                                        if (((Boolean) dgzq.a.a()).booleanValue()) {
                                            dgyxVar2.q = z;
                                        }
                                        char c2 = c;
                                        if (ejwiVarJ.g()) {
                                            i = i6;
                                            str2 = str3;
                                            try {
                                                dgyxVar2.j = ((Long) ejwiVarJ.c()).longValue();
                                                Object objC = ejwiVarJ.c();
                                                String str4 = dgyxVar2.k;
                                                i4 = i5;
                                                Object[] objArr = new Object[3];
                                                objArr[i4] = objC;
                                                objArr[i] = str4;
                                                objArr[c2] = strG2;
                                                dhja.o("Inheriting timestamp '%d' for message '%s' from container message '%s'.", objArr);
                                            } catch (dfpz e7) {
                                                e = e7;
                                                dhja.i(e, "MimeParser is unable to parse multipart CPIM messages, returning empty result.", new Object[i5]);
                                                arrayList = new ArrayList();
                                                if (dhic.a(arrayList)) {
                                                }
                                                if (dhic.a(arrayList2)) {
                                                }
                                            } catch (IOException e8) {
                                                e = e8;
                                                dhja.i(e, "MimeParser encountered an IO exception, returning empty result.", new Object[i5]);
                                                arrayList = new ArrayList();
                                                if (dhic.a(arrayList)) {
                                                }
                                                if (dhic.a(arrayList2)) {
                                                }
                                            }
                                        } else {
                                            i4 = i5;
                                            i = i6;
                                            str2 = str3;
                                        }
                                        String str5 = dgyxVar2.k;
                                        String str6 = dgyxVar2.h;
                                        Object[] objArr2 = new Object[3];
                                        objArr2[i4] = str5;
                                        objArr2[i] = str6;
                                        objArr2[c2] = strG2;
                                        dhja.c("Extracted message '%s' with content type '%s' from container message '%s'.", objArr2);
                                        i7++;
                                        c = c2;
                                        i6 = i;
                                        str3 = str2;
                                        i5 = i4;
                                    }
                                    i = i6;
                                    str2 = str3;
                                    arrayList = arrayList3;
                                } catch (dfpz e9) {
                                    e = e9;
                                    i = 1;
                                    str2 = "Message-ID";
                                    i5 = 0;
                                    dhja.i(e, "MimeParser is unable to parse multipart CPIM messages, returning empty result.", new Object[i5]);
                                    arrayList = new ArrayList();
                                    if (dhic.a(arrayList)) {
                                    }
                                    if (dhic.a(arrayList2)) {
                                    }
                                } catch (IOException e10) {
                                    e = e10;
                                    i = 1;
                                    str2 = "Message-ID";
                                    i5 = 0;
                                    dhja.i(e, "MimeParser encountered an IO exception, returning empty result.", new Object[i5]);
                                    arrayList = new ArrayList();
                                    if (dhic.a(arrayList)) {
                                    }
                                    if (dhic.a(arrayList2)) {
                                    }
                                }
                                if (dhic.a(arrayList)) {
                                }
                            }
                        } else {
                            i = 1;
                            str2 = "Message-ID";
                            arrayList = new ArrayList();
                            if (dhic.a(arrayList)) {
                            }
                        }
                    }
                } else {
                    arrayList = new ArrayList();
                }
            }
            i = 1;
            str2 = "Message-ID";
            if (dhic.a(arrayList)) {
            }
        } else {
            i = 1;
            arrayList2.add(dgyxVar);
        }
        if (dhic.a(arrayList2)) {
            dhja.g("Unable to notify message filters, couldn't extract any messages.", new Object[0]);
            return;
        }
        int i8 = 0;
        int size2 = arrayList2.size();
        int i9 = 0;
        while (i9 < size2) {
            dgyx dgyxVar3 = (dgyx) arrayList2.get(i9);
            String str7 = dgyxVar3.h;
            if (str7 == null) {
                dhja.g("Ignoring message with null content type.", new Object[i8]);
            } else {
                ebpo ebpoVar = new ebpo();
                try {
                    ebpoVar.e(a.a(str7, "Content-Type: ", "\n"));
                    ebnv ebnvVar = (ebnv) ebpoVar.b();
                    list = (List) this.a.get((ebnvVar.e() + "/" + ebnvVar.b()).toLowerCase(Locale.US));
                } catch (ebml e11) {
                    i2 = 1;
                    i3 = 0;
                    dhja.e(e11, "Invalid mime type %s", str7);
                }
                if (Objects.isNull(list) || dhic.a(list)) {
                    Object[] objArr3 = new Object[i];
                    objArr3[0] = str7;
                    dhja.c("No filters registered for messages with content type %s", objArr3);
                    i2 = 1;
                    i3 = 0;
                    i9++;
                    i = i2;
                    i8 = i3;
                } else {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((dfhz) it.next()).a(dgyxVar3, j, str);
                    }
                }
            }
            i2 = i;
            i3 = 0;
            i9++;
            i = i2;
            i8 = i3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfia
    public final void w(String str, dfhz dfhzVar) {
        this.a.a(str.toLowerCase(Locale.US), dfhzVar);
    }
}
