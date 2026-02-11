package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fffm {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void b(long j, ffez ffezVar, int i, List list, int i2, int i3, List list2) {
        int i4;
        long j2;
        List list3;
        int i5;
        int i6 = i;
        int i7 = i2;
        List list4 = list2;
        if (i7 >= i3) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        for (int i8 = i7; i8 < i3; i8++) {
            if (((fffd) list.get(i8)).b() < i6) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }
        fffd fffdVar = (fffd) list.get(i2);
        fffd fffdVar2 = (fffd) list.get(i3 - 1);
        if (i6 == fffdVar.b()) {
            int iIntValue = ((Number) list4.get(i7)).intValue();
            i7++;
            i4 = iIntValue;
            fffdVar = (fffd) list.get(i7);
        } else {
            i4 = -1;
        }
        int i9 = i7 + 1;
        long j3 = 2;
        if (fffdVar.a(i6) == fffdVar2.a(i6)) {
            int iMin = Math.min(fffdVar.b(), fffdVar2.b());
            int i10 = 0;
            int i11 = i6;
            while (true) {
                if (i11 >= iMin) {
                    j2 = j3;
                    break;
                }
                j2 = j3;
                if (fffdVar.a(i11) != fffdVar2.a(i11)) {
                    break;
                }
                i10++;
                i11++;
                j3 = j2;
            }
            long jC = j + c(ffezVar) + j2;
            long j4 = i10;
            ffezVar.R(-i10);
            ffezVar.R(i4);
            int i12 = i6 + i10;
            while (i6 < i12) {
                ffezVar.R(fffdVar.a(i6) & 255);
                i6++;
            }
            if (i9 == i3) {
                if (i12 != ((fffd) list.get(i7)).b()) {
                    throw new IllegalStateException("Check failed.");
                }
                ffezVar.R(((Number) list4.get(i7)).intValue());
                return;
            } else {
                long j5 = jC + j4 + 1;
                ffez ffezVar2 = new ffez();
                ffezVar.R(-((int) (c(ffezVar2) + j5)));
                b(j5, ffezVar2, i12, list, i7, i3, list4);
                ffezVar.O(ffezVar2);
                return;
            }
        }
        int i13 = 1;
        while (i9 < i3) {
            if (((fffd) list.get(i9 - 1)).a(i6) != ((fffd) list.get(i9)).a(i6)) {
                i13++;
            }
            i9++;
        }
        long jC2 = j + c(ffezVar) + 2;
        int i14 = i13 + i13;
        ffezVar.R(i13);
        ffezVar.R(i4);
        for (int i15 = i7; i15 < i3; i15++) {
            byte bA = ((fffd) list.get(i15)).a(i6);
            if (i15 == i7 || bA != ((fffd) list.get(i15 - 1)).a(i6)) {
                ffezVar.R(bA & 255);
            }
        }
        ffez ffezVar3 = new ffez();
        int i16 = i7;
        while (i16 < i3) {
            int i17 = i6 + 1;
            byte bA2 = ((fffd) list.get(i16)).a(i6);
            int i18 = i16 + 1;
            int i19 = i18;
            while (true) {
                if (i19 >= i3) {
                    i19 = i3;
                    break;
                } else if (bA2 != ((fffd) list.get(i19)).a(i6)) {
                    break;
                } else {
                    i19++;
                }
            }
            if (i18 == i19 && i17 == ((fffd) list.get(i16)).b()) {
                ffezVar.R(((Number) list4.get(i16)).intValue());
                list3 = list4;
                i5 = i19;
            } else {
                long j6 = i14 + jC2;
                ffezVar.R(-((int) (j6 + c(ffezVar3))));
                list3 = list4;
                i5 = i19;
                b(j6, ffezVar3, i17, list, i16, i5, list3);
            }
            i16 = i5;
            list4 = list3;
        }
        ffezVar.O(ffezVar3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final long c(ffez ffezVar) {
        return ffezVar.b / 4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a8, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fffn a(fffd... fffdVarArr) {
        List listN = fcur.N(fffdVarArr);
        fcva.r(listN);
        int size = listN.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(-1);
        }
        int length = fffdVarArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            arrayList.set(fcva.o(listN, fffdVarArr[i2]), Integer.valueOf(i3));
            i2++;
            i3++;
        }
        if (((fffd) listN.get(0)).b() <= 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }
        int i4 = 0;
        while (i4 < listN.size()) {
            fffd fffdVar = (fffd) listN.get(i4);
            int i5 = i4 + 1;
            int i6 = i5;
            while (i6 < listN.size()) {
                fffd fffdVar2 = (fffd) listN.get(i6);
                if (fffdVar2.i(fffdVar)) {
                    if (fffdVar2.b() == fffdVar.b()) {
                        Objects.toString(fffdVar2);
                        throw new IllegalArgumentException("duplicate option: ".concat(String.valueOf(fffdVar2)));
                    }
                    if (((Number) arrayList.get(i6)).intValue() > ((Number) arrayList.get(i4)).intValue()) {
                        listN.remove(i6);
                        ((Number) arrayList.remove(i6)).intValue();
                    } else {
                        i6++;
                    }
                }
            }
            i4 = i5;
        }
        ffez ffezVar = new ffez();
        b(0L, ffezVar, 0, listN, 0, listN.size(), arrayList);
        int iC = (int) c(ffezVar);
        int[] iArr = new int[iC];
        for (int i7 = 0; i7 < iC; i7++) {
            iArr[i7] = ffezVar.f();
        }
        Object[] objArrCopyOf = Arrays.copyOf(fffdVarArr, fffdVarArr.length);
        objArrCopyOf.getClass();
        return new fffn((fffd[]) objArrCopyOf, iArr);
    }
}
