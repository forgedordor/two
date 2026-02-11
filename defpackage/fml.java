package defpackage;

import android.content.ClipData;
import android.os.Parcel;
import android.text.Annotation;
import android.text.Spanned;
import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class fml extends fcyz implements fdat {
    int a;
    final /* synthetic */ fmx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fml(fmx fmxVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = fmxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fml) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02a6, code lost:
    
        if (r2 == r1) goto L143;
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012c  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objA;
        Object juoVar;
        CharSequence text;
        CharSequence charSequence;
        byte b;
        byte b2;
        byte b3;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        byte b4 = 1;
        fctl.b(obj);
        if (i == 0) {
            jgu jguVar = this.b.s;
            if (jguVar != null) {
                this.a = 1;
                objA = jguVar.a();
                if (objA != fcylVar) {
                }
                return fcylVar;
            }
            return fctx.a;
        }
        if (i != 1) {
            juoVar = obj;
            juo juoVar2 = (juo) juoVar;
            if (juoVar2 != null) {
                fmx fmxVar = this.b;
                juo juoVarC = kex.c(fmxVar.f(), fmxVar.f().a().length()).c(juoVar2).c(kex.b(fmxVar.f(), fmxVar.f().a().length()));
                int iD = jyo.d(fmxVar.f().c) + juoVar2.a();
                fmxVar.c.invoke(new kew(juoVarC, jyp.a(iD, iD)));
                fmxVar.q(ezm.a);
                fdy fdyVar = fmxVar.a;
                if (fdyVar != null) {
                    fdyVar.a();
                }
            }
            return fctx.a;
        }
        objA = obj;
        jlf jlfVar = (jlf) objA;
        if (jlfVar != null) {
            byte b5 = 2;
            this.a = 2;
            byte b6 = 0;
            ClipData.Item itemAt = jlfVar.a.getItemAt(0);
            if (itemAt == null || (text = itemAt.getText()) == null) {
                juoVar = null;
            } else if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, spanned.length(), Annotation.class);
                ArrayList arrayList = new ArrayList();
                int iC = fcur.C(annotationArr);
                if (iC >= 0) {
                    int i2 = 0;
                    while (true) {
                        Annotation annotation = annotationArr[i2];
                        if (fdbq.f(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                            int spanStart = spanned.getSpanStart(annotation);
                            int spanEnd = spanned.getSpanEnd(annotation);
                            String value = annotation.getValue();
                            Parcel parcelObtain = Parcel.obtain();
                            byte[] bArrDecode = Base64.decode(value, b6);
                            parcelObtain.unmarshall(bArrDecode, b6, bArrDecode.length);
                            parcelObtain.setDataPosition(b6);
                            long j = ije.h;
                            long j2 = j;
                            long jA = kjl.a;
                            long jA2 = jA;
                            kcc kccVar = null;
                            kbw kbwVar = null;
                            kbx kbxVar = null;
                            String string = null;
                            kgw kgwVar = null;
                            kht khtVar = null;
                            khl khlVar = null;
                            iko ikoVar = null;
                            while (parcelObtain.dataAvail() > b4) {
                                byte b7 = parcelObtain.readByte();
                                if (b7 != b4) {
                                    b3 = b6;
                                    if (b7 == b5) {
                                        if (parcelObtain.dataAvail() < 5) {
                                            charSequence = text;
                                            b = b4;
                                            b2 = b5;
                                            break;
                                        }
                                        jA = ebq.a(parcelObtain);
                                        b6 = b3;
                                    } else if (b7 == 3) {
                                        if (parcelObtain.dataAvail() < 4) {
                                            charSequence = text;
                                            b = b4;
                                            b2 = b5;
                                            break;
                                        }
                                        kccVar = new kcc(parcelObtain.readInt());
                                        b6 = b3;
                                    } else if (b7 == 4) {
                                        if (parcelObtain.dataAvail() <= 0) {
                                            charSequence = text;
                                            b = b4;
                                            b2 = 2;
                                            break;
                                        }
                                        byte b8 = parcelObtain.readByte();
                                        kbwVar = new kbw((b8 != 0 && b8 == b4) ? b4 : b3);
                                        b6 = b3;
                                        b5 = 2;
                                    } else if (b7 != 5) {
                                        if (b7 == 6) {
                                            string = parcelObtain.readString();
                                        } else if (b7 == 7) {
                                            if (parcelObtain.dataAvail() < 5) {
                                                charSequence = text;
                                                b = b4;
                                                b2 = 2;
                                                break;
                                            }
                                            jA2 = ebq.a(parcelObtain);
                                        } else if (b7 == 8) {
                                            if (parcelObtain.dataAvail() < 4) {
                                                charSequence = text;
                                                b = b4;
                                                b2 = 2;
                                                break;
                                            }
                                            kgwVar = new kgw(parcelObtain.readFloat());
                                        } else if (b7 == 9) {
                                            if (parcelObtain.dataAvail() < 8) {
                                                charSequence = text;
                                                b = b4;
                                                b2 = 2;
                                                break;
                                            }
                                            khtVar = new kht(parcelObtain.readFloat(), parcelObtain.readFloat());
                                        } else if (b7 == 10) {
                                            if (parcelObtain.dataAvail() < 8) {
                                                charSequence = text;
                                                b = b4;
                                                b2 = 2;
                                                break;
                                            }
                                            j2 = parcelObtain.readLong();
                                        } else if (b7 != 11) {
                                            b = b4;
                                            b2 = 2;
                                            if (b7 != 12) {
                                                b6 = b3;
                                                b4 = b;
                                                b5 = 2;
                                            } else {
                                                if (parcelObtain.dataAvail() < 20) {
                                                    break;
                                                }
                                                text = text;
                                                b6 = b3;
                                                b4 = b;
                                                b5 = 2;
                                                ikoVar = new iko(parcelObtain.readLong(), (Float.floatToRawIntBits(parcelObtain.readFloat()) << 32) | (Float.floatToRawIntBits(parcelObtain.readFloat()) & 4294967295L), parcelObtain.readFloat());
                                            }
                                        } else {
                                            if (parcelObtain.dataAvail() < 4) {
                                                b = b4;
                                                charSequence = text;
                                                b2 = 2;
                                                break;
                                            }
                                            int i3 = parcelObtain.readInt();
                                            khl khlVar2 = khl.c;
                                            int i4 = khlVar2.d & i3;
                                            khl khlVar3 = khl.b;
                                            byte b9 = b4;
                                            int i5 = khlVar3.d & i3;
                                            byte b10 = i4 != 0 ? b9 : b3;
                                            byte b11 = i5 != 0 ? b9 : b3;
                                            if (b10 == 0 || b11 == 0) {
                                                khlVar = b10 != 0 ? khlVar2 : b11 != 0 ? khlVar3 : khl.a;
                                            } else {
                                                khl[] khlVarArr = new khl[2];
                                                khlVarArr[b3] = khlVar2;
                                                khlVarArr[b9] = khlVar3;
                                                List listG = fcva.g(khlVarArr);
                                                Integer numValueOf = Integer.valueOf(b3);
                                                int size = listG.size();
                                                for (int i6 = b3; i6 < size; i6++) {
                                                    numValueOf = Integer.valueOf(numValueOf.intValue() | ((khl) listG.get(i6)).d);
                                                }
                                                khlVar = new khl(numValueOf.intValue());
                                            }
                                            b6 = b3;
                                            b4 = b9;
                                            b5 = 2;
                                        }
                                        b6 = b3;
                                        b5 = 2;
                                    } else {
                                        if (parcelObtain.dataAvail() <= 0) {
                                            charSequence = text;
                                            b = b4;
                                            b2 = 2;
                                            break;
                                        }
                                        byte b12 = parcelObtain.readByte();
                                        if (b12 != 0) {
                                            byte b13 = b12 == b4 ? (byte) 65535 : b12 == 3 ? (byte) 2 : b12 == 2 ? b4 : b3;
                                            kbxVar = new kbx(b13);
                                            b6 = b3;
                                            b5 = 2;
                                        }
                                    }
                                } else {
                                    if (parcelObtain.dataAvail() < 8) {
                                        break;
                                    }
                                    j = parcelObtain.readLong();
                                }
                            }
                            b = b4;
                            b2 = b5;
                            b3 = b6;
                            charSequence = text;
                            arrayList.add(new jum(new jxx(j, jA, kccVar, kbwVar, kbxVar, null, string, jA2, kgwVar, khtVar, null, j2, khlVar, ikoVar, 49152), spanStart, spanEnd));
                        } else {
                            b = b4;
                            b2 = b5;
                            b3 = b6;
                            charSequence = text;
                        }
                        if (i2 == iC) {
                            break;
                        }
                        i2++;
                        text = charSequence;
                        b6 = b3;
                        b4 = b;
                        b5 = b2;
                    }
                } else {
                    charSequence = text;
                }
                juoVar = new juo(charSequence.toString(), arrayList, 4);
            } else {
                juoVar = new juo(text.toString());
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new fml(this.b, fcxyVar);
    }
}
