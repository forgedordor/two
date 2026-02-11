package defpackage;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.receiver.link.CustomTabsBroadcastReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class daof {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(Uri uri, dakl daklVar, Context context, aijh aijhVar, PackageManager packageManager) {
        String str;
        if (uri == null) {
            return;
        }
        akz akzVar = null;
        if (cqmz.v(uri)) {
            Uri uri2 = Uri.parse(String.valueOf(uri.getScheme()).concat("://"));
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", uri2), 65536);
            ResolveInfo resolveInfoResolveActivity2 = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", uri), 65536);
            if (resolveInfoResolveActivity != null && resolveInfoResolveActivity2 != null && resolveInfoResolveActivity2.activityInfo.packageName.equals(resolveInfoResolveActivity.activityInfo.packageName) && resolveInfoResolveActivity2.activityInfo.name.equals(resolveInfoResolveActivity.activityInfo.name)) {
                if (resolveInfoResolveActivity2.activityInfo.packageName.equals("android") && resolveInfoResolveActivity2.activityInfo.name.equals("com.android.internal.app.ResolverActivity")) {
                    if (packageManager.queryIntentActivities(new Intent("android.intent.action.VIEW", uri), 0).size() <= packageManager.queryIntentActivities(new Intent("android.intent.action.VIEW", uri2), 0).size()) {
                    }
                } else {
                    aky akyVar = new aky();
                    akyVar.b = ActivityOptions.makeCustomAnimation(context, R.anim.chrome_tab_slide_in_right, R.anim.chrome_tab_slide_out_left);
                    akyVar.a.putExtra("android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE", new kum(ActivityOptions.makeCustomAnimation(context, R.anim.chrome_tab_slide_in_left, R.anim.chrome_tab_slide_out_right)).a());
                    String string = context.getString(R.string.action_share);
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.SEND");
                    intent.putExtra("android.intent.extra.TEXT", uri.toString());
                    intent.setType("text/plain");
                    akyVar.b(string, PendingIntent.getActivity(context, 0, intent, 201326592));
                    String string2 = context.getString(R.string.message_context_menu_copy_text);
                    aiiw aiiwVarC = aiiw.c(context, CustomTabsBroadcastReceiver.class, "android.intent.action.VIEW");
                    aiiwVarC.f(context.getPackageName());
                    Intent intentA = aiiwVarC.a();
                    intentA.setData(uri);
                    akyVar.b(string2, PendingIntent.getBroadcast(context, 0, intentA, 201326592));
                    akz akzVarA = akyVar.a();
                    List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
                    ArrayList arrayList = new ArrayList();
                    Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().serviceInfo.packageName);
                    }
                    if (arrayList.isEmpty()) {
                        cqca.n("Bugle", "Couldn't find activity to launch custom tab.");
                        str = null;
                    } else {
                        ResolveInfo resolveInfoResolveActivity3 = context.getPackageManager().resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://")), 65536);
                        str = resolveInfoResolveActivity3 == null ? null : resolveInfoResolveActivity3.activityInfo.packageName;
                        if (!arrayList.contains(str)) {
                            str = (String) arrayList.get(0);
                        }
                    }
                    if (str != null) {
                        akzVarA.a.setPackage(str);
                        akzVar = akzVarA;
                    }
                }
            }
        }
        if (akzVar == null) {
            aijhVar.t(context, uri.toString());
            return;
        }
        try {
            akzVar.a(context, uri);
        } catch (ActivityNotFoundException e) {
            cqca.p("Bugle", e, "Couldn't find activity to launch custom tabs:");
            daklVar.i(R.string.activity_not_found_message);
        }
    }
}
