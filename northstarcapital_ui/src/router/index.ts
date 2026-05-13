import { createRouter, createWebHistory } from 'vue-router';
import { useAuth } from '../stores/auth';
import SignIn from '../components/SignIn.vue';
import Settings from '../components/Settings.vue';
import MyDashboard from '../components/MyDashboard.vue';

// Dynamic imports for module components
import EquityFirms from '../components/EquityFirms.vue';
import EquityFirmDetail from '../components/EquityFirmDetail.vue';
import PortfolioCompanys from '../components/PortfolioCompanys.vue';
import PortfolioCompanyDetail from '../components/PortfolioCompanyDetail.vue';
import Funds from '../components/Funds.vue';
import FundDetail from '../components/FundDetail.vue';
import Investments from '../components/Investments.vue';
import InvestmentDetail from '../components/InvestmentDetail.vue';
import Managers from '../components/Managers.vue';
import ManagerDetail from '../components/ManagerDetail.vue';
import FundManagers from '../components/FundManagers.vue';
import FundManagerDetail from '../components/FundManagerDetail.vue';
import CompanyPerformances from '../components/CompanyPerformances.vue';
import CompanyPerformanceDetail from '../components/CompanyPerformanceDetail.vue';
import Exits from '../components/Exits.vue';
import ExitDetail from '../components/ExitDetail.vue';
import AdvisoryBoards from '../components/AdvisoryBoards.vue';
import AdvisoryBoardDetail from '../components/AdvisoryBoardDetail.vue';
import Advisors from '../components/Advisors.vue';
import AdvisorDetail from '../components/AdvisorDetail.vue';
import Meetings from '../components/Meetings.vue';
import MeetingDetail from '../components/MeetingDetail.vue';
import BoardMembers from '../components/BoardMembers.vue';
import BoardMemberDetail from '../components/BoardMemberDetail.vue';
import PerformanceMetrics from '../components/PerformanceMetrics.vue';
import PerformanceMetricDetail from '../components/PerformanceMetricDetail.vue';
import DueDiligences from '../components/DueDiligences.vue';
import DueDiligenceDetail from '../components/DueDiligenceDetail.vue';
import LegalEntitys from '../components/LegalEntitys.vue';
import LegalEntityDetail from '../components/LegalEntityDetail.vue';
import Shareholders from '../components/Shareholders.vue';
import ShareholderDetail from '../components/ShareholderDetail.vue';
import Dividends from '../components/Dividends.vue';
import DividendDetail from '../components/DividendDetail.vue';
import ComplianceChecks from '../components/ComplianceChecks.vue';
import ComplianceCheckDetail from '../components/ComplianceCheckDetail.vue';
import Auditors from '../components/Auditors.vue';
import AuditorDetail from '../components/AuditorDetail.vue';
import Strategys from '../components/Strategys.vue';
import StrategyDetail from '../components/StrategyDetail.vue';

const routes = [
  {
    path: '/',
    name: 'home',
    redirect: '/dashboard'
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: MyDashboard
  },
  
  // Dynamic module routes
  {
    path: '/equityFirms',
    name: 'EquityFirms',
    component: EquityFirms
  },
  {
    path: '/equityFirm/:id',
    name: 'EquityFirmDetail',
    component: EquityFirmDetail,
    props: true
  },
  {
    path: '/portfolioCompanys',
    name: 'PortfolioCompanys',
    component: PortfolioCompanys
  },
  {
    path: '/portfolioCompany/:id',
    name: 'PortfolioCompanyDetail',
    component: PortfolioCompanyDetail,
    props: true
  },
  {
    path: '/funds',
    name: 'Funds',
    component: Funds
  },
  {
    path: '/fund/:id',
    name: 'FundDetail',
    component: FundDetail,
    props: true
  },
  {
    path: '/investments',
    name: 'Investments',
    component: Investments
  },
  {
    path: '/investment/:id',
    name: 'InvestmentDetail',
    component: InvestmentDetail,
    props: true
  },
  {
    path: '/managers',
    name: 'Managers',
    component: Managers
  },
  {
    path: '/manager/:id',
    name: 'ManagerDetail',
    component: ManagerDetail,
    props: true
  },
  {
    path: '/fundManagers',
    name: 'FundManagers',
    component: FundManagers
  },
  {
    path: '/fundManager/:id',
    name: 'FundManagerDetail',
    component: FundManagerDetail,
    props: true
  },
  {
    path: '/companyPerformances',
    name: 'CompanyPerformances',
    component: CompanyPerformances
  },
  {
    path: '/companyPerformance/:id',
    name: 'CompanyPerformanceDetail',
    component: CompanyPerformanceDetail,
    props: true
  },
  {
    path: '/exits',
    name: 'Exits',
    component: Exits
  },
  {
    path: '/exit/:id',
    name: 'ExitDetail',
    component: ExitDetail,
    props: true
  },
  {
    path: '/advisoryBoards',
    name: 'AdvisoryBoards',
    component: AdvisoryBoards
  },
  {
    path: '/advisoryBoard/:id',
    name: 'AdvisoryBoardDetail',
    component: AdvisoryBoardDetail,
    props: true
  },
  {
    path: '/advisors',
    name: 'Advisors',
    component: Advisors
  },
  {
    path: '/advisor/:id',
    name: 'AdvisorDetail',
    component: AdvisorDetail,
    props: true
  },
  {
    path: '/meetings',
    name: 'Meetings',
    component: Meetings
  },
  {
    path: '/meeting/:id',
    name: 'MeetingDetail',
    component: MeetingDetail,
    props: true
  },
  {
    path: '/boardMembers',
    name: 'BoardMembers',
    component: BoardMembers
  },
  {
    path: '/boardMember/:id',
    name: 'BoardMemberDetail',
    component: BoardMemberDetail,
    props: true
  },
  {
    path: '/performanceMetrics',
    name: 'PerformanceMetrics',
    component: PerformanceMetrics
  },
  {
    path: '/performanceMetric/:id',
    name: 'PerformanceMetricDetail',
    component: PerformanceMetricDetail,
    props: true
  },
  {
    path: '/dueDiligences',
    name: 'DueDiligences',
    component: DueDiligences
  },
  {
    path: '/dueDiligence/:id',
    name: 'DueDiligenceDetail',
    component: DueDiligenceDetail,
    props: true
  },
  {
    path: '/legalEntitys',
    name: 'LegalEntitys',
    component: LegalEntitys
  },
  {
    path: '/legalEntity/:id',
    name: 'LegalEntityDetail',
    component: LegalEntityDetail,
    props: true
  },
  {
    path: '/shareholders',
    name: 'Shareholders',
    component: Shareholders
  },
  {
    path: '/shareholder/:id',
    name: 'ShareholderDetail',
    component: ShareholderDetail,
    props: true
  },
  {
    path: '/dividends',
    name: 'Dividends',
    component: Dividends
  },
  {
    path: '/dividend/:id',
    name: 'DividendDetail',
    component: DividendDetail,
    props: true
  },
  {
    path: '/complianceChecks',
    name: 'ComplianceChecks',
    component: ComplianceChecks
  },
  {
    path: '/complianceCheck/:id',
    name: 'ComplianceCheckDetail',
    component: ComplianceCheckDetail,
    props: true
  },
  {
    path: '/auditors',
    name: 'Auditors',
    component: Auditors
  },
  {
    path: '/auditor/:id',
    name: 'AuditorDetail',
    component: AuditorDetail,
    props: true
  },
  {
    path: '/strategys',
    name: 'Strategys',
    component: Strategys
  },
  {
    path: '/strategy/:id',
    name: 'StrategyDetail',
    component: StrategyDetail,
    props: true
  },

  // Core application routes
  {
    path: '/signin',
    name: 'SignIn',
    component: SignIn
  },
//  {
//    path: '/users',
//    name: 'Users',
//    component: Users,
//    meta: { requiresAuth: true }
//  },
  {
    path: '/settings',
    name: 'Settings',
    component: Settings,
    meta: { requiresAuth: true }
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/dashboard'
  }
];

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes,
  scrollBehavior(to, from, savedPosition) {
    return savedPosition || { top: 0 };
  }
});

// Navigation guard for authentication
router.beforeEach((to, from, next) => {
  const auth = useAuth();
  
  if (to.meta.requiresAuth && !auth.isAuthenticated) {
    next({ name: 'SignIn', query: { redirect: to.fullPath } });
  } else if (to.name === 'SignIn' && auth.isAuthenticated) {
    next({ name: 'Dashboard' });
  } else {
    next();
  }
});

export default router;
