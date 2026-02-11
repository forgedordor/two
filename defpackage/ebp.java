package defpackage;

import android.content.ClipData;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.util.Base64;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ebp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final jlf a(juo juoVar) {
        CharSequence charSequence;
        if (juoVar == null) {
            return null;
        }
        if (juoVar.e().isEmpty()) {
            charSequence = juoVar.b;
        } else {
            SpannableString spannableString = new SpannableString(juoVar.b);
            Parcel parcelObtain = Parcel.obtain();
            List listE = juoVar.e();
            int size = listE.size();
            for (int i = 0; i < size; i++) {
                jum jumVar = (jum) listE.get(i);
                jxx jxxVar = (jxx) jumVar.a;
                int i2 = jumVar.b;
                int i3 = jumVar.c;
                parcelObtain.recycle();
                parcelObtain = Parcel.obtain();
                long jB = jxxVar.b();
                long j = ije.h;
                if (!fcts.a(jB, j)) {
                    parcelObtain.writeByte((byte) 1);
                    parcelObtain.writeLong(jxxVar.b());
                }
                long j2 = jxxVar.b;
                long j3 = kjl.a;
                byte b = 2;
                if (!kjl.e(j2, j3)) {
                    parcelObtain.writeByte((byte) 2);
                    ebr.a(j2, parcelObtain);
                }
                kcc kccVar = jxxVar.c;
                if (kccVar != null) {
                    parcelObtain.writeByte((byte) 3);
                    parcelObtain.writeInt(kccVar.i);
                }
                kbw kbwVar = jxxVar.d;
                if (kbwVar != null) {
                    parcelObtain.writeByte((byte) 4);
                    int i4 = kbwVar.a;
                    parcelObtain.writeByte((!kbw.b(i4, 0) && kbw.b(i4, 1)) ? (byte) 1 : (byte) 0);
                }
                kbx kbxVar = jxxVar.e;
                if (kbxVar != null) {
                    parcelObtain.writeByte((byte) 5);
                    int i5 = kbxVar.a;
                    if (!kbx.b(i5, 0)) {
                        if (kbx.b(i5, 65535)) {
                            b = 1;
                        } else if (!kbx.b(i5, 1)) {
                            b = kbx.b(i5, 2) ? (byte) 3 : (byte) 0;
                        }
                        parcelObtain.writeByte(b);
                    }
                }
                String str = jxxVar.g;
                if (str != null) {
                    parcelObtain.writeByte((byte) 6);
                    parcelObtain.writeString(str);
                }
                long j4 = jxxVar.h;
                if (!kjl.e(j4, j3)) {
                    parcelObtain.writeByte((byte) 7);
                    ebr.a(j4, parcelObtain);
                }
                kgw kgwVar = jxxVar.i;
                if (kgwVar != null) {
                    parcelObtain.writeByte((byte) 8);
                    parcelObtain.writeFloat(kgwVar.a);
                }
                kht khtVar = jxxVar.j;
                if (khtVar != null) {
                    parcelObtain.writeByte((byte) 9);
                    parcelObtain.writeFloat(khtVar.b);
                    parcelObtain.writeFloat(khtVar.c);
                }
                long j5 = jxxVar.l;
                if (!fcts.a(j5, j)) {
                    parcelObtain.writeByte((byte) 10);
                    parcelObtain.writeLong(j5);
                }
                khl khlVar = jxxVar.m;
                if (khlVar != null) {
                    parcelObtain.writeByte((byte) 11);
                    parcelObtain.writeInt(khlVar.d);
                }
                iko ikoVar = jxxVar.n;
                if (ikoVar != null) {
                    parcelObtain.writeByte((byte) 12);
                    parcelObtain.writeLong(ikoVar.b);
                    long j6 = ikoVar.c;
                    parcelObtain.writeFloat(Float.intBitsToFloat((int) (j6 >> 32)));
                    parcelObtain.writeFloat(Float.intBitsToFloat((int) (j6 & 4294967295L)));
                    parcelObtain.writeFloat(ikoVar.d);
                }
                spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(parcelObtain.marshall(), 0)), i2, i3, 33);
            }
            charSequence = spannableString;
        }
        return new jlf(ClipData.newPlainText("plain text", charSequence));
    }
}
