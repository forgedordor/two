package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nw extends ol implements View.OnKeyListener, PopupWindow.OnDismissListener, op {
    public final Handler a;
    View d;
    ViewTreeObserver e;
    boolean f;
    private final Context h;
    private final int i;
    private final int j;
    private final boolean k;
    private View q;
    private boolean s;
    private boolean t;
    private int u;
    private int v;
    private boolean x;
    private oo y;
    private PopupWindow.OnDismissListener z;
    private final List l = new ArrayList();
    public final List b = new ArrayList();
    final ViewTreeObserver.OnGlobalLayoutListener c = new nr(this);
    private final View.OnAttachStateChangeListener m = new ns(this);
    private final ut n = new nu(this);
    private int o = 0;
    private int p = 0;
    private boolean w = false;
    private int r = B();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nw(Context context, View view, int i, boolean z) {
        this.h = context;
        this.q = view;
        this.j = i;
        this.k = z;
        Resources resources = context.getResources();
        this.i = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.a = new Handler();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int B() {
        return this.q.getLayoutDirection() == 1 ? 0 : 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void C(oc ocVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        nv nvVar;
        View childAt;
        MenuItem item;
        nz nzVar;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.h;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        nz nzVar2 = new nz(ocVar, layoutInflaterFrom, this.k, R.layout.abc_cascading_menu_item_layout);
        if (!x() && this.w) {
            nzVar2.b = true;
        } else if (x()) {
            nzVar2.b = ol.z(ocVar);
        }
        int iA = A(nzVar2, context, this.i);
        uv uvVar = new uv(context, this.j);
        uvVar.b = this.n;
        uvVar.m = this;
        uvVar.t(this);
        uvVar.l = this.q;
        uvVar.j = this.p;
        uvVar.y();
        uvVar.w();
        uvVar.e(nzVar2);
        uvVar.r(iA);
        uvVar.j = this.p;
        List list = this.b;
        if (list.size() > 0) {
            nvVar = (nv) list.get(list.size() - 1);
            oc ocVar2 = nvVar.b;
            int size = ocVar2.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    item = null;
                    break;
                }
                item = ocVar2.getItem(i);
                if (item.hasSubMenu() && ocVar == item.getSubMenu()) {
                    break;
                } else {
                    i++;
                }
            }
            if (item != null) {
                ListView listViewA = nvVar.a();
                ListAdapter adapter = listViewA.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    nzVar = (nz) headerViewListAdapter.getWrappedAdapter();
                } else {
                    nzVar = (nz) adapter;
                    headersCount = 0;
                }
                int count = nzVar.getCount();
                int i2 = 0;
                while (true) {
                    if (i2 >= count) {
                        i2 = -1;
                        break;
                    } else if (item == nzVar.getItem(i2)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                childAt = (i2 != -1 && (firstVisiblePosition = (i2 + headersCount) - listViewA.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewA.getChildCount()) ? listViewA.getChildAt(firstVisiblePosition) : null;
            }
            if (childAt == null) {
                if (Build.VERSION.SDK_INT <= 28) {
                    Method method = uv.a;
                    if (method != null) {
                        try {
                            method.invoke(uvVar.r, false);
                        } catch (Exception unused) {
                            Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                        }
                    }
                } else {
                    uvVar.r.setTouchModal(false);
                }
                uvVar.r.setEnterTransition(null);
                ListView listViewA2 = ((nv) this.b.get(r9.size() - 1)).a();
                int[] iArr = new int[2];
                listViewA2.getLocationOnScreen(iArr);
                Rect rect = new Rect();
                this.d.getWindowVisibleDisplayFrame(rect);
                int i3 = (this.r != 1 ? iArr[0] - iA >= 0 : (iArr[0] + listViewA2.getWidth()) + iA > rect.right) ? 0 : 1;
                this.r = i3;
                uvVar.l = childAt;
                if ((this.p & 5) == 5) {
                    if (i3 == 0) {
                        iA = childAt.getWidth();
                    }
                    uvVar.g = iA;
                    uvVar.i = true;
                    uvVar.h = true;
                    uvVar.j(0);
                } else {
                    iA = i3 != 0 ? childAt.getWidth() : -iA;
                    uvVar.g = iA;
                    uvVar.i = true;
                    uvVar.h = true;
                    uvVar.j(0);
                }
            } else {
                if (this.s) {
                    uvVar.g = this.u;
                }
                if (this.t) {
                    uvVar.j(this.v);
                }
                uvVar.s(this.g);
            }
            this.b.add(new nv(uvVar, ocVar, this.r));
            uvVar.v();
            tm tmVar = uvVar.e;
            tmVar.setOnKeyListener(this);
            if (nvVar == null || !this.x || ocVar.e == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) tmVar, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(ocVar.e);
            tmVar.addHeaderView(frameLayout, null, false);
            uvVar.v();
            return;
        }
        nvVar = null;
        if (childAt == null) {
        }
        this.b.add(new nv(uvVar, ocVar, this.r));
        uvVar.v();
        tm tmVar2 = uvVar.e;
        tmVar2.setOnKeyListener(this);
        if (nvVar == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.op
    public final void d(oc ocVar, boolean z) {
        List list = this.b;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (ocVar == ((nv) list.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < list.size()) {
            ((nv) list.get(i2)).b.i(false);
        }
        nv nvVar = (nv) list.remove(i);
        nvVar.b.m(this);
        if (this.f) {
            uv uvVar = nvVar.a;
            uvVar.r.setExitTransition(null);
            uvVar.r.setAnimationStyle(0);
        }
        nvVar.a.m();
        int size2 = list.size();
        if (size2 > 0) {
            this.r = ((nv) list.get(size2 - 1)).c;
        } else {
            this.r = B();
        }
        if (size2 != 0) {
            if (z) {
                ((nv) list.get(0)).b.i(false);
                return;
            }
            return;
        }
        m();
        oo ooVar = this.y;
        if (ooVar != null) {
            ooVar.a(ocVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.e;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.e.removeGlobalOnLayoutListener(this.c);
            }
            this.e = null;
        }
        this.d.removeOnAttachStateChangeListener(this.m);
        this.z.onDismiss();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.op
    public final Parcelable dG() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ot
    public final ListView dH() {
        List list = this.b;
        if (list.isEmpty()) {
            return null;
        }
        return ((nv) list.get(list.size() - 1)).a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.op
    public final void e(oo ooVar) {
        this.y = ooVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.op
    public final void f(boolean z) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            y(((nv) it.next()).a().getAdapter()).notifyDataSetChanged();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.op
    public final boolean g() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.op
    public final boolean h(ox oxVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        for (nv nvVar : this.b) {
            if (oxVar == nvVar.b) {
                nvVar.a().requestFocus();
                return true;
            }
        }
        if (!oxVar.hasVisibleItems()) {
            return false;
        }
        l(oxVar);
        oo ooVar = this.y;
        if (ooVar != null) {
            ooVar.b(oxVar);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ol
    public final void l(oc ocVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ocVar.h(this, this.h);
        if (x()) {
            C(ocVar);
        } else {
            this.l.add(ocVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ot
    public final void m() {
        List list = this.b;
        int size = list.size();
        if (size <= 0) {
            return;
        }
        nv[] nvVarArr = (nv[]) list.toArray(new nv[size]);
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            uv uvVar = nvVarArr[size].a;
            if (uvVar.x()) {
                uvVar.m();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ol
    public final void o(View view) {
        if (this.q != view) {
            this.q = view;
            this.p = Gravity.getAbsoluteGravity(this.o, view.getLayoutDirection());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        nv nvVar;
        List list = this.b;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                nvVar = null;
                break;
            }
            nvVar = (nv) list.get(i);
            if (!nvVar.a.x()) {
                break;
            } else {
                i++;
            }
        }
        if (nvVar != null) {
            nvVar.b.i(false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        m();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ol
    public final void p(boolean z) {
        this.w = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ol
    public final void q(int i) {
        if (this.o != i) {
            this.o = i;
            this.p = Gravity.getAbsoluteGravity(i, this.q.getLayoutDirection());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ol
    public final void r(int i) {
        this.s = true;
        this.u = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ol
    public final void s(PopupWindow.OnDismissListener onDismissListener) {
        this.z = onDismissListener;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ol
    public final void t(boolean z) {
        this.x = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ol
    public final void u(int i) {
        this.t = true;
        this.v = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ot
    public final void v() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (x()) {
            return;
        }
        List list = this.l;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C((oc) it.next());
        }
        list.clear();
        View view = this.q;
        this.d = view;
        if (view != null) {
            ViewTreeObserver viewTreeObserver = this.e;
            ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
            this.e = viewTreeObserver2;
            if (viewTreeObserver == null) {
                viewTreeObserver2.addOnGlobalLayoutListener(this.c);
            }
            this.d.addOnAttachStateChangeListener(this.m);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ol
    protected final boolean w() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ot
    public final boolean x() {
        List list = this.b;
        return list.size() > 0 && ((nv) list.get(0)).a.x();
    }

    @Override // defpackage.op
    public final void n(Parcelable parcelable) {
    }
}
