package defpackage;

import androidx.car.app.model.Alert;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejco {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0153 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List a(List list, fdap fdapVar, int i) {
        Integer num;
        int i2;
        int i3;
        Integer num2;
        int i4;
        int i5;
        int iMin;
        fdap fdapVar2 = fdapVar;
        if (i <= 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Integer numValueOf = Integer.valueOf(i);
        numValueOf.getClass();
        int size = list.size();
        int i6 = 0;
        while (i6 < size) {
            int i7 = i6 + 1;
            if (linkedHashSet.contains(Integer.valueOf(i6))) {
                num = numValueOf;
                i2 = size;
                i3 = i7;
            } else {
                int size2 = list.size();
                int i8 = i7;
                while (i8 < size2) {
                    if (linkedHashSet.contains(Integer.valueOf(i8))) {
                        num2 = numValueOf;
                        i4 = size;
                        i5 = i7;
                    } else {
                        CharSequence charSequence = (CharSequence) fdapVar2.invoke(list.get(i6));
                        CharSequence charSequence2 = (CharSequence) fdapVar2.invoke(list.get(i8));
                        numValueOf.getClass();
                        if (charSequence == null || charSequence2 == null) {
                            throw new IllegalArgumentException("CharSequences must not be null");
                        }
                        int length = charSequence.length();
                        int length2 = charSequence2.length();
                        if (length == 0) {
                            if (length2 <= i) {
                                num2 = numValueOf;
                                i4 = size;
                                i5 = i7;
                                length = length2;
                            } else {
                                num2 = numValueOf;
                                i4 = size;
                                i5 = i7;
                                length = -1;
                            }
                            Integer.valueOf(length).getClass();
                            if (length >= 0 && length <= i) {
                                linkedHashSet.add(Integer.valueOf(i8));
                            }
                        } else if (length2 == 0) {
                            if (length <= i) {
                                num2 = numValueOf;
                                i4 = size;
                                i5 = i7;
                            }
                            Integer.valueOf(length).getClass();
                            if (length >= 0) {
                            }
                        } else {
                            if (length > length2) {
                                length2 = charSequence.length();
                                length = length2;
                            } else {
                                charSequence2 = charSequence;
                                charSequence = charSequence2;
                            }
                            if (length2 - length > i) {
                                num2 = numValueOf;
                                i4 = size;
                                i5 = i7;
                            } else {
                                int i9 = length + 1;
                                int[] iArr = new int[i9];
                                num2 = numValueOf;
                                int[] iArr2 = new int[i9];
                                i4 = size;
                                int i10 = 1;
                                int iMin2 = Math.min(length, i) + 1;
                                i5 = i7;
                                for (int i11 = 0; i11 < iMin2; i11++) {
                                    iArr[i11] = i11;
                                }
                                int i12 = Alert.DURATION_SHOW_INDEFINITELY;
                                Arrays.fill(iArr, iMin2, i9, Alert.DURATION_SHOW_INDEFINITELY);
                                Arrays.fill(iArr2, Alert.DURATION_SHOW_INDEFINITELY);
                                int i13 = 1;
                                while (true) {
                                    if (i13 > length2) {
                                        length = iArr[length];
                                        if (length > i) {
                                            break;
                                        }
                                    } else {
                                        char cCharAt = charSequence.charAt(i13 - 1);
                                        iArr2[0] = i13;
                                        int i14 = i12;
                                        int[] iArr3 = iArr;
                                        int iMax = Math.max(i10, i13 - i);
                                        int iMin3 = i13 > i14 - i ? length : Math.min(length, i13 + i);
                                        int[] iArr4 = iArr2;
                                        if (iMax > 1) {
                                            iArr4[iMax - 1] = i14;
                                        }
                                        int iMin4 = i14;
                                        while (iMax <= iMin3) {
                                            int i15 = iMin3;
                                            int i16 = iMax - 1;
                                            int i17 = i13;
                                            if (charSequence2.charAt(i16) == cCharAt) {
                                                iMin = iArr3[i16];
                                                iArr4[iMax] = iMin;
                                            } else {
                                                iMin = Math.min(Math.min(iArr4[i16], iArr3[iMax]), iArr3[i16]) + 1;
                                                iArr4[iMax] = iMin;
                                            }
                                            iMin4 = Math.min(iMin4, iMin);
                                            iMax++;
                                            iMin3 = i15;
                                            i13 = i17;
                                        }
                                        int i18 = i13;
                                        i10 = 1;
                                        if (iMin4 > i) {
                                            break;
                                        }
                                        i13 = i18 + 1;
                                        i12 = i14;
                                        iArr2 = iArr3;
                                        iArr = iArr4;
                                    }
                                }
                            }
                            length = -1;
                            Integer.valueOf(length).getClass();
                            if (length >= 0) {
                            }
                        }
                    }
                    i8++;
                    fdapVar2 = fdapVar;
                    numValueOf = num2;
                    i7 = i5;
                    size = i4;
                }
                num = numValueOf;
                i2 = size;
                i3 = i7;
                arrayList.add(list.get(i6));
            }
            fdapVar2 = fdapVar;
            numValueOf = num;
            i6 = i3;
            size = i2;
        }
        return arrayList;
    }
}
