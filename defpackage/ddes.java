package defpackage;

import android.app.BroadcastOptions;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import com.android.vcard.VCardConfig;
import com.google.android.gms.iid.MessengerCompat;
import j$.util.Objects;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ddes {
    static String a = null;
    static boolean b = false;
    static int c;
    static BroadcastReceiver d;
    private static final Pattern k = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");
    public final Context e;
    final Map f = new csq();
    Messenger g;
    Messenger h;
    MessengerCompat i;
    PendingIntent j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ddes(Context context) {
        this.e = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b(Context context) {
        String str = a;
        if (str != null) {
            return str;
        }
        Process.myUid();
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(new Intent("com.google.iid.TOKEN_REQUEST"), 0);
        if (listQueryBroadcastReceivers != null) {
            Iterator<ResolveInfo> it = listQueryBroadcastReceivers.iterator();
            while (it.hasNext()) {
                String str2 = it.next().activityInfo.packageName;
                if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", str2) != 0) {
                    Log.w("InstanceID", a.a(str2, "Possible malicious package ", " declares com.google.iid.TOKEN_REQUEST without permission"));
                } else if (i(packageManager, str2)) {
                    break;
                }
            }
            Log.w("InstanceID", "Failed to resolve IID implementation package, falling back");
            if (!i(packageManager, "com.google.android.gms")) {
                Log.w("InstanceID", "Google Play services is missing, unable to get tokens");
                return null;
            }
        } else {
            Log.w("InstanceID", "Failed to resolve IID implementation package, falling back");
            if (!i(packageManager, "com.google.android.gms")) {
            }
        }
        b = true;
        return a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized String c() {
        int i;
        i = c;
        c = i + 1;
        return Integer.toString(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Bundle f(Bundle bundle) throws RemoteException, IOException {
        Bundle bundle2;
        ConditionVariable conditionVariable = new ConditionVariable();
        Class<?> cls = getClass();
        String strC = c();
        synchronized (cls) {
            this.f.put(strC, conditionVariable);
        }
        if (this.g == null) {
            Context context = this.e;
            dclh.m(context);
            b(context);
            this.g = new Messenger(new ddeq(this, Looper.getMainLooper()));
        }
        if (a == null) {
            throw new IOException("MISSING_INSTANCEID_SERVICE");
        }
        Intent intent = new Intent(true != b ? "com.google.android.c2dm.intent.REGISTER" : "com.google.iid.TOKEN_REQUEST");
        intent.setPackage(a);
        intent.putExtras(bundle);
        e(intent);
        intent.putExtra("kid", a.a(strC, "|ID|", "|"));
        intent.putExtra("X-kid", a.a(strC, "|ID|", "|"));
        boolean zEquals = Objects.equals(a, "com.google.android.gsf");
        String stringExtra = intent.getStringExtra("useGsf");
        if (stringExtra != null) {
            zEquals = stringExtra.equals("1");
        }
        if (Log.isLoggable("InstanceID", 3)) {
            Log.d("InstanceID", "Sending ".concat(String.valueOf(String.valueOf(intent.getExtras()))));
        }
        Messenger messenger = this.h;
        if (messenger != null) {
            intent.putExtra("google.messenger", this.g);
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                messenger.send(messageObtain);
            } catch (RemoteException unused) {
                if (Log.isLoggable("InstanceID", 3)) {
                    Log.d("InstanceID", "Messenger failed, fallback to startService");
                }
            }
        } else if (zEquals) {
            synchronized (ddes.class) {
                if (d == null) {
                    Context context2 = this.e;
                    dclh.m(context2);
                    dder dderVar = new dder(this);
                    d = dderVar;
                    if (Log.isLoggable("InstanceID", 3)) {
                        Log.d("InstanceID", "Registered GSF callback receiver");
                    }
                    IntentFilter intentFilter = new IntentFilter("com.google.android.c2dm.intent.REGISTRATION");
                    intentFilter.addCategory(context2.getPackageName());
                    kxj.h(context2, dderVar, intentFilter, "com.google.android.c2dm.permission.SEND");
                }
            }
            Context context3 = this.e;
            dclh.m(context3);
            g(context3, intent);
        } else {
            intent.putExtra("google.messenger", this.g);
            intent.putExtra("messenger2", "1");
            MessengerCompat messengerCompat = this.i;
            if (messengerCompat != null) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.obj = intent;
                try {
                    messengerCompat.b(messageObtain2);
                } catch (RemoteException unused2) {
                    if (Log.isLoggable("InstanceID", 3)) {
                        Log.d("InstanceID", "Messenger failed, fallback to startService");
                    }
                }
            } else if (b) {
                Context context4 = this.e;
                dclh.m(context4);
                g(context4, intent);
            } else {
                Context context5 = this.e;
                dclh.m(context5);
                context5.startService(intent);
            }
        }
        conditionVariable.block(30000L);
        synchronized (getClass()) {
            Object objRemove = this.f.remove(strC);
            if (!(objRemove instanceof Bundle)) {
                if (objRemove instanceof String) {
                    throw new IOException((String) objRemove);
                }
                Log.w("InstanceID", a.E(objRemove, "No response "));
                throw new IOException("TIMEOUT");
            }
            bundle2 = (Bundle) objRemove;
        }
        return bundle2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void g(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT < 34) {
            context.sendBroadcast(intent);
        } else {
            context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(String str, Object obj) {
        synchronized (getClass()) {
            Map map = this.f;
            Object obj2 = map.get(str);
            map.put(str, obj);
            if (obj2 != null) {
                j(obj2, obj);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean i(PackageManager packageManager, String str) throws PackageManager.NameNotFoundException {
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
            a = applicationInfo.packageName;
            int i = applicationInfo.uid;
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void j(Object obj, Object obj2) throws RemoteException {
        if (obj instanceof ConditionVariable) {
            ((ConditionVariable) obj).open();
        }
        if (obj instanceof Messenger) {
            Messenger messenger = (Messenger) obj;
            Message messageObtain = Message.obtain();
            messageObtain.obj = obj2;
            try {
                messenger.send(messageObtain);
            } catch (RemoteException e) {
                Log.w("InstanceID", "Failed to send response ".concat(e.toString()));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Bundle a(Bundle bundle) throws RemoteException, IOException {
        Bundle bundleF = f(bundle);
        if (bundleF == null || !bundleF.containsKey("google.messenger")) {
            return bundleF;
        }
        Bundle bundleF2 = f(bundle);
        if (bundleF2 == null || !bundleF2.containsKey("google.messenger")) {
            return bundleF2;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(Intent intent) {
        String strSubstring;
        if (intent == null) {
            if (Log.isLoggable("InstanceID", 3)) {
                Log.d("InstanceID", "Unexpected response: null");
                return;
            }
            return;
        }
        String action = intent.getAction();
        if (!Objects.equals(action, "com.google.android.c2dm.intent.REGISTRATION") && !Objects.equals(action, "com.google.android.gms.iid.InstanceID")) {
            if (Log.isLoggable("InstanceID", 3)) {
                Log.d("InstanceID", "Unexpected response ".concat(String.valueOf(intent.getAction())));
                return;
            }
            return;
        }
        String stringExtra = intent.getStringExtra("registration_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("unregistered");
        }
        if (stringExtra != null) {
            Matcher matcher = k.matcher(stringExtra);
            if (!matcher.matches()) {
                if (Log.isLoggable("InstanceID", 3)) {
                    Log.d("InstanceID", "Unexpected response string: ".concat(stringExtra));
                    return;
                }
                return;
            }
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            Bundle extras = intent.getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            extras.putString("registration_id", strGroup2);
            h(strGroup, extras);
            return;
        }
        String stringExtra2 = intent.getStringExtra("error");
        if (stringExtra2 == null) {
            Log.w("InstanceID", "Unexpected response, no error or registration id ".concat(String.valueOf(String.valueOf(intent.getExtras()))));
            return;
        }
        if (Log.isLoggable("InstanceID", 3)) {
            Log.d("InstanceID", "Received InstanceID error ".concat(stringExtra2));
        }
        String str = null;
        if (stringExtra2.startsWith("|")) {
            String[] strArrSplit = stringExtra2.split("\\|");
            if (!Objects.equals(strArrSplit[1], "ID")) {
                Log.w("InstanceID", "Unexpected structured response ".concat(stringExtra2));
            }
            if (strArrSplit.length > 2) {
                String str2 = strArrSplit[2];
                strSubstring = strArrSplit[3];
                if (strSubstring.startsWith(":")) {
                    strSubstring = strSubstring.substring(1);
                }
                str = str2;
            } else {
                strSubstring = "UNKNOWN";
            }
            stringExtra2 = strSubstring;
            intent.putExtra("error", stringExtra2);
        }
        if (str != null) {
            h(str, stringExtra2);
            return;
        }
        synchronized (getClass()) {
            Map map = this.f;
            for (String str3 : map.keySet()) {
                Object obj = map.get(str3);
                map.put(str3, stringExtra2);
                if (obj != null) {
                    j(obj, stringExtra2);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final synchronized void e(Intent intent) {
        if (this.j == null) {
            Intent intent2 = new Intent();
            intent2.setPackage("com.google.example.invalidpackage");
            Context context = this.e;
            dclh.m(context);
            this.j = ddmt.a(context, intent2, VCardConfig.FLAG_APPEND_TYPE_PARAM);
        }
        intent.putExtra("app", this.j);
    }
}
