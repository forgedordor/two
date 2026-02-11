package com.google.android.gms.people.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.people.internal.IPeopleService;
import com.google.android.ims.util.common.RcsIntents;
import defpackage.dcfo;
import defpackage.dcfp;
import defpackage.dcgq;
import defpackage.dcib;
import defpackage.dcke;
import defpackage.dcko;
import defpackage.ddlh;
import defpackage.dduk;
import defpackage.dduq;
import defpackage.ddxc;
import defpackage.ddxd;
import defpackage.ddxi;
import defpackage.ddxo;
import defpackage.ddyc;
import java.util.HashMap;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class PeopleClientImpl extends dcko {
    private static volatile Bundle x;
    private static volatile Bundle y;
    public final String a;
    public final String v;
    public final Context w;
    private final HashMap z;

    /* compiled from: PG */
    public static final class OnDataChangedBinderCallback extends AbstractPeopleCallbacks {
        private final dcib a;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public OnDataChangedBinderCallback(dcib<dduq> dcibVar) {
            this.a = dcibVar;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // com.google.android.gms.people.internal.AbstractPeopleCallbacks, com.google.android.gms.people.internal.IPeopleCallbacks
        public void onBundleLoaded(int i, Bundle bundle, Bundle bundle2) {
            if (i != 0) {
                if (Log.isLoggable("PeopleClient", 5)) {
                    Log.w("PeopleClient", "Non-success data changed callback received.");
                }
            } else {
                dcib dcibVar = this.a;
                bundle2.getString("account");
                bundle2.getString("pagegaiaid");
                bundle2.getInt("scope");
                dcibVar.b(new ddxc());
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public void release() {
            this.a.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PeopleClientImpl(Context context, Looper looper, dcfo dcfoVar, dcfp dcfpVar, String str, dcke dckeVar) {
        super(context.getApplicationContext(), looper, 5, dckeVar, dcfoVar, dcfpVar);
        this.z = new HashMap();
        this.w = context;
        this.a = str;
        this.v = dckeVar.e;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000f: CONSTRUCTOR 
      (r3v0 int)
      (null java.lang.String)
      (wrap:android.app.PendingIntent:?: TERNARY null = ((r4v0 android.os.Bundle) == (null android.os.Bundle)) ? (null android.app.PendingIntent) : (wrap:android.app.PendingIntent:0x000d: CHECK_CAST (android.app.PendingIntent) (wrap:android.os.Parcelable:0x0009: INVOKE 
      (r4v0 android.os.Bundle)
      (wrap:java.lang.String:SGET  A[WRAPPED] com.google.android.ims.util.common.RcsIntents.EXTRA_PENDING_INTENT java.lang.String)
     VIRTUAL call: android.os.Bundle.getParcelable(java.lang.String):android.os.Parcelable A[MD:<T extends android.os.Parcelable>:(java.lang.String):T extends android.os.Parcelable (c), WRAPPED] (LINE:10))))
     A[MD:(int, java.lang.String, android.app.PendingIntent):void (m)] (LINE:16) call: com.google.android.gms.common.api.Status.<init>(int, java.lang.String, android.app.PendingIntent):void type: CONSTRUCTOR */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* bridge */ /* synthetic */ Status O(int i, Bundle bundle) {
        return new Status(i, null, bundle == null ? null : (PendingIntent) bundle.getParcelable(RcsIntents.EXTRA_PENDING_INTENT));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final void C(int i, IBinder iBinder, Bundle bundle, int i2) {
        if (i == 0) {
            i = 0;
            if (bundle != null) {
                N(bundle.getBundle("post_init_configuration"));
            }
        }
        super.C(i, iBinder, bundle == null ? null : bundle.getBundle("post_init_resolution"), i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final IPeopleService M() {
        return (IPeopleService) super.w();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void N(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ddxi.a = bundle.getBoolean("use_contactables_api", true);
        ddyc.a.b(bundle.getStringArray("config.url_uncompress.patterns"), bundle.getStringArray("config.url_uncompress.replacements"));
        x = bundle.getBundle("config.email_type_map");
        y = bundle.getBundle("config.phone_type_map");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void P(dcgq dcgqVar, int i) {
        super.B();
        ddxd ddxdVar = new ddxd(dcgqVar);
        try {
            M().loadOwners(ddxdVar, false, false, null, null, i, ddlh.a());
        } catch (RemoteException unused) {
            ddxdVar.onDataHolderLoaded(8, null, null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcko, com.google.android.gms.common.internal.BaseGmsClient, defpackage.dcfc
    public final int a() {
        return 12451000;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final /* synthetic */ IInterface b(IBinder iBinder) {
        return IPeopleService.Stub.asInterface(iBinder);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final String c() {
        return "com.google.android.gms.people.internal.IPeopleService";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final String d() {
        return "com.google.android.gms.people.service.START";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final Bundle g() {
        Bundle bundle = new Bundle();
        bundle.putString("social_client_application_id", this.a);
        bundle.putString("real_client_package_name", this.v);
        bundle.putBoolean("support_new_image_callback", true);
        return bundle;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final boolean gq() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final Feature[] gr() {
        return dduk.A;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.common.internal.BaseGmsClient, defpackage.dcfc
    public final void m() {
        HashMap map = this.z;
        synchronized (map) {
            if (p()) {
                for (OnDataChangedBinderCallback onDataChangedBinderCallback : map.values()) {
                    onDataChangedBinderCallback.release();
                    try {
                        M().registerDataChangedListener(onDataChangedBinderCallback, false, null, null, 0, ddlh.a());
                    } catch (RemoteException e) {
                        ddxo.a("Failed to unregister listener", e);
                    } catch (IllegalStateException e2) {
                        ddxo.a("PeopleService is in unexpected state", e2);
                    }
                }
                this.z.clear();
            } else {
                this.z.clear();
            }
        }
        super.m();
    }
}
