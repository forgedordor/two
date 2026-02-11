package defpackage;

import java.io.IOException;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class etcf extends esyv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    @Override // defpackage.esyv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(etdb etdbVar) throws IOException, NumberFormatException {
        char c;
        if (etdbVar.t() == 9) {
            etdbVar.p();
            return null;
        }
        etdbVar.m();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (etdbVar.t() != 4) {
            String strH = etdbVar.h();
            int iC = etdbVar.c();
            switch (strH.hashCode()) {
                case -1181204563:
                    if (!strH.equals("dayOfMonth")) {
                        c = 65535;
                        break;
                    } else {
                        c = 2;
                        break;
                    }
                case -1074026988:
                    if (strH.equals("minute")) {
                        c = 4;
                        break;
                    }
                    break;
                case -906279820:
                    if (strH.equals("second")) {
                        c = 5;
                        break;
                    }
                    break;
                case 3704893:
                    if (strH.equals("year")) {
                        c = 0;
                        break;
                    }
                    break;
                case 104080000:
                    if (strH.equals("month")) {
                        c = 1;
                        break;
                    }
                    break;
                case 985252545:
                    if (strH.equals("hourOfDay")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                i = iC;
            } else if (c == 1) {
                i2 = iC;
            } else if (c == 2) {
                i3 = iC;
            } else if (c == 3) {
                i4 = iC;
            } else if (c == 4) {
                i5 = iC;
            } else if (c == 5) {
                i6 = iC;
            }
        }
        etdbVar.o();
        return new GregorianCalendar(i, i2, i3, i4, i5, i6);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.esyv
    public final /* bridge */ /* synthetic */ void b(etdd etddVar, Object obj) throws IOException {
        if (((Calendar) obj) == null) {
            etddVar.j();
            return;
        }
        etddVar.f();
        etddVar.i("year");
        etddVar.k(r4.get(1));
        etddVar.i("month");
        etddVar.k(r4.get(2));
        etddVar.i("dayOfMonth");
        etddVar.k(r4.get(5));
        etddVar.i("hourOfDay");
        etddVar.k(r4.get(11));
        etddVar.i("minute");
        etddVar.k(r4.get(12));
        etddVar.i("second");
        etddVar.k(r4.get(13));
        etddVar.h();
    }
}
