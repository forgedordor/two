package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.provider.ContactsContract;
import android.text.TextUtils;
import android.view.View;
import com.android.vcard.VCardConfig;
import com.google.android.apps.messaging.ui.vcard.VCardDetailActivity;
import com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequest;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class udb implements avbr {
    static final cczi a = cdag.h(cdag.b, "disable_logging_uma_contact_details_launch", false);
    private final bxfu b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final dakl f;
    private final alrj g;
    private final fcsu h;
    private final fcsu i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public udb(bxfu bxfuVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, dakl daklVar, alrj alrjVar, fcsu fcsuVar4, fcsu fcsuVar5) {
        this.b = bxfuVar;
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.f = daklVar;
        this.g = alrjVar;
        this.h = fcsuVar4;
        this.i = fcsuVar5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avbr
    public final void a(Context context, Uri uri) {
        bxfu bxfuVar = this.b;
        Uri uriE = bxlf.e(context, uri);
        ejwl.a(bxfuVar.j(uriE));
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setDataAndType(uriE, "text/x-vCard".toLowerCase(Locale.US));
        intent.addFlags(1);
        this.f.o(context, intent);
        ((udd) this.c.b()).a(7);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avbr
    public final void b(Context context, Uri uri) throws IOException {
        eiid.o(context, new Intent(context, (Class<?>) VCardDetailActivity.class).putExtra("vcard_uri", bxlf.e(context, uri)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    @Override // defpackage.avbr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Context context, alqm alqmVar, int i, List list) {
        Intent intent = new Intent("android.intent.action.INSERT");
        cczv cczvVar = alvx.a;
        boolean zBooleanValue = ((Boolean) new alur().get()).booleanValue();
        String str = "phone";
        if (!zBooleanValue) {
            String strN = alqmVar.n();
            cqce cqceVar = cmvy.a;
            if (true == alwh.i(strN)) {
            }
        } else if (true == alqmVar.t()) {
            str = "email";
        }
        intent.setType("vnd.android.cursor.dir/contact");
        intent.putExtra(str, ((apzt) this.h.b()).a() ? alqmVar.m(zBooleanValue) : alqmVar.p(zBooleanValue));
        if (list != null && !list.isEmpty()) {
            intent.putParcelableArrayListExtra(GroupManagementRequest.DATA_TAG, new ArrayList<>(list));
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES);
        }
        this.f.o(context, intent);
        ((udd) this.c.b()).a(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avbr
    public final void d(Context context, Uri uri, final int i, List list) {
        Intent intent = new Intent("android.intent.action.EDIT");
        intent.setDataAndType(uri, "vnd.android.cursor.item/contact");
        intent.putExtra("finishActivityOnSaveCompleted", true);
        if (list != null && !list.isEmpty()) {
            intent.putParcelableArrayListExtra(GroupManagementRequest.DATA_TAG, new ArrayList<>(list));
        }
        this.f.o(context, intent);
        ((udm) this.d.b()).a.b(new fdap() { // from class: udl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                elgq elgqVar = (elgq) obj;
                elgqVar.getClass();
                elgqVar.a(i);
                elgqVar.b(4);
                return fctx.a;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void e(Context context, View view, Rect rect, long j, String str, long j2, alqm alqmVar, int i, List list) {
        if (context == null && view != null) {
            context = view.getContext();
        }
        if (j == -1 || TextUtils.isEmpty(str)) {
            if (alqmVar != null) {
                if (!((aqix) this.i.b()).a()) {
                    cczv cczvVar = alvx.a;
                    if (bbbd.n(alqmVar.p(((Boolean) new alur().get()).booleanValue()))) {
                        return;
                    }
                }
                alqm alqmVarW = this.g.w(alqmVar);
                context.getClass();
                c(context, alqmVarW, i, list);
                return;
            }
            return;
        }
        Uri uriWithAppendedPath = j == -2 ? Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_LOOKUP_URI, str) : ContactsContract.Contacts.getLookupUri(j, str);
        if (j2 != -1) {
            uriWithAppendedPath = uriWithAppendedPath.buildUpon().appendQueryParameter("directory", Long.toString(j2)).build();
        }
        context.getClass();
        String[] strArr = new String[0];
        if (view != null) {
            ContactsContract.QuickContact.showQuickContact(context, view, uriWithAppendedPath, 3, strArr);
        } else if (rect != null) {
            ContactsContract.QuickContact.showQuickContact(context, rect, uriWithAppendedPath, 3, strArr);
        }
        if (((Boolean) a.e()).booleanValue()) {
            return;
        }
        ains ainsVar = (ains) this.e.b();
        int i2 = i - 1;
        if (i == 0) {
            throw null;
        }
        ainsVar.e("Bugle.Contact.Details.Launch.Counts", i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avbr
    public final void f(View view, long j, String str, long j2, alqm alqmVar, int i) {
        e(null, view, null, j, str, j2, alqmVar, i, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avbr
    public final void g(Context context, Rect rect, long j, String str, long j2, alqm alqmVar, int i, List list) {
        e(context, null, rect, j, str, j2, alqmVar, i, list);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.avbr
    public final void h(Context context, Uri uri) {
        d(context, uri, 2, null);
    }
}
