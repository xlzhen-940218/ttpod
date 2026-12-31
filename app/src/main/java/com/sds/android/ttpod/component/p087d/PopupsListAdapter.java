package com.sds.android.ttpod.component.p087d;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.sds.android.ttpod.R;
import com.sds.android.ttpod.common.widget.IconTextView;
import com.sds.android.ttpod.component.p085b.ActionItem;
import java.util.List;

/* renamed from: com.sds.android.ttpod.component.d.c */
/* loaded from: classes.dex */
public class PopupsListAdapter<M extends ActionItem> extends BaseAdapter {

    /* renamed from: a */
    private Context context;

    /* renamed from: b */
    private List<M> mList;

    public PopupsListAdapter(Context context, List<M> list) {
        this.context = context;
        this.mList = list;
    }

    /* renamed from: a */
    public void refreshListData2(List<M> list) {
        this.mList = list;
        notifyDataSetChanged();
    }

    /* renamed from: b */
    public List<M> getMList() {
        return this.mList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.mList == null) {
            return 0;
        }
        return this.mList.size();
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public M getItem(int i) {
        if (this.mList == null) {
            return null;
        }
        return this.mList.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    /* renamed from: a */
    protected int computeValue() {
        return R.layout.popups_list_item;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2;
        if (view == null) {
            view2 = View.inflate(this.context, computeValue(), null);
            ViewHolder c1171a = new ViewHolder((ViewGroup) view2);
            view2.setTag(c1171a);
            setupClickListeners(c1171a);
        } else {
            view2 = view;
        }
        updateContent(i, view2);
        return view2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void setupClickListeners(ViewHolder c1171a) {
    }

    /* renamed from: a */
    private void updateContent(int i, View view) {
        ViewHolder c1171a = (ViewHolder) view.getTag();
        if (this.mList != null) {
            M m = this.mList.get(i);
            c1171a.getTitleValue().setText(m.getNameValue());
            if (TextUtils.isEmpty(m.getTextValue())) {
                c1171a.getSubtitle().setVisibility(View.GONE);
            } else {
                c1171a.getSubtitle().setText(m.getTextValue());
            }
            handleC1171a(c1171a, m);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void handleC1171a(ViewHolder c1171a, M m) {
        if (c1171a.getIconLeft() != null || c1171a.getIconRight() != null) {
            int getStateValue4 = m.getStateValue4();
            if (ActionItem.StateType2.TITLE_ICON == m.getStateType2()) {
                c1171a.getTitleIcon().setText(getStateValue4);
                if (R.string.icon_text_wusun == getStateValue4) {
                    c1171a.getTitleIcon().setTextColor(-2185667);
                } else if (R.string.icon_text_gaozhi == getStateValue4) {
                    c1171a.getTitleIcon().setTextColor(-8665764);
                }
                c1171a.getIconLeft().setVisibility(View.GONE);
                c1171a.getIconRight().setVisibility(View.GONE);
                c1171a.getTitleIcon().setVisibility(View.VISIBLE);
            } else if (m.getIcon() == null || ActionItem.StateType2.NO_ICON == m.getStateType2()) {
                c1171a.getIconLeft().setVisibility(View.GONE);
                c1171a.getIconRight().setVisibility(View.GONE);
                c1171a.getTitleIcon().setVisibility(View.GONE);
            } else if (ActionItem.StateType2.LEFT_ICON == m.getStateType2()) {
                c1171a.getIconLeft().setImageDrawable(m.getIcon());
                c1171a.getIconLeft().setVisibility(View.VISIBLE);
                c1171a.getIconRight().setVisibility(View.GONE);
                c1171a.getTitleIcon().setVisibility(View.GONE);
            } else if (ActionItem.StateType2.RIGHT_ICON == m.getStateType2()) {
                c1171a.getIconRight().setImageDrawable(m.getIcon());
                c1171a.getIconLeft().setVisibility(View.GONE);
                c1171a.getIconRight().setVisibility(View.VISIBLE);
                c1171a.getTitleIcon().setVisibility(View.GONE);
            }
        }
    }

    /* compiled from: PopupsListAdapter.java */
    /* renamed from: com.sds.android.ttpod.component.d.c$a */
    /* loaded from: classes.dex */
    public static class ViewHolder {

        /* renamed from: a */
        private ImageView iconLeft;

        /* renamed from: b */
        private ImageView iconRight;

        /* renamed from: c */
        private TextView title;

        /* renamed from: d */
        private TextView titleDescription;

        /* renamed from: e */
        private IconTextView titleIcon;

        /* renamed from: f */
        private TextView subtitle;

        /* renamed from: g */
        private TextView tvAction;

        /* renamed from: h */
        private ImageView itemClickArrow;

        public ViewHolder(ViewGroup viewGroup) {
            this.iconLeft = (ImageView) viewGroup.findViewById(R.id.icon_left);
            this.iconRight = (ImageView) viewGroup.findViewById(R.id.icon_right);
            this.title = (TextView) viewGroup.findViewById(R.id.title);
            this.titleDescription = (TextView) viewGroup.findViewById(R.id.title_description);
            this.subtitle = (TextView) viewGroup.findViewById(R.id.subtitle);
            this.titleIcon = (IconTextView) viewGroup.findViewById(R.id.title_icon);
            this.tvAction = (TextView) viewGroup.findViewById(R.id.tv_action);
            this.itemClickArrow = (ImageView) viewGroup.findViewById(R.id.item_click_arrow);
        }

        /* renamed from: a */
        public TextView getTvAction() {
            return this.tvAction;
        }

        /* renamed from: b */
        public ImageView getIconLeft() {
            return this.iconLeft;
        }

        /* renamed from: c */
        public TextView getTitleValue() {
            return this.title;
        }

        /* renamed from: d */
        public TextView getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: e */
        public ImageView getIconRight() {
            return this.iconRight;
        }

        /* renamed from: f */
        public IconTextView getTitleIcon() {
            return this.titleIcon;
        }
    }
}
