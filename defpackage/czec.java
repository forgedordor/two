package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.location.Location;
import android.location.LocationManager;
import android.os.Looper;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class czec implements ddnu, afho {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/ui/mediapicker/c2o/location/picker/LocationAttachmentPickerPresenter");
    public ddnn b;
    public afhs c;
    public WeakReference d;
    public Location e;
    public bxeq f;
    public final ains g;
    private LatLng h;
    private final Context i;
    private final LocationManager j;
    private final crma k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public czec(Context context, LocationManager locationManager, crma crmaVar, ains ainsVar, afhs afhsVar) {
        this.i = context;
        this.j = locationManager;
        this.k = crmaVar;
        this.g = ainsVar;
        int i = ddny.a;
        this.b = new ddos(context);
        this.c = afhsVar;
        synchronized (afhs.b) {
            afhsVar.c = new WeakReference(this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afho
    public final void a(final String str, final Bitmap bitmap, final int i) {
        cqdq.a.post(new Runnable() { // from class: czdy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                czeb czebVar = (czeb) this.a.d.get();
                if (czebVar != null) {
                    int i2 = i;
                    czebVar.ap(str, bitmap, i2);
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afho
    public final void b(eatj eatjVar) {
        this.f = new bxeq(eatjVar, this.h);
        cqdq.a.post(new Runnable() { // from class: czea
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                czec czecVar = this.a;
                Location location = czecVar.e;
                if (location != null) {
                    new LatLng(location.getLatitude(), czecVar.e.getLongitude()).equals(czecVar.f.a);
                }
                czeb czebVar = (czeb) czecVar.d.get();
                if (czebVar != null) {
                    czebVar.aq(czecVar.f, false);
                }
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        czeb czebVar = (czeb) this.d.get();
        if (czebVar != null) {
            czebVar.ai();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(bxeq bxeqVar) {
        this.f = bxeqVar;
        this.h = bxeqVar.a;
        czeb czebVar = (czeb) this.d.get();
        if (czebVar != null) {
            czebVar.al();
            czebVar.aq(bxeqVar, true);
            czebVar.ao(this.h);
            czebVar.an(this.h);
        }
        this.c.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void e() {
        Location location = this.e;
        if (location != null) {
            f(new LatLng(location.getLatitude(), location.getLongitude()));
            czeb czebVar = (czeb) this.d.get();
            if (czebVar != null) {
                czebVar.an(this.h);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(LatLng latLng) {
        this.h = latLng;
        czeb czebVar = (czeb) this.d.get();
        LatLng latLng2 = this.h;
        LatLngBounds latLngBounds = latLng2 == null ? null : new LatLngBounds(latLng2, latLng2);
        if (czebVar != null) {
            czebVar.ao(this.h);
            czebVar.al();
        }
        this.c.a();
        if (latLngBounds == null) {
            cqdq.a.post(new Runnable() { // from class: czdz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    czeb czebVar2 = (czeb) this.a.d.get();
                    if (czebVar2 != null) {
                        czebVar2.aj();
                    }
                }
            });
            return;
        }
        afhs afhsVar = this.c;
        afhr afhrVar = new afhr(afhsVar, this.h);
        synchronized (afhsVar.d) {
            if (afhsVar.i != null) {
                afhsVar.i.a();
            }
            afhsVar.i = afhrVar;
        }
        auwa.a(afhrVar, afhsVar.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x003f */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        if (java.lang.Integer.parseInt(r2) == 1) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0053 A[PHI: r2 r3
      0x0053: PHI (r2v8 java.lang.String) = (r2v13 java.lang.String), (r2v12 java.lang.String) binds: [B:20:0x0051, B:13:0x003c] A[DONT_GENERATE, DONT_INLINE]
      0x0053: PHI (r3v4 android.database.Cursor) = (r3v3 android.database.Cursor), (r3v5 android.database.Cursor) binds: [B:20:0x0051, B:13:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        Cursor cursorQuery;
        czeb czebVar = (czeb) this.d.get();
        Context context = this.i;
        if (afhl.a(context)) {
            ContentResolver contentResolver = context.getContentResolver();
            ?? r2 = 0;
            string = null;
            string = null;
            string = null;
            String string = null;
            try {
                try {
                    cursorQuery = contentResolver.query(afhl.b, new String[]{BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.VALUE}, "name=?", new String[]{"use_location_for_services"}, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToNext()) {
                                string = cursorQuery.getString(0);
                            }
                        } catch (RuntimeException e) {
                            e = e;
                            cqbd cqbdVarE = afhl.a.e();
                            cqbdVarE.I("Failed to get 'Use My Location' setting.");
                            cqbdVarE.s(e);
                            if (cursorQuery != null) {
                            }
                            if (string != null) {
                            }
                            if (czebVar == null) {
                            }
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    r2 = contentResolver;
                    if (r2 != 0) {
                        r2.close();
                    }
                    throw th;
                }
            } catch (RuntimeException e2) {
                e = e2;
                cursorQuery = null;
            } catch (Throwable th2) {
                th = th2;
                if (r2 != 0) {
                }
                throw th;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            if (string != null) {
            }
            if (czebVar == null) {
                czebVar.ak();
                return;
            }
            return;
        }
        LocationManager locationManager = this.j;
        if (locationManager == null || !(locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network"))) {
            if (czebVar != null) {
                czebVar.am();
            }
        } else if (!this.k.i()) {
            if (czebVar != null) {
                czebVar.ah();
            }
        } else {
            if (czebVar != null) {
                czebVar.F();
            }
            ((ekrd) ((ekrd) a.h()).h("com/google/android/apps/messaging/ui/mediapicker/c2o/location/picker/LocationAttachmentPickerPresenter", "startListeningForCurrentLocation", 170, "LocationAttachmentPickerPresenter.java")).q("Requesting current location");
            defn defnVarC = this.b.c(100);
            defnVarC.a(new defh() { // from class: czdw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.defh
                public final void e(Object obj) {
                    czec czecVar = this.a;
                    czecVar.h((Location) obj);
                    ddnn ddnnVar = czecVar.b;
                    LocationRequest locationRequestA = new ddnv(102, TimeUnit.SECONDS.toMillis(30L)).a();
                    Looper mainLooper = Looper.getMainLooper();
                    if (mainLooper == null) {
                        mainLooper = Looper.myLooper();
                        dclh.n(mainLooper, "invalid null looper");
                    }
                    ((ddos) ddnnVar).e(locationRequestA, dcic.b(czecVar, mainLooper, ddnu.class.getSimpleName()));
                }
            });
            defnVarC.t(new defe() { // from class: czdx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.defe
                public final void d(Exception exc) {
                    ((ekrd) ((ekrd) ((ekrd) czec.a.j()).g(exc)).h("com/google/android/apps/messaging/ui/mediapicker/c2o/location/picker/LocationAttachmentPickerPresenter", "startListeningForCurrentLocation", (char) 187, "LocationAttachmentPickerPresenter.java")).q("Failed to get the current location");
                    this.a.c();
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ddnu
    public final void h(Location location) {
        this.e = location;
        if (this.h == null) {
            e();
        } else {
            c();
        }
    }
}
