package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class esxg implements evsv {
    public static final evsv a = new esxg();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private esxg() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evsv
    public final boolean a(int i) {
        if (i != 0 && i != 1 && i != 2 && i != 3 && i != 4 && i != 5 && i != 99) {
            switch (i) {
                default:
                    switch (i) {
                        case 110:
                        case 111:
                        case 112:
                        case 113:
                        case 114:
                        case 115:
                        case 116:
                        case 117:
                        case 118:
                            break;
                        default:
                            return false;
                    }
                case EnergyProfile.EVCONNECTOR_TYPE_OTHER /* 101 */:
                case 102:
                case 103:
                case 104:
                    return true;
            }
        }
        return true;
    }
}
