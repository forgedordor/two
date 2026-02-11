package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import com.google.android.material.datepicker.MaterialCalendarGridView;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eeit extends BaseAdapter {
    static final int a = eejd.e().getMaximum(4);
    private static final int h = (eejd.e().getMaximum(5) + eejd.e().getMaximum(7)) - 1;
    public final eeis b;
    public final eeht c;
    public Collection d;
    public eehs e;
    final eehq f;
    final eehu g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eeit(eeis eeisVar, eeht eehtVar, eehq eehqVar, eehu eehuVar) {
        this.b = eeisVar;
        this.c = eehtVar;
        this.f = eehqVar;
        this.g = eehuVar;
        this.d = eehtVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f(TextView textView, long j, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        eehr eehrVar;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        boolean zG = g(j);
        eeht eehtVar = this.c;
        Iterator it = eehtVar.b().iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                z2 = false;
                break;
            }
            Object obj = ((lcb) it.next()).a;
            if (obj != null && ((Long) obj).longValue() == j) {
                z2 = true;
                break;
            }
        }
        Iterator it2 = eehtVar.b().iterator();
        while (true) {
            if (!it2.hasNext()) {
                z3 = false;
                break;
            }
            Object obj2 = ((lcb) it2.next()).b;
            if (obj2 != null && ((Long) obj2).longValue() == j) {
                z3 = true;
                break;
            }
        }
        Calendar calendarD = eejd.d();
        Calendar calendarE = eejd.e();
        calendarE.setTimeInMillis(j);
        String str = calendarD.get(1) == calendarE.get(1) ? eejd.b("MMMMEEEEd", Locale.getDefault()).format(new Date(j)) : eejd.b("yMMMMEEEEd", Locale.getDefault()).format(new Date(j));
        if (zG) {
            str = String.format(context.getString(R.string.mtrl_picker_today_description), str);
        }
        if (z2) {
            str = String.format(context.getString(R.string.mtrl_picker_start_date_description), str);
        } else if (z3) {
            str = String.format(context.getString(R.string.mtrl_picker_end_date_description), str);
        }
        textView.setContentDescription(str);
        if (this.f.c.a()) {
            textView.setEnabled(true);
            Iterator it3 = eehtVar.a().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                } else if (eejd.a(j) == eejd.a(((Long) it3.next()).longValue())) {
                    z = true;
                    break;
                }
            }
            textView.setSelected(z);
            eehrVar = z ? this.e.b : g(j) ? this.e.c : this.e.a;
        } else {
            textView.setEnabled(false);
            eehrVar = this.e.g;
        }
        if (this.g == null || i == -1) {
            eehrVar.d(textView);
            return;
        }
        eeis eeisVar = this.b;
        int i2 = eeisVar.c;
        int i3 = eeisVar.b;
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean g(long j) {
        return eejd.d().getTimeInMillis() == j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a(int i) {
        return b() + (i - 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b() {
        eeis eeisVar = this.b;
        Calendar calendar = eeisVar.a;
        int i = calendar.get(7);
        int firstDayOfWeek = this.f.e;
        if (firstDayOfWeek <= 0) {
            firstDayOfWeek = calendar.getFirstDayOfWeek();
        }
        int i2 = i - firstDayOfWeek;
        return i2 < 0 ? i2 + eeisVar.d : i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int c() {
        return (b() + this.b.e) - 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: getItem(I)Ljava/lang/Object; */
    @Override // android.widget.Adapter
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i) {
        if (i < b() || i > c()) {
            return null;
        }
        eeis eeisVar = this.b;
        int iB = i - b();
        Calendar calendarC = eejd.c(eeisVar.a);
        calendarC.set(5, iB + 1);
        return Long.valueOf(calendarC.getTimeInMillis());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(MaterialCalendarGridView materialCalendarGridView, long j) {
        eeis eeisVarC = eeis.c(j);
        eeis eeisVar = this.b;
        if (eeisVarC.equals(eeisVar)) {
            Calendar calendarC = eejd.c(eeisVar.a);
            calendarC.setTimeInMillis(j);
            int i = calendarC.get(5);
            f((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().a(i) - materialCalendarGridView.getFirstVisiblePosition()), j, i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.Adapter
    public final int getCount() {
        return h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i / this.b.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ View getView(int i, View view, ViewGroup viewGroup) {
        int i2;
        Context context = viewGroup.getContext();
        if (this.e == null) {
            this.e = new eehs(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int iB = i - b();
        if (iB >= 0) {
            eeis eeisVar = this.b;
            if (iB >= eeisVar.e) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i2 = -1;
            } else {
                i2 = iB + 1;
                textView.setTag(eeisVar);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i2)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        }
        Long item = getItem(i);
        if (item != null) {
            f(textView, item.longValue(), i2);
        }
        return textView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
