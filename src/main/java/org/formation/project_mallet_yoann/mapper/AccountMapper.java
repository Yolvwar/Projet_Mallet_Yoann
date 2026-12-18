package org.formation.project_mallet_yoann.mapper;

import org.formation.project_mallet_yoann.dto.AccountDto;
import org.formation.project_mallet_yoann.entity.Account;
import org.formation.project_mallet_yoann.entity.CurrentAccount;
import org.formation.project_mallet_yoann.entity.SavingAccount;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface AccountMapper {

    default AccountDto toDto(Account account) {
        if (account instanceof CurrentAccount current) {
            return toDto(current);
        }
        if (account instanceof SavingAccount saving) {
            return toDto(saving);
        }
        return new AccountDto(account.getId(), account.getAccountNumber(), account.getBalance(),
                account.getCreatedAt(), "ACCOUNT", null, null);
    }

    @Mapping(target = "type", constant = "CURRENT")
    @Mapping(target = "interestRate", ignore = true)
    AccountDto toDto(CurrentAccount account);

    @Mapping(target = "type", constant = "SAVING")
    @Mapping(target = "overdraftLimit", ignore = true)
    AccountDto toDto(SavingAccount account);
}
