package defpackage;

import android.graphics.Bitmap;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bxeq {
    public final LatLng a;
    public final eatj b;
    public Bitmap c;
    public boolean d;
    public final int e;
    public final int f = 1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bxeq(eatj eatjVar, LatLng latLng) {
        int i = 1;
        this.b = eatjVar;
        this.a = latLng;
        if (eatjVar != null) {
            if (eatjVar.as() == null) {
                i = 3;
            } else {
                List listAs = eatjVar.as();
                listAs.getClass();
                HashSet hashSet = new HashSet(listAs);
                if (!hashSet.contains("postal_code") && !hashSet.contains("postal_code_prefix") && !hashSet.contains("postal_town") && !hashSet.contains("political") && !hashSet.contains("colloquial_area") && !hashSet.contains("administrative_area_level_1") && !hashSet.contains("administrative_area_level_2") && !hashSet.contains("administrative_area_level_3")) {
                    i = 2;
                    if (!hashSet.contains("street_address") && !hashSet.contains("premise")) {
                    }
                }
            }
        }
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final CharSequence a() {
        return this.b.ab();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final CharSequence b() {
        return ejwk.b(this.b.X());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final CharSequence c() {
        int i = this.e - 1;
        if (i == 1 || i == 2) {
            return this.b.ab();
        }
        LatLng latLng = this.a;
        return String.format(Locale.US, "(%1$.5f, %2$.5f)", Double.valueOf(latLng.a), Double.valueOf(latLng.b));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final CharSequence d() {
        if (this.e - 1 != 2) {
            return null;
        }
        return this.b.X();
    }
}
