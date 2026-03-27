package testcase5;

import org.testng.annotations.Test;

import GenerocUtility.ActionsUtility;
import genericutility.BaseClass;
import objectrepository.AddVacancy;
import objectrepository.RecruimentPage;
import objectrepository.VacanciesPage;

public class CreateVacancyTest extends  BaseClass {
	ActionsUtility ah = new ActionsUtility(driver);
	RecruimentPage recruimentpg = new RecruimentPage(driver);
	VacanciesPage vacanciespg = new VacanciesPage(driver);
	AddVacancy  addvacancypg = new AddVacancy(driver);
	@Test
	public void vacancy() throws InterruptedException {
		recruimentpg.clickRecruitmentLink();
		vacanciespg.clickVacancies();
		addvacancypg.addVacancy("selenium tester1","full time work with 16.5 LPA", "b", "9");
	}
}
